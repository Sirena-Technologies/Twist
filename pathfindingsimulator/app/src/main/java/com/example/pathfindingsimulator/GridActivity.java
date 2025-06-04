package com.example.pathfindingsimulator;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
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
import android.widget.Spinner;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

public class GridActivity extends FragmentActivity implements AdapterView.OnItemSelectedListener {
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
        //this.grid = (GridView) findViewById(R.id.grid);
        final Button Connect = (Button) findViewById(R.id.Connect);
        this.ip = getIntent().getStringExtra("ip_add1");
        Spinner spinner = (Spinner) findViewById(R.id.spinner);
        this.EB.GRID = this.grid;
        this.robot = new RobotCom();
        spinner.setOnItemSelectedListener(this);
        List<String> categories = new ArrayList<>();
        categories.add("Select Action");
        categories.add("wakeup");
        categories.add("angry");
        categories.add("fear");
        categories.add("walking_stance");
        categories.add("stable_stance");
        categories.add("recognised");
        categories.add("excited");
        categories.add("yoga");
        categories.add("greet");
        categories.add("happy");
        categories.add("sun bathing");
        categories.add("showoff");
        videoScreen = findViewById(R.id.gv_video);
        conn = true;
        new VideoTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(dataAdapter);
        /*
        ((Button) findViewById(R.id.start)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.grid.stopClicked = 0;
                GridActivity.this.grid.startClicked = 1;
            }
        });
        ((Button) findViewById(R.id.stop)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                GridActivity.this.grid.startClicked = 0;
                GridActivity.this.grid.stopClicked = 1;
            }
        });

         */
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
/*
        ((Button) findViewById(R.id.dijkstra)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String Dijkstra = GridActivity.this.grid.Dijkstra();
            }
        });

        ((Button) findViewById(R.id.Navigate)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                new LongOperation().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
            }
        });
        ((Button) findViewById(R.id.Reset)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = GridActivity.this.getIntent();
                GridActivity.this.finish();
                GridActivity.this.startActivity(intent);
            }
        });
        */

