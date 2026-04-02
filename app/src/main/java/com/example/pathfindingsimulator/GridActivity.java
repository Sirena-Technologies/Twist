package com.example.pathfindingsimulator;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MenuCompat;
import android.graphics.Color;

import androidx.core.view.ViewCompat;  // ✅ Use this for ViewCompat

import android.util.Log;
import android.view.InputDevice;       // ✅ Replaces InputDeviceCompat
import android.view.Menu;              // ✅ Use Menu instead of SupportMenu
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.PopupMenu;
import android.view.MenuItem;
import android.widget.Toast;
import android.widget.ImageView;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GridActivity extends AppCompatActivity implements RobotCom.ConnectionListener {
    emotion_bundle EB;
    public boolean conn = false, pressed = false;
    GridActivity GA;
    GridView grid;
    int height = 0;
    int i;
    String ip;
    int j;
    RobotCom robot;
    GameView videoScreen;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        this.EB = new emotion_bundle();
        this.EB.initialise_dictionary();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);
        
        // Setup the red toolbar
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("                                                                                                 TWIST");
        }
        
        final Button Connect = findViewById(R.id.Connect);
        final Button selectAction = findViewById(R.id.select_action);
        final ImageView spiderLogo = findViewById(R.id.spider_logo); // Get reference to spider_logo
        spiderLogo.setVisibility(View.INVISIBLE); // Hide initially since device starts disconnected
        Connect.setText("Connect"); // Set initial button text to show current state
        this.ip = getIntent().getStringExtra("ip_add1");
        final Robot RoboticArm = new Robot();
        this.EB.GRID = this.grid;
        this.robot = new RobotCom(this);

        // Setup the select action button with popup menu
        selectAction.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(GridActivity.this, selectAction);
            popup.getMenu().add("Select Action");
            popup.getMenu().add("wakeup");
            popup.getMenu().add("angry");
            popup.getMenu().add("fear");
            popup.getMenu().add("walking_stance");
            popup.getMenu().add("stable_stance");
            popup.getMenu().add("recognised");
            popup.getMenu().add("excited");
            popup.getMenu().add("yoga");
            popup.getMenu().add("greet");
            popup.getMenu().add("happy");
            popup.getMenu().add("sun bathing");
            popup.getMenu().add("showoff");
            popup.getMenu().add("Dance");

            // Add user-saved actions from internal storage
            try {
                String[] files = fileList();
                if (files != null) {
                    for (String f : files) {
                        if (f.endsWith(".txt")) {
                            String name = f.replace(".txt", "");
                            popup.getMenu().add(name);
                        }
                    }
                }
            } catch (Exception ignored) {}

            popup.setOnMenuItemClickListener(item -> {
                String selectedAction = item.getTitle().toString();
                if (!selectedAction.equals("Select Action")) {
                    if (selectedAction.equals("Dance")) {
                        EB.Dance();
                    } else if (
                        selectedAction.equals("wakeup") ||
                        selectedAction.equals("angry") ||
                        selectedAction.equals("fear") ||
                        selectedAction.equals("walking_stance") ||
                        selectedAction.equals("stable_stance") ||
                        selectedAction.equals("recognised") ||
                        selectedAction.equals("excited") ||
                        selectedAction.equals("yoga") ||
                        selectedAction.equals("greet") ||
                        selectedAction.equals("happy") ||
                        selectedAction.equals("sun bathing") ||
                        selectedAction.equals("showoff")
                    ) {
                        Expression(selectedAction);
                    } else {
                        // Treat as user-saved action
                        playSavedAction(selectedAction, RoboticArm);
                    }
                }
                return true;
            });

            popup.show();
        });

        videoScreen = findViewById(R.id.gv_video);
        conn = true;
        new VideoTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR);

        ((Button) findViewById(R.id.UP)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.EB.front();
            }
        });
        ((Button) findViewById(R.id.DOWN)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.EB.back();
            }
        });
        ((Button) findViewById(R.id.LEFT)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.EB.left90();
            }
        });
        ((Button) findViewById(R.id.RIGHT)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.EB.right90();
            }
        });

        // Neutral button click listener
        ((Button) findViewById(R.id.NEUTRAL)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                GridActivity.this.EB.neutral();
            }
        });

        // Record button click -> open Record & Play directly
        ((Button) findViewById(R.id.RECORD)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent rec = new Intent(GridActivity.this, RecordAndPlay.class);
                rec.putExtra("ip_add", GridActivity.this.ip);
                startActivity(rec);
            }
        });

        // Spy2 image click listener for greet action
        ((ImageView) findViewById(R.id.spider_logo)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                GridActivity.this.EB.greet();
            }
        });

        if (Connect == null) {
            Log.e("GridActivity", "Connect button not found! Check your layout XML.");
        } else {
            Log.d("GridActivity", "Connect button found. Setting click listener.");
        }
        Connect.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Log.d("GridActivity", "Connect button pressed!");
                if (Connect.getText().toString().equals("Connect")) {
                    // Currently disconnected, so connect
                    Connect.setText("Connected");
                    
                    // Show the spider_logo when connecting
                    spiderLogo.setVisibility(View.VISIBLE);

                    Log.d("GridActivity", "Attempting to connect to robot at IP: " + GridActivity.this.ip);
                    // This will now trigger the callback in emotion_bundle on success
                    GridActivity.this.EB.Connect_eb(GridActivity.this.ip);
                } else if (Connect.getText().toString().equals("Connected")) {
                    // Currently connected, so disconnect
                    Connect.setText("DisConnect");
                    
                    // Hide the spider_logo when disconnecting
                    spiderLogo.setVisibility(View.INVISIBLE);
                    
                    Log.d("GridActivity", "Disconnecting from robot at IP: " + GridActivity.this.ip);
                    GridActivity.this.EB.Connect_eb(GridActivity.this.ip);
                } else if (Connect.getText().toString().equals("DisConnect")) {
                    // Currently disconnecting, go back to connect
                    Connect.setText("Connect");
                    
                    // Keep spider hidden when going back to connect state
                    spiderLogo.setVisibility(View.INVISIBLE);
                    
                    Log.d("GridActivity", "Ready to connect again");
                }
            }
        });
    }

    private void playSavedAction(String actionName, Robot RoboticArm) {
        try {
            FileInputStream fis = openFileInput(actionName + ".txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            String line = reader.readLine();
            reader.close();
            fis.close();

            if (line == null || line.trim().isEmpty()) {
                Toast.makeText(this, "Empty action file", Toast.LENGTH_SHORT).show();
                return;
            }

            String[] frames = line.split("E");
            new Thread(() -> {
                for (String frameData : frames) {
                    if (frameData.trim().isEmpty()) continue;

                    try {
                        int dIndex = frameData.indexOf("D");
                        int pIndex = frameData.indexOf("P");
                        if (dIndex == -1 || pIndex == -1 || pIndex <= dIndex) continue;

                        double duration = Double.parseDouble(frameData.substring(0, dIndex));
                        double pause = Double.parseDouble(frameData.substring(dIndex + 1, pIndex));
                        String positionsStr = frameData.substring(pIndex + 1);
                        String[] positionValues = positionsStr.split("A");
                        if (positionValues.length != 12) continue;

                        float[] positions = new float[12];
                        float[] rpms = new float[12];
                        for (int i = 0; i < 12; i++) {
                            positions[i] = Float.parseFloat(positionValues[i]);
                            rpms[i] = 30.0f;
                        }

                        robot.writeDegreesSyncAxMx(
                                byteArrayToIntArray(RoboticArm.IDs),
                                byteArrayToIntArray(RoboticArm.MotorTypes),
                                positions,
                                rpms,
                                (long) RoboticArm.Baudrate
                        );

                        try { Thread.sleep((long) (duration * 1000)); } catch (InterruptedException ignored) {}
                        try { Thread.sleep((long) (pause * 1000)); } catch (InterruptedException ignored) {}
                    } catch (Exception ignored) {}
                }
            }).start();

            Toast.makeText(this, "Playing: " + actionName, Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to play action", Toast.LENGTH_SHORT).show();
        }
    }

    private int[] byteArrayToIntArray(byte[] byteArray) {
        int[] intArray = new int[byteArray.length];
        for (int i = 0; i < byteArray.length; i++) {
            intArray[i] = byteArray[i] & 0xFF;
        }
        return intArray;
    }
    @Override
    public void onConnectionSuccess() {
        // This method is called when the connection is successful
        Log.d("GridActivity", "Connection successful from GridActivity. Robot should be moving to neutral.");
        Toast.makeText(GridActivity.this, "Robot connected successfully!", Toast.LENGTH_SHORT).show();
        // The neutral position movement is now handled by emotion_bundle's onConnectionSuccess
    }

    @Override
    public void onConnectionFailure(String errorMessage) {
        // This method is called when the connection fails
        Log.e("GridActivity", "Connection failed from GridActivity: " + errorMessage);
        Toast.makeText(GridActivity.this, "Connection failed: " + errorMessage, Toast.LENGTH_LONG).show();
        // Reset button state on failure if needed
        Button Connect = findViewById(R.id.Connect);
        if (Connect != null) {
            Connect.setText("Connect");
            Connect.setBackgroundColor(Color.parseColor("#4CAF50"));
        }
    }

    public static byte[] toByteArray(List<Byte> in) {
        final int n = in.size();
        byte ret[] = new byte[n];
        for (int i = 0; i < n; i++) {
            ret[i] = in.get(i);
        }
        return ret;
    }
    private class VideoTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            if (conn) {
                try {
                    String msg = "REQUEST_VIDEO_LINK";
                    msg = msg.concat("\nFOR_IP:");
                    msg = msg.concat(ip);

                    InetAddress group = null;

                    group = InetAddress.getByName("239.255.255.250");
                    MulticastSocket s = null;
                    s = new MulticastSocket(1700);
                    s.joinGroup(group);
                    DatagramPacket hi = new DatagramPacket(msg.getBytes(), msg.length(),
                            group, 1700);
                    s.send(hi);
                    byte[] buf = new byte[1000];
                    DatagramPacket recv = new DatagramPacket(buf, buf.length);
                    s.setSoTimeout(1000);
                    String received_link = "\n";
                    try {
                        s.receive(recv);
                        s.receive(recv);
                        received_link = (new String(recv.getData())).substring(0, recv.getLength());

                        Log.d("VIDEOLINK:", received_link);
                    } catch (SocketTimeoutException e) {
                        received_link = "\n";
                    }
                    String[] separated = received_link.split("\n");
                    if (separated.length > 2) {

                        Log.d("multicast ip:", separated[2].split(":")[1]);
                        Log.d("multicast port:", separated[3].split(":")[1]);

                        group = InetAddress.getByName(separated[2].split(":")[1]);
                        int port = Integer.parseInt(separated[3].split(":")[1]);


                        TcpClient vid = new TcpClient(new TcpClient.OnMessageReceived() {
                            @Override
                            //here the messageReceived method is implemented
                            public void messageReceived(String message) {
                                //this method calls the onProgressUpdate
                                publishProgress();
                            }
                        });

                        vid.SERVER_IP = group.toString().replace("/", "");
                        vid.SERVER_PORT = port;
                        vid.run();
                        List<Byte> video_data_temp = new ArrayList<Byte>();
                        Bitmap image;

                        while (conn) {
                            try {
                                byte[] vdata = vid.readVideo();
                                int sindex = -1;
                                int eindex = -1;

                                if (vdata.length > 5) {
                                    for (int i = 0; i < vdata.length - 1; i++) {
                                        if (vdata[i] == -1 && vdata[i + 1] == -40) {
                                            sindex = i;
                                        }
                                        if (vdata[i] == -1 && vdata[i + 1] == -39) {
                                            eindex = i + 2;
                                        }
                                    }
                                }

                                if (sindex != -1 && eindex != -1) {
                                    byte[] final_bytes = Arrays.copyOfRange(vdata, sindex, eindex);
                                    Bitmap finalImage = android.graphics.BitmapFactory.decodeByteArray(final_bytes, 0, final_bytes.length);
                                    video_data_temp.clear();

                                    // Only update UI on the main thread
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            if (videoScreen != null && finalImage != null) {
                                                Canvas c = null;
                                                try {
                                                    videoScreen.bmp = finalImage;
                                                    c = videoScreen.getHolder().lockCanvas();
                                                    if (c != null) {
                                                        synchronized (videoScreen.getHolder()) {
                                                            videoScreen.Draw(c);
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    Log.e("VideoTask", "Error drawing on canvas: " + e.getMessage());
                                                } finally {
                                                    if (c != null) {
                                                        videoScreen.getHolder().unlockCanvasAndPost(c);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } else if (sindex == -1 && eindex == -1 && vdata.length > 5) {
                                    for (int i = 0; i < vdata.length; i++) {
                                        video_data_temp.add(vdata[i]);
                                    }
                                }
                            } catch (Exception e) {
                                Log.e("VideoTask", "Error in video stream: ", e);
                            }
                        }
                        vid.stopClient();
                    } else {
                        //StandAlone TCP IMAGE STREAM
                        robot.request_video_connection();
                        Thread.sleep(1000);
                        TcpClient vid = new TcpClient(new TcpClient.OnMessageReceived() {
                            @Override
                            //here the messageReceived method is implemented
                            public void messageReceived(String message) {
                                //this method calls the onProgressUpdate
                                publishProgress();
                            }
                        });

                        vid.SERVER_IP = ip;
                        vid.SERVER_PORT = 10000;
                        vid.run();
                        List<Byte> video_data_temp = new ArrayList<Byte>();
                        Bitmap image;

                        while (conn) {
                            try {
                                byte[] vdata = vid.readVideo();
                                int sindex = -1;
                                int eindex = -1;

                                if (vdata.length > 5) {
                                    for (int i = 0; i < vdata.length - 1; i++) {
                                        if (vdata[i] == -1 && vdata[i + 1] == -40) {
                                            sindex = i;
                                        }
                                        if (vdata[i] == -1 && vdata[i + 1] == -39) {
                                            eindex = i + 2;
                                        }
                                    }
                                }

                                if (sindex != -1 && eindex != -1) {
                                    byte[] final_bytes = Arrays.copyOfRange(vdata, sindex, eindex);
                                    Bitmap finalImage = android.graphics.BitmapFactory.decodeByteArray(final_bytes, 0, final_bytes.length);
                                    video_data_temp.clear();

                                    // Only update UI on the main thread
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            if (videoScreen != null && finalImage != null) {
                                                Canvas c = null;
                                                try {
                                                    videoScreen.bmp = finalImage;
                                                    c = videoScreen.getHolder().lockCanvas();
                                                    if (c != null) {
                                                        synchronized (videoScreen.getHolder()) {
                                                            videoScreen.Draw(c);
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    Log.e("VideoTask", "Error drawing on canvas: " + e.getMessage());
                                                } finally {
                                                    if (c != null) {
                                                        videoScreen.getHolder().unlockCanvasAndPost(c);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } else if (sindex == -1 && eindex == -1 && vdata.length > 5) {
                                    for (int i = 0; i < vdata.length; i++) {
                                        video_data_temp.add(vdata[i]);
                                    }
                                }
                            } catch (Exception e) {
                                Log.e("VideoTask", "Error in video stream: ", e);
                            }
                        }
                        vid.stopClient();
                    }

                } catch (Exception e) {
                    Log.e("VideoTask", "Error in doInBackground: ", e);
                }
            }
            return null;
        }
    }

    public int Expression(String expression) {
        switch (expression) {
            case "wakeup":
                EB.wake_up();
                return 0;
            case "angry":
                EB.angry();
                return 1;
            case "fear":
                EB.fear();
                return 2;
            case "walking_stance":
                EB.Transition_from_neutral_to_walking_stance();
                return 3;
            case "stable_stance":
                EB.Transition_from_walking_stance_to_neutral();
                return 4;
            case "recognised":
                EB.recognise();
                return 5;
            case "excited":
                EB.excited();
                return 6;
            case "yoga":
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        EB.yoga();  // this runs in a background thread
                    }
                }).start();
                return 7;
            case "greet":
                EB.greet();
                return 8;
            case "happy":
                EB.jump();
                return 9;
            case "sun bathing":
                EB.hibernate();
                return 10;
            case "showoff":
                EB.showoff();
                return 11;
            case "Dance":
                EB.Dance();
                return 12;
            default:
                // Handle unknown input
                return -1;
        }
    }

    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        int Expression = Expression(parent.getItemAtPosition(position).toString());
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        if (robot != null && robot.mTcpClient != null) {
            robot.mTcpClient.stopClient();
        }
        if (EB != null && EB.robot != null && EB.robot.mTcpClient != null) {
            EB.robot.mTcpClient.stopClient();
        }
    }

    public class LongOperation extends AsyncTask<String, Void, String> {
        public LongOperation() {
        }

        /* access modifiers changed from: protected */
        public String doInBackground(String... params) {
            GridActivity.this.EB.move();
            return "Executed";
        }
    }
}
