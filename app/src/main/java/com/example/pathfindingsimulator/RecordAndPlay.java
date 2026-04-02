package com.example.pathfindingsimulator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class RecordAndPlay extends AppCompatActivity {

    boolean New_Action_Created = false;
    boolean Previous_Frame_Recorded = true;
    Robot RoboticArm = new Robot();

    static final int NUM_MOTORS = 12;
    int SliderMax = 285;
    int SliderMin = 15;

    List<Frame> action = new ArrayList<>();
    String action_name = "";
    int current_frame = 0;

    int[] motorPositions = new int[NUM_MOTORS];
    boolean[] pressed = new boolean[NUM_MOTORS];
    Button[] motorButtons = new Button[NUM_MOTORS];
    CheckBox[] motorCheckBoxes = new CheckBox[NUM_MOTORS];
    CheckBox selectGroupCheckBox;

    double[] neutralAngles = {
            150, 90, 0, 150, 210, 300,
            150, 90, 0, 150, 210, 300
    };

    SeekBar motorAngle;
    Button neutral, newAction, neutralFrame, playAction, recordFrame, saveAction, loadAction;
    Button deleteFrames, deleteFrame;

    boolean playing = false;
    int resolution = 1;
    int stepSize = 5;
    int selected_button = 0;

    RobotCom robot = null;
    ImageButton sb_Dec, sb_Inc;
    HorizontalScrollView scrollView;
    LinearLayout linearLayout;
    TextView tv_motorNum, tv_title, tv_angleDisplay, tv_connectionStatus;
    String ip;
    boolean robotConnected = false;

    // Drag and drop variables
    private int draggedFrameIndex = -1;
    private boolean isDragging = false;
    
    // Frame selection variables
    private int selectedFrameIndex = -1;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @SuppressLint({ "ClickableViewAccessibility" })
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record_and_play);

        sb_Dec = findViewById(R.id.bt_sliderDec);
        sb_Inc = findViewById(R.id.bt_sliderInc);
        motorAngle = findViewById(R.id.sb_motorAngle);
        scrollView = findViewById(R.id.sv_frameList);
        linearLayout = findViewById(R.id.ll_frames);
        tv_title = findViewById(R.id.tv_title);
        tv_motorNum = findViewById(R.id.tv_motorNumber);
        tv_angleDisplay = findViewById(R.id.tv_angleDisplay);

        tv_connectionStatus = new TextView(this);
        tv_connectionStatus.setText("🔴 Disconnected");
        tv_connectionStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        tv_connectionStatus.setTextSize(12);

        LinearLayout mainLayout = findViewById(R.id.main);
        if (mainLayout != null) {
            mainLayout.addView(tv_connectionStatus, 0);
        }

        neutral = findViewById(R.id.bt_neutral);
        newAction = findViewById(R.id.bt_newAction);
        neutralFrame = findViewById(R.id.bt_neutralFrame);
        playAction = findViewById(R.id.bt_playAction);
        recordFrame = findViewById(R.id.bt_recordFrame);
        saveAction = findViewById(R.id.bt_saveAction);
        loadAction = findViewById(R.id.bt_loadAction);
        deleteFrames = findViewById(R.id.bt_deleteFrames);
        deleteFrame = findViewById(R.id.bt_deleteFrame);

        neutral.setOnClickListener(this::neutral_on_click);
        newAction.setOnClickListener(this::newAction_on_click);
        neutralFrame.setOnClickListener(this::neutralFrame_on_click);
        recordFrame.setOnClickListener(this::recordFrame_on_click);
        playAction.setOnClickListener(this::playAction_on_click);
        saveAction.setOnClickListener(this::saveAction_on_click);
        loadAction.setOnClickListener(this::loadAction_on_click);
        deleteFrames.setOnClickListener(this::deleteFrames_on_click);
        deleteFrame.setOnClickListener(this::deleteFrame_on_click);

        sb_Inc.setOnClickListener(v -> incrementMotorAngle());
        sb_Dec.setOnClickListener(v -> decrementMotorAngle());

        motorAngle.setMax(SliderMax);
        motorAngle.setProgress(SliderMin);

        // Initialize select group checkbox
        selectGroupCheckBox = findViewById(R.id.cb_selectGroup);

        // Set select group checkbox listener
        if (selectGroupCheckBox != null) {
            selectGroupCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    Toast.makeText(this, "Select individual motors to create a group", Toast.LENGTH_SHORT).show();
                } else {
                    // Uncheck all motor checkboxes when group selection is disabled
                    for (int i = 0; i < NUM_MOTORS; i++) {
                        if (motorCheckBoxes[i] != null) {
                            motorCheckBoxes[i].setChecked(false);
                        }
                    }
                    Toast.makeText(this, "Group selection disabled", Toast.LENGTH_SHORT).show();
                }
            });
        }

        for (int i = 0; i < NUM_MOTORS; i++) {
            motorPositions[i] = (int) Math.round(neutralAngles[i]);
            pressed[i] = false;

            int resID = getResources().getIdentifier("bt_motor" + (i + 1), "id", getPackageName());
            motorButtons[i] = findViewById(resID);

            int cbResID = getResources().getIdentifier("cb_motor" + (i + 1), "id", getPackageName());
            motorCheckBoxes[i] = findViewById(cbResID);

            final int motorIndex = i;
            if (motorButtons[i] != null) {
                motorButtons[i].setOnClickListener(v -> onMotorClick(motorIndex));
                motorButtons[i].setText("M" + (i + 1) + "\n" + motorPositions[i] + "°");
            }

            if (motorCheckBoxes[i] != null) {
                // Create final copy for lambda
                final int checkboxIndex = i;
                motorCheckBoxes[i].setOnCheckedChangeListener((buttonView, isChecked) -> {
                    // Only allow motor selection if group mode is enabled
                    if (!isChecked && selectGroupCheckBox != null && selectGroupCheckBox.isChecked()) {
                        // Motor was unchecked, this is allowed
                    } else if (isChecked && (selectGroupCheckBox == null || !selectGroupCheckBox.isChecked())) {
                        // Motor was checked but group mode is not enabled, uncheck it
                        motorCheckBoxes[checkboxIndex].setChecked(false);
                        Toast.makeText(this, "Enable 'Select Group' first to select motors", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }

        updateAngleDisplay();

        // Initialize RobotCom with real connection callbacks
        robot = new RobotCom(new RobotCom.ConnectionListener() {
            @Override
            public void onConnectionSuccess() {
                robotConnected = true;
                updateConnectionStatus();
                sendNeutralPositions();
                debugMotorIDs();
                Log.i("RecordAndPlay", "Robot connected (listener)");
            }

            @Override
            public void onConnectionFailure(String errorMessage) {
                robotConnected = false;
                updateConnectionStatus();
                Log.e("RecordAndPlay", "Robot connection failed: " + errorMessage);
            }
        });

        // Get IP from intent (support both keys)
        ip = getIntent().getStringExtra("ip_add");
        if (ip == null || ip.isEmpty()) {
            ip = getIntent().getStringExtra("ip_add1");
        }
        if (ip != null && !ip.isEmpty()) {
            connectToRobot();
        }

        motorAngle.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) return;

                int adjusted = Math.round((float) (progress / stepSize)) * stepSize;
                if (adjusted < SliderMin) adjusted = SliderMin;
                if (adjusted > SliderMax) adjusted = SliderMax;

                seekBar.setProgress(adjusted);

                if (selected_button >= 0 && selected_button < NUM_MOTORS) {
                    // Check if group mode is enabled and any motors are selected
                    boolean groupControl = false;
                    if (selectGroupCheckBox != null && selectGroupCheckBox.isChecked()) {
                        // Check if any individual motors are selected
                        for (int i = 0; i < NUM_MOTORS; i++) {
                            if (motorCheckBoxes[i] != null && motorCheckBoxes[i].isChecked()) {
                                groupControl = true;
                                break;
                            }
                        }
                    }

                    if (groupControl) {
                        // Apply angle to all checked motors
                        applyAngleToSelectedMotors(adjusted);
                    } else {
                        // Apply angle to selected motor only
                        motorPositions[selected_button] = adjusted;
                        if (motorButtons[selected_button] != null) {
                            motorButtons[selected_button].setText("M" + (selected_button + 1) + "\n" + adjusted + "°");
                        }
                    }
                    
                    updateAngleDisplay();
                    sendAllMotorPositions();
                } else {
                    Log.w("RecordAndPlay", "Invalid selected_button index: " + selected_button);
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void onMotorClick(int motorIndex) {
        selected_button = motorIndex;
        motorAngle.setProgress(motorPositions[motorIndex]);
        pressed[motorIndex] = true;
        tv_motorNum.setText("Motor " + (motorIndex + 1));
        updateAngleDisplay();
    }

    public void neutral_on_click(View view) {
        for (int i = 0; i < NUM_MOTORS; i++) {
            motorPositions[i] = (int) Math.round(neutralAngles[i]);
            if (motorButtons[i] != null) {
                motorButtons[i].setText("M" + (i + 1) + "\n" + motorPositions[i] + "°");
            }
        }
        motorAngle.setProgress((int) Math.round(neutralAngles[selected_button]));
        updateAngleDisplay();
        sendNeutralPositions();
        Toast.makeText(this, "Reset to neutral positions", Toast.LENGTH_SHORT).show();
    }

    private void incrementMotorAngle() {
        int currentAngle = motorPositions[selected_button];
        int newAngle = currentAngle + stepSize;
        if (newAngle > SliderMax) newAngle = SliderMax;

        motorPositions[selected_button] = newAngle;
        motorAngle.setProgress(newAngle);
        updateAngleDisplay();
        if (motorButtons[selected_button] != null) {
            motorButtons[selected_button].setText("M" + (selected_button + 1) + "\n" + newAngle + "°");
        }
        sendAllMotorPositions();
    }

    private void decrementMotorAngle() {
        int currentAngle = motorPositions[selected_button];
        int newAngle = currentAngle - stepSize;
        if (newAngle < SliderMin) newAngle = SliderMin;

        motorPositions[selected_button] = newAngle;
        motorAngle.setProgress(newAngle);
        updateAngleDisplay();
        if (motorButtons[selected_button] != null) {
            motorButtons[selected_button].setText("M" + (selected_button + 1) + "\n" + newAngle + "°");
        }
        sendAllMotorPositions();
    }

    private void updateAngleDisplay() {
        int currentAngle = motorPositions[selected_button];
        tv_angleDisplay.setText("Angle: " + currentAngle + "°");
    }

    private void connectToRobot() {
        if (robot == null) return;
        try {
            robotConnected = false;
            updateConnectionStatus();
            robot.openTcp(ip); // listener will set robotConnected on success/failure
        } catch (Exception e) {
            Log.e("RecordAndPlay", "Failed to start TCP connection", e);
            robotConnected = false;
            updateConnectionStatus();
        }
    }

    private void debugMotorIDs() {
        Log.d("MotorDebug", "=== MOTOR CONFIGURATION ===");
        for (int i = 0; i < NUM_MOTORS; i++) {
            Log.d("MotorDebug", "UI Motor " + (i + 1) +
                    " -> Robot ID: " + RoboticArm.IDs[i] +
                    ", Type: " + RoboticArm.MotorTypes[i] +
                    ", Current Pos: " + motorPositions[i] +
                    ", Neutral: " + neutralAngles[i]);
        }
    }

    private void sendAllMotorPositions() {
        // Auto-connect if not connected but IP is available
        if (!robotConnected && ip != null && !ip.isEmpty()) {
            Log.i("RecordAndPlay", "Auto-connecting to robot for motor movement");
            connectToRobot();
            // Wait a moment for connection, then send
            new Thread(() -> {
                try {
                    Thread.sleep(500); // Give connection time to establish
                    runOnUiThread(() -> {
                        if (robotConnected) {
                            sendMotorPositionsNow();
                        } else {
                            Log.w("RecordAndPlay", "Auto-connection failed, retrying...");
                            // Retry once more
                            connectToRobot();
                            new Thread(() -> {
                                try {
                                    Thread.sleep(1000);
                                    runOnUiThread(() -> {
                                        if (robotConnected) {
                                            sendMotorPositionsNow();
                                        } else {
                                            Log.e("RecordAndPlay", "Failed to auto-connect robot");
                                        }
                                    });
                                } catch (InterruptedException e) {
                                    Thread.currentThread().interrupt();
                                }
                            }).start();
                        }
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
            return;
        }
        
        if (!robotConnected) {
            Log.w("RecordAndPlay", "Robot not connected and no IP available, skipping command");
            return;
        }
        
        sendMotorPositionsNow();
    }
    
    private void sendMotorPositionsNow() {
        try {
            Log.d("MotorSend", "Sending positions for motor " + (selected_button + 1) + ": " + motorPositions[selected_button]);
            double[] positions = new double[NUM_MOTORS];
            double[] rpms = new double[NUM_MOTORS];
            for (int i = 0; i < NUM_MOTORS; i++) {
                positions[i] = motorPositions[i];
                rpms[i] = 25.0;
            }

            robot.writeDegreesSyncAxMx(
                    byteArrayToIntArray(RoboticArm.IDs),
                    byteArrayToIntArray(RoboticArm.MotorTypes),
                    doubleArrayToFloatArray(positions),
                    doubleArrayToFloatArray(rpms),
                    (long) RoboticArm.Baudrate
            );

            Log.d("MotorSend", "Successfully sent all motor positions");
        } catch (Exception e) {
            Log.e("RecordAndPlay", "Failed to send motor positions: " + e.getMessage(), e);
            robotConnected = false;
            updateConnectionStatus();
        }
    }

    private void sendNeutralPositions() {
        // Auto-connect if not connected but IP is available
        if (!robotConnected && ip != null && !ip.isEmpty()) {
            Log.i("RecordAndPlay", "Auto-connecting to robot for neutral positions");
            connectToRobot();
            // Wait a moment for connection, then send
            new Thread(() -> {
                try {
                    Thread.sleep(500);
                    runOnUiThread(() -> {
                        if (robotConnected) {
                            sendNeutralPositionsNow();
                        }
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
            return;
        }
        
        if (!robotConnected) return;
        
        sendNeutralPositionsNow();
    }
    
    private void sendNeutralPositionsNow() {
        try {
            double[] currentNeutralPositions = new double[NUM_MOTORS];
            double[] rpms = new double[NUM_MOTORS];

            for (int i = 0; i < NUM_MOTORS; i++) {
                currentNeutralPositions[i] = neutralAngles[i];
                rpms[i] = 20.0;
            }

            robot.writeDegreesSyncAxMx(
                    byteArrayToIntArray(RoboticArm.IDs),
                    byteArrayToIntArray(RoboticArm.MotorTypes),
                    doubleArrayToFloatArray(currentNeutralPositions),
                    doubleArrayToFloatArray(rpms),
                    (long) RoboticArm.Baudrate
            );
        } catch (Exception e) {
            Log.e("RecordAndPlay", "Failed to send neutral positions", e);
            robotConnected = false;
            updateConnectionStatus();
        }
    }

    private void updateConnectionStatus() {
        if (tv_connectionStatus != null) {
            if (robotConnected) {
                tv_connectionStatus.setText("✅ Connected");
                tv_connectionStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            } else {
                tv_connectionStatus.setText("🔴 Disconnected");
                tv_connectionStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            }
        }
    }

    public void newAction_on_click(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Action Name");
        final EditText input = new EditText(this);
        builder.setView(input);
        builder.setPositiveButton("Create", (DialogInterface dialog, int which) -> {
            action_name = input.getText().toString();
            if (action_name.trim().isEmpty()) {
                Toast.makeText(this, "Action name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            tv_title.setText("Title: " + action_name);
            action.clear();
            current_frame = 0;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }

            double[] currentPositions = new double[NUM_MOTORS];
            for (int i = 0; i < NUM_MOTORS; i++) {
                currentPositions[i] = motorPositions[i];
            }

            Frame initialFrame = new Frame(currentPositions);
            initialFrame.duration = 1.0;
            initialFrame.pause = 1.0;
            action.add(initialFrame);

            Button button = new Button(this);
            button.setText("N");
            button.setTag(0);
            button.setBackground(getDrawable(R.drawable.framelist_button_background));
            button.setTextColor(getColor(R.color.black));
            button.setOnClickListener(this::selectFrame);
            button.setOnLongClickListener(this::startDrag);
            button.setOnDragListener(this::handleDrag);
            linearLayout.addView(button);

            New_Action_Created = true;
            Toast.makeText(this, "Action '" + action_name + "' created", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    public void neutralFrame_on_click(View view) {
        if (action_name == null || action_name.trim().isEmpty()) {
            Toast.makeText(this, "Create an action first", Toast.LENGTH_SHORT).show();
            return;
        }

        double[] neutralFrameData = new double[NUM_MOTORS];
        for (int i = 0; i < NUM_MOTORS; i++) {
            neutralFrameData[i] = neutralAngles[i];
        }

        Frame neutralFrame = new Frame(neutralFrameData);
        neutralFrame.duration = 1.0;
        neutralFrame.pause = 0.5;
        action.add(neutralFrame);

        current_frame = action.size() - 1;

        Button button = new Button(this);
        button.setText(current_frame == 0 ? "N" : "N" + current_frame);
        button.setTag(current_frame);
        button.setBackground(getDrawable(R.drawable.framelist_button_background));
        button.setTextColor(getColor(R.color.black));
        button.setOnClickListener(this::selectFrame);
        button.setOnLongClickListener(this::startDrag);
        button.setOnDragListener(this::handleDrag);
        linearLayout.addView(button);
        scrollView.scrollTo(linearLayout.getRight(), 0);

        Toast.makeText(this, "Neutral frame added", Toast.LENGTH_SHORT).show();
    }

    public void recordFrame_on_click(View view) {
        if (action_name == null || action_name.trim().isEmpty()) {
            Toast.makeText(this, "Create an action first", Toast.LENGTH_SHORT).show();
            return;
        }

        double[] frameData = new double[NUM_MOTORS];
        for (int i = 0; i < NUM_MOTORS; i++) {
            frameData[i] = motorPositions[i];
        }

        Frame newFrame = new Frame(frameData);
        newFrame.duration = 1.0;
        newFrame.pause = 1.0;
        action.add(newFrame);

        current_frame = action.size() - 1;

        Button button = new Button(this);
        if (current_frame == 0) {
            button.setText("N");
        } else {
            button.setText("F" + current_frame);
        }
        button.setTag(current_frame);
        button.setBackground(getDrawable(R.drawable.framelist_button_background));
        button.setTextColor(getColor(R.color.black));
        button.setOnClickListener(this::selectFrame);
        button.setOnLongClickListener(this::startDrag);
        button.setOnDragListener(this::handleDrag);
        linearLayout.addView(button);

        scrollView.post(() -> scrollView.fullScroll(View.FOCUS_RIGHT));

        Previous_Frame_Recorded = true;
        Toast.makeText(this, "Frame " + current_frame + " recorded", Toast.LENGTH_SHORT).show();

        Log.d("FrameRecord", "Recorded frame " + current_frame + " with positions: " +
                java.util.Arrays.toString(frameData));
    }

    public void edit_frame(View view) {
        try {
            Object tag = view.getTag();
            if (tag == null) {
                Toast.makeText(this, "Invalid frame", Toast.LENGTH_SHORT).show();
                return;
            }
            final int selected_frame = (int) tag;

            if (selected_frame >= 0 && selected_frame < action.size()) {
                current_frame = selected_frame;
                Frame f = action.get(selected_frame);

                for (int i = 0; i < NUM_MOTORS; i++) {
                    motorPositions[i] = (int) Math.round(f.positions[i]);
                    if (motorButtons[i] != null) {
                        motorButtons[i].setText("M" + (i + 1) + "\n" + motorPositions[i] + "°");
                    }
                }

                if (selected_button >= 0 && selected_button < NUM_MOTORS) {
                    motorAngle.setProgress(motorPositions[selected_button]);
                }

                updateAngleDisplay();

                if (robotConnected) {
                    try {
                        double[] rpms = new double[NUM_MOTORS];
                        for (int j = 0; j < NUM_MOTORS; j++) rpms[j] = 20.0;
                        robot.writeDegreesSyncAxMx(
                                byteArrayToIntArray(RoboticArm.IDs),
                                byteArrayToIntArray(RoboticArm.MotorTypes),
                                doubleArrayToFloatArray(f.positions),
                                doubleArrayToFloatArray(rpms),
                                (long) RoboticArm.Baudrate
                        );
                    } catch (Exception e) {
                        Log.w("edit_frame", "Failed to preview frame on robot: " + e.getMessage());
                    }
                }

                Toast.makeText(this, "Loaded frame " + selected_frame + " for editing/preview", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Frame index out of range", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error editing frame", Toast.LENGTH_SHORT).show();
            Log.e("edit_frame", "Exception", e);
        }
    }

    public void playAction_on_click(View view) {
        if (action.isEmpty()) {
            Toast.makeText(this, "No frames to play", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!robotConnected) {
            Toast.makeText(this, "Robot not connected", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!playing) {
            playing = true;
            playAction.setText("Stop");
            new PlayActionTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        } else {
            playing = false;
            playAction.setText("Play Action");
        }
    }

    private class PlayActionTask extends AsyncTask<Void, Integer, Void> {
        private boolean playbackError = false;

        @Override
        protected Void doInBackground(Void... voids) {
            Log.d("Playback", "Starting playback of " + action.size() + " frames");

            for (int i = 0; i < action.size(); i++) {
                if (!playing || isCancelled()) {
                    Log.d("Playback", "Playback stopped by user");
                    break;
                }

                publishProgress(i);
                Frame currentFrame = action.get(i);

                Log.d("Playback", "Playing frame " + (i + 1) + "/" + action.size() +
                        ", Duration: " + currentFrame.duration + "s");

                if (!sendFrameToRobot(currentFrame)) {
                    playbackError = true;
                    break;
                }

                try {
                    long waitTime = (long) (currentFrame.duration * 1000);
                    if (waitTime > 0) {
                        Thread.sleep(waitTime);
                    }
                } catch (InterruptedException e) {
                    break;
                }

                try {
                    long pauseTime = (long) (currentFrame.pause * 1000);
                    if (pauseTime > 0) {
                        Thread.sleep(pauseTime);
                    }
                } catch (InterruptedException e) {
                    break;
                }
            }
            return null;
        }

        private boolean sendFrameToRobot(Frame frame) {
            if (!robotConnected) return false;

            final int MAX_RETRIES = 3;
            int attempt = 0;
            boolean success = false;

            while (attempt < MAX_RETRIES && !success) {
                try {
                    double[] rpms = new double[NUM_MOTORS];
                    for (int j = 0; j < NUM_MOTORS; j++) {
                        rpms[j] = 30.0;
                    }

                    Log.d("Playback", "Sending frame to robot (attempt " + (attempt+1) + "): " +
                            java.util.Arrays.toString(frame.positions));

                    robot.writeDegreesSyncAxMx(
                            byteArrayToIntArray(RoboticArm.IDs),
                            byteArrayToIntArray(RoboticArm.MotorTypes),
                            doubleArrayToFloatArray(frame.positions),
                            doubleArrayToFloatArray(rpms),
                            (long) RoboticArm.Baudrate
                    );

                    success = true;
                } catch (Exception e) {
                    attempt++;
                    Log.w("Playback", "Attempt " + attempt + " failed: " + e.getMessage());
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }

            if (!success) {
                Log.e("Playback", "Failed to send frame after " + MAX_RETRIES + " attempts. Skipping frame.");
                playbackError = true;
                return true;
            }

            return true;
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            int frameIndex = values[0];
            
            // Visual indication: highlight current frame button
            highlightCurrentFrame(frameIndex);
            
            Toast.makeText(RecordAndPlay.this,
                    "Playing frame " + (frameIndex + 1) + "/" + action.size(),
                    Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            playing = false;
            playAction.setText("Play Action");
            
            // Clear frame highlighting when playback ends
            clearFrameHighlighting();

            if (playbackError) {
                Toast.makeText(RecordAndPlay.this,
                        "Playback completed with some errors (some frames failed).", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(RecordAndPlay.this,
                        "Playback completed", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void saveAction_on_click(View view) {
        if (action_name == null || action_name.trim().isEmpty()) {
            Toast.makeText(this, "Please create an action first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (action.isEmpty()) {
            Toast.makeText(this, "No frames to save", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            StringBuilder data = new StringBuilder();
            for (Frame f : action) {
                data.append(f.duration).append("D")
                        .append(f.pause).append("P");
                for (int j = 0; j < f.positions.length; j++) {
                    data.append(f.positions[j]);
                    if (j < f.positions.length - 1) data.append("A");
                }
                data.append("E");
            }

            writeToFile(data.toString(), this);
            saveActionNameToPrefs(action_name);

            Toast.makeText(this, "Action saved successfully", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error saving action", Toast.LENGTH_SHORT).show();
        }
    }

    public void loadAction_on_click(View view) {
        List<String> userActions = new ArrayList<>();
        
        // Add only user-created actions
        String[] files = fileList();
        for (String f : files) {
            if (f.endsWith(".txt")) {
                String actionName = f.replace(".txt", "");
                userActions.add(actionName);
            }
        }

        if (userActions.isEmpty()) {
            Toast.makeText(this, "No saved actions found", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Action to Load");
        builder.setItems(userActions.toArray(new String[0]), (dialog, which) -> {
            action_name = userActions.get(which);
            loadSelectedAction(action_name);
        });
        builder.show();
    }

    private void loadSelectedAction(String actionName) {
        try {
            FileInputStream fis = openFileInput(actionName + ".txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            
            // Clear current action
            action.clear();
            selectedFrameIndex = -1;
            
            String line = reader.readLine();
            reader.close();
            fis.close();
            
            if (line == null || line.trim().isEmpty()) {
                Toast.makeText(this, "Empty action file", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Parse the saved format: durationDpausePpos1Apos2A...pos12E
            String[] frames = line.split("E");
            
            for (String frameData : frames) {
                if (frameData.trim().isEmpty()) continue;
                
                // Find duration and pause
                int dIndex = frameData.indexOf("D");
                int pIndex = frameData.indexOf("P");
                
                if (dIndex == -1 || pIndex == -1 || pIndex <= dIndex) {
                    Log.e("LoadAction", "Invalid frame format: " + frameData);
                    continue;
                }
                
                double duration = Double.parseDouble(frameData.substring(0, dIndex));
                double pause = Double.parseDouble(frameData.substring(dIndex + 1, pIndex));
                
                // Parse motor positions
                String positionsStr = frameData.substring(pIndex + 1);
                String[] positionValues = positionsStr.split("A");
                
                if (positionValues.length != NUM_MOTORS) {
                    Log.e("LoadAction", "Invalid motor count: " + positionValues.length);
                    continue;
                }
                
                double[] positions = new double[NUM_MOTORS];
                for (int i = 0; i < NUM_MOTORS; i++) {
                    positions[i] = Double.parseDouble(positionValues[i]);
                }
                
                // Create and add frame
                Frame frame = new Frame(positions);
                frame.duration = duration;
                frame.pause = pause;
                action.add(frame);
            }
            
            // Update UI
            updateFrameButtons();
            tv_title.setText("Title: " + actionName);
            
            Toast.makeText(this, "Loaded action: " + actionName + " (" + action.size() + " frames)", Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            Log.e("LoadAction", "Error loading action: " + e.getMessage(), e);
            Toast.makeText(this, "Error loading action: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void deleteFrames_on_click(View view) {
        if (action.isEmpty()) return;

        action.clear();
        current_frame = 0;
        selectedFrameIndex = -1;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        Toast.makeText(this, "All frames cleared", Toast.LENGTH_SHORT).show();
    }

    public void deleteFrame_on_click(View view) {
        if (selectedFrameIndex == -1) {
            Toast.makeText(this, "Please select a frame to delete", Toast.LENGTH_SHORT).show();
            return;
        }

        if (action.size() <= 1) {
            Toast.makeText(this, "Cannot delete the last frame", Toast.LENGTH_SHORT).show();
            return;
        }

        // Remove the selected frame
        action.remove(selectedFrameIndex);
        
        // Update current_frame if needed
        if (current_frame >= selectedFrameIndex && current_frame > 0) {
            current_frame--;
        }
        
        // Reset selection
        selectedFrameIndex = -1;
        
        // Update UI
        updateFrameButtons();
        
        Toast.makeText(this, "Frame deleted", Toast.LENGTH_SHORT).show();
    }

    public void selectFrame(View view) {
        Object tag = view.getTag();
        if (tag == null) return;
        
        int frameIndex = (int) tag;
        
        // Clear previous selection
        resetFrameButtonBackgrounds();
        
        // Set new selection
        selectedFrameIndex = frameIndex;
        view.setBackgroundColor(getColor(android.R.color.holo_orange_light));
        
        // Also load the frame for editing/preview
        edit_frame(view);
        
        Toast.makeText(this, "Selected frame " + frameIndex, Toast.LENGTH_SHORT).show();
    }

    private void debugCurrentState() {
        Log.d("DebugState", "=== CURRENT STATE ===");
        Log.d("DebugState", "Action: " + action_name + ", Frames: " + action.size());
        Log.d("DebugState", "Motor Positions: " + java.util.Arrays.toString(motorPositions));
        Log.d("DebugState", "Robot Connected: " + robotConnected);
    }

    private int[] byteArrayToIntArray(byte[] bytes) {
        int[] result = new int[bytes.length];
        for (int i = 0; i < bytes.length; i++) {
            result[i] = bytes[i] & 0xFF;
        }
        return result;
    }

    private float[] doubleArrayToFloatArray(double[] doubles) {
        float[] result = new float[doubles.length];
        for (int i = 0; i < doubles.length; i++) {
            result[i] = (float) doubles[i];
        }
        return result;
    }

    private void saveActionNameToPrefs(String actionName) {
        SharedPreferences prefs = getSharedPreferences("SavedActions", MODE_PRIVATE);
        // placeholder for future use
    }

    private void writeToFile(String data, Context context) {
        try {
            OutputStreamWriter writer = new OutputStreamWriter(
                    context.openFileOutput(action_name + ".txt", Context.MODE_PRIVATE));
            writer.write(data);
            writer.close();
        } catch (IOException e) {
            Log.e("FileWrite", "Error writing file: " + e.getMessage());
        }
    }

    // Drag and Drop Methods
    @SuppressLint("ClickableViewAccessibility")
    private boolean startDrag(View view) {
        if (action.isEmpty()) return false;
        
        Object tag = view.getTag();
        if (tag == null) return false;
        
        draggedFrameIndex = (int) tag;
        isDragging = true;
        
        // Start drag operation
        View.DragShadowBuilder shadowBuilder = new View.DragShadowBuilder(view);
        view.startDrag(null, shadowBuilder, view, 0);
        
        // Visual feedback
        view.setAlpha(0.5f);
        
        Toast.makeText(this, "Dragging frame " + draggedFrameIndex, Toast.LENGTH_SHORT).show();
        return true;
    }

    private boolean handleDrag(View view, DragEvent event) {
        switch (event.getAction()) {
            case DragEvent.ACTION_DRAG_STARTED:
                // Highlight drop zones
                if (view != event.getLocalState()) {
                    view.setBackgroundColor(getColor(android.R.color.holo_blue_light));
                }
                return true;

            case DragEvent.ACTION_DRAG_ENTERED:
                // Change background when entering drop zone
                if (view != event.getLocalState()) {
                    view.setBackgroundColor(getColor(android.R.color.holo_green_light));
                }
                return true;

            case DragEvent.ACTION_DRAG_EXITED:
                // Reset background when exiting drop zone
                if (view != event.getLocalState()) {
                    view.setBackgroundColor(getColor(android.R.color.holo_blue_light));
                }
                return true;

            case DragEvent.ACTION_DROP:
                // Handle the drop
                if (view != event.getLocalState()) {
                    Object targetTag = view.getTag();
                    if (targetTag != null) {
                        int targetFrameIndex = (int) targetTag;
                        swapFrames(draggedFrameIndex, targetFrameIndex);
                    }
                }
                return true;

            case DragEvent.ACTION_DRAG_ENDED:
                // Reset all backgrounds
                resetFrameButtonBackgrounds();
                if (event.getLocalState() == view) {
                    view.setAlpha(1.0f);
                }
                isDragging = false;
                draggedFrameIndex = -1;
                return true;

            default:
                return false;
        }
    }

    private void swapFrames(int fromIndex, int toIndex) {
        if (fromIndex == toIndex || fromIndex < 0 || toIndex < 0 || 
            fromIndex >= action.size() || toIndex >= action.size()) {
            return;
        }

        // Swap frames in the action list
        Frame tempFrame = action.get(fromIndex);
        action.set(fromIndex, action.get(toIndex));
        action.set(toIndex, tempFrame);

        // Update button tags and text
        updateFrameButtons();

        Toast.makeText(this, "Swapped frames " + fromIndex + " and " + toIndex, Toast.LENGTH_SHORT).show();
    }

    private void updateFrameButtons() {
        if (linearLayout == null) return;
        
        linearLayout.removeAllViews();
        
        for (int i = 0; i < action.size(); i++) {
            Button button = new Button(this);
            String buttonText;
            if (i == 0) {
                buttonText = "N";
            } else {
                buttonText = action.get(i).pause == 0.5 ? "N" + i : "F" + i;
            }
            
            button.setText(buttonText);
            button.setTag(i);
            button.setBackground(getDrawable(R.drawable.framelist_button_background));
            button.setTextColor(getColor(R.color.black));
            button.setOnClickListener(this::selectFrame);
            
            // Create final copy for lambda
            final int frameIndex = i;
            button.setOnLongClickListener(v -> {
                showPauseDurationDialog(frameIndex);
                return true;
            });
            button.setOnDragListener(this::handleDrag);
            linearLayout.addView(button);
        }
    }

    private void resetFrameButtonBackgrounds() {
        if (linearLayout == null) return;
        
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View child = linearLayout.getChildAt(i);
            if (child instanceof Button) {
                child.setBackground(getDrawable(R.drawable.framelist_button_background));
            }
        }
    }

    private void showPauseDurationDialog(int frameIndex) {
        if (frameIndex < 0 || frameIndex >= action.size()) return;
        
        Frame frame = action.get(frameIndex);
        double currentPause = frame.pause;
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Set Pause Duration for Frame " + frameIndex);
        
        // Create a linear layout for the dialog content
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);
        
        // Add instruction text
        TextView instructionText = new TextView(this);
        instructionText.setText("Set how long this frame should pause (in seconds):");
        instructionText.setTextSize(16);
        instructionText.setPadding(0, 0, 0, 20);
        layout.addView(instructionText);
        
        // Add current pause display
        TextView currentText = new TextView(this);
        currentText.setText("Current pause: " + currentPause + " seconds");
        currentText.setTextSize(14);
        currentText.setTextColor(getColor(android.R.color.darker_gray));
        currentText.setPadding(0, 0, 0, 10);
        layout.addView(currentText);
        
        // Add seekbar for pause duration
        SeekBar pauseSeekBar = new SeekBar(this);
        pauseSeekBar.setMax(100); // 0.0 to 10.0 seconds (0.1 second increments)
        pauseSeekBar.setProgress((int)(currentPause * 10));
        pauseSeekBar.setPadding(0, 10, 0, 10);
        layout.addView(pauseSeekBar);
        
        // Add value display
        TextView valueText = new TextView(this);
        valueText.setText("Pause: " + currentPause + " seconds");
        valueText.setTextSize(16);
        valueText.setGravity(android.view.Gravity.CENTER);
        layout.addView(valueText);
        
        // Update value text when seekbar changes
        pauseSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    double newPause = progress / 10.0;
                    valueText.setText("Pause: " + newPause + " seconds");
                }
            }
            
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        builder.setView(layout);
        
        builder.setPositiveButton("Set", (dialog, which) -> {
            double newPause = pauseSeekBar.getProgress() / 10.0;
            frame.pause = newPause;
            
            // Update the frame button text to show if it's a pause frame
            updateFrameButtons();
            
            Toast.makeText(this, "Frame " + frameIndex + " pause set to " + newPause + " seconds", Toast.LENGTH_SHORT).show();
        });
        
        builder.setNegativeButton("Cancel", null);
        
        builder.show();
    }

    // Group Control Methods
    private void showGroupSelectionInfo() {
        int selectedCount = 0;
        StringBuilder selectedMotors = new StringBuilder();
        
        for (int i = 0; i < NUM_MOTORS; i++) {
            if (motorCheckBoxes[i] != null && motorCheckBoxes[i].isChecked()) {
                selectedCount++;
                if (selectedMotors.length() > 0) selectedMotors.append(", ");
                selectedMotors.append("M").append(i + 1);
            }
        }
        
        if (selectedCount > 0) {
            Toast.makeText(this, "Group: " + selectedMotors.toString() + " (" + selectedCount + " motors)", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No motors selected for group", Toast.LENGTH_SHORT).show();
        }
    }

    private void applyAngleToSelectedMotors(int angle) {
        boolean anySelected = false;
        
        for (int i = 0; i < NUM_MOTORS; i++) {
            if (motorCheckBoxes[i] != null && motorCheckBoxes[i].isChecked()) {
                motorPositions[i] = angle;
                if (motorButtons[i] != null) {
                    motorButtons[i].setText("M" + (i + 1) + "\n" + angle + "°");
                }
                anySelected = true;
            }
        }
        
        if (anySelected) {
            Toast.makeText(this, "Applied angle " + angle + "° to selected motors", Toast.LENGTH_SHORT).show();
        }
    }

    // Playback Visual Indication Methods
    private void highlightCurrentFrame(int frameIndex) {
        if (linearLayout == null) return;
        
        // Clear all frame highlighting first
        clearFrameHighlighting();
        
        // Find and highlight the current frame button
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View child = linearLayout.getChildAt(i);
            if (child instanceof Button) {
                Object tag = child.getTag();
                if (tag != null && (int) tag == frameIndex) {
                    // Highlight current frame with green background
                    child.setBackgroundColor(getColor(android.R.color.holo_green_light));
                    break;
                }
            }
        }
    }

    private void clearFrameHighlighting() {
        if (linearLayout == null) return;
        
        // Reset all frame button backgrounds
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View child = linearLayout.getChildAt(i);
            if (child instanceof Button) {
                child.setBackground(getDrawable(R.drawable.framelist_button_background));
            }
        }
    }
}