        Connect.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (Connect.getText().toString().equals("Connect")) {
                    Connect.setText("Disconnect");
                    Connect.setBackgroundColor(Color.parseColor("#FF5733"));  // Custom color

                } else {
                    Connect.setText("Connect");
                    Connect.setBackgroundColor(-16776961);
                }
                GridActivity.this.EB.Connect_eb(GridActivity.this.ip);
            }
        });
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
                            byte[] vdata = vid.readVideo();
                            String vdata_s = new String(vdata, "US-ASCII");

                            int sindex = vdata_s.indexOf("START");
                            int eindex = vdata_s.indexOf("END");
                            if (eindex != -1) {
                                for (int i = 0; i < eindex; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
                                byte[] recvideo = toByteArray(video_data_temp);
                                try {
                                    image = BitmapFactory.decodeByteArray(recvideo, 0, recvideo.length);
                                    if (image != null) {
                                        Canvas c = null;
                                        videoScreen.bmp = image;

                                        c = videoScreen.getHolder().lockCanvas();

                                        synchronized (videoScreen.getHolder()) {
                                            videoScreen.Draw(c);
                                        }
                                        videoScreen.getHolder().unlockCanvasAndPost(c);
                                        vid.socket.getInputStream().reset();
                                    }
                                } catch (Exception e) {
                                }

                            }

                            if (sindex != -1) {
                                video_data_temp.clear();
                                for (int i = sindex + 5; i < vdata.length; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
                            }

                            if (sindex == -1 && eindex == -1 && vdata.length > 5) {
                                for (int i = 0; i < vdata.length; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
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
                            byte[] vdata = vid.readVideo();
                            String vdata_s = new String(vdata, "US-ASCII");

                            int sindex = vdata_s.indexOf("START");
                            int eindex = vdata_s.indexOf("END");
                            if (eindex != -1) {
                                for (int i = 0; i < eindex; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
                                byte[] recvideo = toByteArray(video_data_temp);
                                try {
                                    image = BitmapFactory.decodeByteArray(recvideo, 0, recvideo.length);
                                    if (image != null) {
                                        Canvas c = null;
                                        videoScreen.bmp = image;

                                        c = videoScreen.getHolder().lockCanvas();

                                        synchronized (videoScreen.getHolder()) {
                                            videoScreen.Draw(c);
                                        }
                                        videoScreen.getHolder().unlockCanvasAndPost(c);
                                        vid.socket.getInputStream().reset();
                                    }
                                } catch (Exception e) {
                                }

                            }

                            if (sindex != -1) {
                                video_data_temp.clear();
                                for (int i = sindex + 5; i < vdata.length; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
                            }

                            if (sindex == -1 && eindex == -1 && vdata.length > 5) {
                                for (int i = 0; i < vdata.length; i++) {
                                    video_data_temp.add(vdata[i]);
                                }
                            }

                        }
                        vid.stopClient();


                    }
                } catch (UnknownHostException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */


    //public int Expression(java.lang.String r3) {

        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 1
            switch(r0) {
                case -2062344012: goto L_0x0102;
                case -1385863765: goto L_0x00f8;
                case -1367775363: goto L_0x00ed;
                case -1321239270: goto L_0x00e2;
                case -899765118: goto L_0x00d7;
                case -795228353: goto L_0x00cd;
                case -579770143: goto L_0x00c2;
                case -140213066: goto L_0x00b8;
                case 113860: goto L_0x00ad;
                case 3138864: goto L_0x00a3;
                case 3714672: goto L_0x0097;
                case 92961185: goto L_0x008c;
                case 93924644: goto L_0x0080;
                case 98619145: goto L_0x0074;
                case 99047136: goto L_0x0068;
                case 103163698: goto L_0x005d;
                case 106940924: goto L_0x0051;
                case 109624925: goto L_0x0046;
                case 429846351: goto L_0x003a;
                case 639014459: goto L_0x002e;
                case 1757705883: goto L_0x0022;
                case 1844321735: goto L_0x0016;
                case 2067305810: goto L_0x000a;
                default: goto L_0x0008;
            }
        L_0x0008:
            goto L_0x010c
        L_0x000a:
            java.lang.String r0 = "showoff"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 21
            goto L_0x010d
        L_0x0016:
            java.lang.String r0 = "neutral"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 12
            goto L_0x010d
        L_0x0022:
            java.lang.String r0 = "surprised"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 9
            goto L_0x010d
        L_0x002e:
            java.lang.String r0 = "sun bathing"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 20
            goto L_0x010d
        L_0x003a:
            java.lang.String r0 = "recognised"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 10
            goto L_0x010d
        L_0x0046:
            java.lang.String r0 = "sorry"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 5
            goto L_0x010d
        L_0x0051:
            java.lang.String r0 = "proud"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 11
            goto L_0x010d
        L_0x005d:
            java.lang.String r0 = "loved"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 6
            goto L_0x010d
        L_0x0068:
            java.lang.String r0 = "happy"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 19
            goto L_0x010d
        L_0x0074:
            java.lang.String r0 = "greet"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 18
            goto L_0x010d
        L_0x0080:
            java.lang.String r0 = "bored"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 13
            goto L_0x010d
        L_0x008c:
            java.lang.String r0 = "angry"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 1
            goto L_0x010d
        L_0x0097:
            java.lang.String r0 = "yoga"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 17
            goto L_0x010d
        L_0x00a3:
            java.lang.String r0 = "fear"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 2
            goto L_0x010d
        L_0x00ad:
            java.lang.String r0 = "shy"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 22
            goto L_0x010d
        L_0x00b8:
            java.lang.String r0 = "walking_stance"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 3
            goto L_0x010d
        L_0x00c2:
            java.lang.String r0 = "confused"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 14
            goto L_0x010d
        L_0x00cd:
            java.lang.String r0 = "wakeup"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 0
            goto L_0x010d
        L_0x00d7:
            java.lang.String r0 = "sleepy"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 8
            goto L_0x010d
        L_0x00e2:
            java.lang.String r0 = "excited"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 16
            goto L_0x010d
        L_0x00ed:
            java.lang.String r0 = "called"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 15
            goto L_0x010d
        L_0x00f8:
            java.lang.String r0 = "sleeping"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 7
            goto L_0x010d
        L_0x0102:
            java.lang.String r0 = "stable_stance"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x010c
            r0 = 4
            goto L_0x010d
        L_0x010c:
            r0 = -1
        L_0x010d:
            switch(r0) {
                case 0: goto L_0x019d;
                case 1: goto L_0x0197;
                case 2: goto L_0x0191;
                case 3: goto L_0x018b;
                case 4: goto L_0x0185;
                case 5: goto L_0x017f;
                case 6: goto L_0x0179;
                case 7: goto L_0x0173;
                case 8: goto L_0x016d;
                case 9: goto L_0x0167;
                case 10: goto L_0x0161;
                case 11: goto L_0x015b;
                case 12: goto L_0x0155;
                case 13: goto L_0x014f;
                case 14: goto L_0x0149;
                case 15: goto L_0x0143;
                case 16: goto L_0x013c;
                case 17: goto L_0x0135;
                case 18: goto L_0x012e;
                case 19: goto L_0x0127;
                case 20: goto L_0x0120;
                case 21: goto L_0x0119;
                case 22: goto L_0x0112;
                default: goto L_0x0110;
            }
        L_0x0110:
            goto L_0x01a3
        L_0x0112:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.shy()
            goto L_0x01a3
        L_0x0119:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.showoff()
            goto L_0x01a3
        L_0x0120:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.hibernate()
            goto L_0x01a3
        L_0x0127:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.jump()
            goto L_0x01a3
        L_0x012e:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.greet()
            goto L_0x01a3
        L_0x0135:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.yoga()
            goto L_0x01a3
        L_0x013c:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.excited()
            goto L_0x01a3
        L_0x0143:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.called()
            goto L_0x01a3
        L_0x0149:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.confused()
            goto L_0x01a3
        L_0x014f:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.bored()
            goto L_0x01a3
        L_0x0155:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.neutral()
            goto L_0x01a3
        L_0x015b:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.proud()
            goto L_0x01a3
        L_0x0161:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.recognise()
            goto L_0x01a3
        L_0x0167:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.surprised()
            goto L_0x01a3
        L_0x016d:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.sleepy()
            goto L_0x01a3
        L_0x0173:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.sleeping()
            goto L_0x01a3
        L_0x0179:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.loved()
            goto L_0x01a3
        L_0x017f:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.sorry()
            goto L_0x01a3
        L_0x0185:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.Transition_from_walking_stance_to_neutral()
            goto L_0x01a3
        L_0x018b:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.Transition_from_neutral_to_walking_stance()
            goto L_0x01a3
        L_0x0191:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.fear()
            goto L_0x01a3
        L_0x0197:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.angry()
            goto L_0x01a3
        L_0x019d:
            com.leartgjoni.app.pathfindingsimulator.emotion_bundle r0 = r2.EB
            r0.wake_up()
        L_0x01a3:
            return r1
        */
       // throw new UnsupportedOperationException("Method not decompiled: com.leartgjoni.app.pathfindingsimulator.GridActivity.Expression(java.lang.String):int");
   // }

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
               // EB.yoga();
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
       // if (this.grid.dijkstrathread.getStatus() == AsyncTask.Status.RUNNING) {
        //    this.grid.dijkstrathread.cancel(true);
       //}
        //super.onStop();
        super.onStop();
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
