package com.example.pathfindingsimulator;

import android.os.AsyncTask;
import android.util.Log;
import com.example.pathfindingsimulator.TcpClient;
import java.lang.reflect.Array;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Arrays;
import java.util.Collections;

public class RobotCom {
    public Long[] BAUDRATES = {2000000L, 1000000L, 500000L, 222222L, 117647L, 100000L, 57142L, 9615L};
    public byte[] LatestReceivedBytes = new byte[512];
    byte[] LuciPacket = new byte[22];
    public MotorTypes MOTORTYPES = new MotorTypes();
    float[] angles = new float[2];
    public TcpClient mTcpClient;
    public String serverip;
    private ConnectionListener connectionListener;

    public interface ConnectionListener {
        void onConnectionSuccess();
        void onConnectionFailure(String errorMessage);
    }

    public RobotCom(ConnectionListener listener) {
        this.connectionListener = listener;
    }

    public class MotorTypes {
        public int AX12 = 0;
        public int AX18 = 1;
        public int MX106 = 4;
        public int MX28 = 2;
        public int MX64 = 3;
        public int XL320 = 5;

        public MotorTypes() {
        }
    }

    public class ConnectTask extends AsyncTask<String, String, TcpClient> {
        public ConnectTask() {
        }

        /* access modifiers changed from: protected */
        public TcpClient doInBackground(String... message) {
            RobotCom.this.mTcpClient = new TcpClient(new TcpClient.OnMessageReceived() {
                public void messageReceived(String message) {
                    ConnectTask.this.publishProgress(new String[]{message});
                }
            });
            RobotCom.this.mTcpClient.SERVER_IP = RobotCom.this.serverip;
            RobotCom.this.mTcpClient.SERVER_PORT = 7777;
            RobotCom.this.mTcpClient.run();
            return RobotCom.this.mTcpClient;
        }

        /* access modifiers changed from: protected */
        public void onPostExecute(TcpClient client) {
            super.onPostExecute(client);
            if (client != null && client.isConnected()) {
                if (connectionListener != null) {
                    connectionListener.onConnectionSuccess();
                }
            } else {
                if (connectionListener != null) {
                    connectionListener.onConnectionFailure("Failed to connect to robot.");
                }
            }
        }

        /* access modifiers changed from: protected */
        public void onProgressUpdate(String... values) {
            super.onProgressUpdate(values);
            Log.d("test", "response " + values[0]);
        }
    }

    public void sendTCP(byte[] x) {
        new sendMessageBytes().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new byte[][]{x});
    }

    public void openTcp(String ip) {
        this.serverip = ip;
        new ConnectTask().execute(new String[]{""});
    }

    public class sendMessageBytes extends AsyncTask<byte[], Void, String> {
        public sendMessageBytes() {
        }

        /* access modifiers changed from: protected */
        public String doInBackground(byte[]... params) {
            try {
                RobotCom.this.mTcpClient.sendMessage(params[0]);
                Log.d("LUCI_Tx", "" + Arrays.toString(params[0]));
                return "Executed";
            } catch (Exception e) {
                Log.e("SOCKET", "exception", e);
                return "Executed";
            }
        }
    }

    public void direct_play(String filename) {
        byte[] data = ("PLAYITEM:DIRECT:http://" + getIPAddress(true) + ":12345/" + filename).getBytes();
        int LuciLength = data.length;
        byte[] lucilengthbytes = getLHbytes(LuciLength);
        byte[] LUCI_packet = new byte[(LuciLength + 10)];
        System.arraycopy(new byte[]{0, 0, 2, 41, 0, 0, 0, 0, lucilengthbytes[0], lucilengthbytes[1]}, 0, LUCI_packet, 0, 10);
        System.arraycopy(data, 0, LUCI_packet, 10, data.length);
        new sendMessageBytes().execute(new byte[][]{LUCI_packet});
    }

    public static String getIPAddress(boolean useIPv4) {
        try {
            for (NetworkInterface intf : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (intf.getName().contains("wlan0")) {
                    for (InetAddress addr : Collections.list(intf.getInetAddresses())) {
                        if (!addr.isLoopbackAddress()) {
                            String sAddr = addr.getHostAddress();
                            boolean isIPv4 = sAddr.indexOf(58) < 0;
                            if (useIPv4) {
                                if (isIPv4) {
                                    return sAddr;
                                }
                            } else if (!isIPv4) {
                                int delim = sAddr.indexOf(37);
                                return delim < 0 ? sAddr.toUpperCase() : sAddr.substring(0, delim).toUpperCase();
                            }
                        }
                    }
                    continue;
                }
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    public class sendAndReceiveMessageBytes extends AsyncTask<byte[], Void, String> {
        public sendAndReceiveMessageBytes() {
        }

        /* access modifiers changed from: protected */
        public String doInBackground(byte[]... params) {
            try {
                RobotCom.this.mTcpClient.readMessage();
                Thread.sleep(10);
                RobotCom.this.mTcpClient.sendMessage(params[0]);
                Thread.sleep(100);
                byte[] reply = RobotCom.this.mTcpClient.readMessage();
                if (reply.length > 1) {
                    RobotCom.this.LatestReceivedBytes = reply;
                    float roll_Float = Float.intBitsToFloat((RobotCom.this.LatestReceivedBytes[10] & 255) | ((RobotCom.this.LatestReceivedBytes[11] & 255) << 8) | ((RobotCom.this.LatestReceivedBytes[12] & 255) << 16) | ((RobotCom.this.LatestReceivedBytes[13] & 255) << 24));
                    float pitch_Float = Float.intBitsToFloat(((RobotCom.this.LatestReceivedBytes[16] & 255) << 16) | (RobotCom.this.LatestReceivedBytes[14] & 255) | ((RobotCom.this.LatestReceivedBytes[15] & 255) << 8) | ((RobotCom.this.LatestReceivedBytes[17] & 255) << 24));
                    RobotCom.this.angles[0] = roll_Float;
                    RobotCom.this.angles[1] = pitch_Float;
                    Log.d("LUCI_RxTx", "" + String.valueOf(roll_Float) + "," + String.valueOf(pitch_Float));
                    return "executed";
                }
                Log.d("LUCI_RxTx", "Not got anything");
                return "executed";
            } catch (Exception e) {
                Log.e("SOCKET", "exception", e);
                return "executed";
            }
        }
    }

    public byte[] getLHbytes(int x) {
        return new byte[]{(byte) (x & 255), (byte) ((x >> 8) & 255)};
    }

    public void setWheelModeSyncAxMx(int[] ids, int[] motortypes, long baudRate) {
        byte[][] datas = (byte[][]) Array.newInstance(byte.class, new int[]{ids.length, 4});
        for (int i = 0; i < ids.length; i++) {
            if (motortypes[i] == this.MOTORTYPES.AX12 || motortypes[i] == this.MOTORTYPES.AX18) {
                datas[i][0] = 0;
                datas[i][1] = 0;
                datas[i][2] = 0;
                datas[i][3] = 0;
            } else if (motortypes[i] == this.MOTORTYPES.MX28 || motortypes[i] == this.MOTORTYPES.MX64 || motortypes[i] == this.MOTORTYPES.MX106) {
                datas[i][0] = 0;
                datas[i][1] = 0;
                datas[i][2] = 0;
                datas[i][3] = 0;
            }
        }
        byte[] lucipacket = LUCI_createPacket(254, 0, LUCI_WriteUARTPacket(baudRate, syncWriteAxMxPacket(4, 6, ids, datas)), (byte[]) null);
        new sendMessageBytes().execute(new byte[][]{lucipacket});
    }

    /* access modifiers changed from: protected */
    public byte[] LuciSingleReadUartPacket(int baudRate, byte bytes2Read, byte[] uartPacket) {
        byte[] RUPacket = new byte[(uartPacket.length + 6)];
        int baudrate = Arrays.asList(this.BAUDRATES).indexOf(Long.valueOf((long) baudRate));
        RUPacket[0] = 0;
        RUPacket[1] = (byte) baudrate;
        RUPacket[2] = 1;
        RUPacket[3] = 0;
        RUPacket[4] = bytes2Read;
        RUPacket[5] = (byte) uartPacket.length;
        System.arraycopy(uartPacket, 0, RUPacket, 6, uartPacket.length);
        return RUPacket;
    }

    /* access modifiers changed from: protected */
    public byte[] readPacketAxMx(byte id) {
        return new byte[]{-1, -1, id, 4, 2, 24, 20, (byte) (255 - (((byte) ((((id + 4) + 2) + 24) + 20)) & 255))};
    }

    public void readSingleAxMx(byte id, byte motorType, int baudRate) {
        byte[] lucipacket = LUCI_createPacket(254, 1, LuciSingleReadUartPacket(baudRate, (byte) 26, readPacketAxMx(id)), (byte[]) null);
        new sendAndReceiveMessageBytes().execute(new byte[][]{lucipacket});
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Log.d("Latest Bytes Received", Arrays.toString(this.LatestReceivedBytes));
    }

    public void writeDegreesSyncAxMx(int[] ids, int[] motortypes, float[] degrees, float[] rpms, long baudRate) {
        int[] iArr = ids;
        byte[][] datas = (byte[][]) Array.newInstance(byte.class, new int[]{iArr.length, 4});
        for (int i = 0; i < iArr.length; i++) {
            if (motortypes[i] == this.MOTORTYPES.AX12 || motortypes[i] == this.MOTORTYPES.AX18) {
                double d = (double) degrees[i];
                Double.isNaN(d);
                int goalPos = (int) ((d / 300.0d) * 1023.0d);
                double d2 = (double) rpms[i];
                Double.isNaN(d2);
                byte[] goalPosBytes = getLHbytes(goalPos);
                byte[] goalVelBytes = getLHbytes((int) ((d2 / 114.0d) * 1023.0d));
                datas[i][0] = goalPosBytes[0];
                datas[i][1] = goalPosBytes[1];
                datas[i][2] = goalVelBytes[0];
                datas[i][3] = goalVelBytes[1];
            } else if (motortypes[i] == this.MOTORTYPES.MX28 || motortypes[i] == this.MOTORTYPES.MX64 || motortypes[i] == this.MOTORTYPES.MX106) {
                double d3 = (double) degrees[i];
                Double.isNaN(d3);
                double d4 = (double) rpms[i];
                Double.isNaN(d4);
                byte[] goalPosBytes2 = getLHbytes((int) ((d3 / 360.0d) * 4095.0d));
                byte[] goalVelBytes2 = getLHbytes((int) ((d4 / 117.0d) * 1023.0d));
                datas[i][0] = goalPosBytes2[0];
                datas[i][1] = goalPosBytes2[1];
                datas[i][2] = goalVelBytes2[0];
                datas[i][3] = goalVelBytes2[1];
            }
        }
        byte[] lucipacket = LUCI_createPacket(254, 0, LUCI_WriteUARTPacket(baudRate, syncWriteAxMxPacket(4, 30, iArr, datas)), (byte[]) null);
        new sendMessageBytes().execute(new byte[][]{lucipacket});
    }

    /* access modifiers changed from: package-private */
    public void request_video_connection() {
        byte[] lucipacket = LUCI_createPacket(259, 0, new byte[]{0}, (byte[]) null);
        new sendMessageBytes().execute(new byte[][]{lucipacket});
    }

    /* access modifiers changed from: package-private */
    public int map(int x, int in_min, int in_max, int out_min, int out_max) {
        return (((x - in_min) * (out_max - out_min)) / (in_max - in_min)) + out_min;
    }

    /* access modifiers changed from: package-private */
    public float map1(float x, float in_min, float in_max, float out_min, float out_max) {
        return (((x - in_min) * (out_max - out_min)) / (in_max - in_min)) + out_min;
    }

    /* access modifiers changed from: package-private */
    public void setMotorPWM(MotorandLED motorandLED, byte direction, int velocity) {
        motorandLED.set_dir(direction, (byte) 1);
        motorandLED.set_vel((byte) map(velocity, 0, 100, 30, 100), (byte) 1);
        motorandLED.set_dir(direction, (byte) 2);
        motorandLED.set_vel((byte) map(velocity, 0, 100, 30, 100), (byte) 2);
        byte[] dataTosend = motorandLED.send_data();
        byte[] luciPacket = new byte[(dataTosend.length + 10)];
        System.arraycopy(new byte[]{0, 0, 2, -2, 0, 0, 0, 0, (byte) dataTosend.length, 0}, 0, luciPacket, 0, 10);
        System.arraycopy(dataTosend, 0, luciPacket, 10, dataTosend.length);
        new sendMessageBytes().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new byte[][]{luciPacket});
    }

    public void setOutput(int gpio) {
        new sendMessageBytes().execute(new byte[][]{new byte[]{0, 0, 2, -2, 0, 0, 0, 0, 9, 0, 3, 6, 0, 0, 0, 0, 1, (byte) gpio, 1}});
    }

    public void setGPIO(int gpio, int state) {
        new sendMessageBytes().execute(new byte[][]{new byte[]{0, 0, 2, -2, 0, 0, 0, 0, 9, 0, 3, 4, 0, 0, 0, 1, 1, (byte) gpio, (byte) state}});
    }

    public float[] LUCI_createBarePacket(int mbnum, byte[] packet0) {
        byte[] lHbytes = getLHbytes(packet0.length);
        byte[] mbnumbytes = getLHbytes(mbnum);
        int LuciLength = packet0.length;
        byte[] lucilengthbytes = getLHbytes(LuciLength);
        byte[] LUCI_packet = new byte[(LuciLength + 10)];
        System.arraycopy(new byte[]{0, 0, 2, mbnumbytes[0], mbnumbytes[1], 0, 0, 0, lucilengthbytes[0], lucilengthbytes[1]}, 0, LUCI_packet, 0, 10);
        System.arraycopy(packet0, 0, LUCI_packet, 10, packet0.length);
        new sendAndReceiveMessageBytes().execute(new byte[][]{LUCI_packet});
        return this.angles;
    }

    public byte[] LUCI_createPacket(int mbnum, int mode, byte[] packet0, byte[] packet1) {
        int i = mode;
        byte[] bArr = packet0;
        if (i == 4 || i == 5) {
            return new byte[]{0, 0, 2};
        }
        byte[] packet0lenbytes = getLHbytes(bArr.length);
        byte[] packet1lenbytes = getLHbytes(0);
        byte[] mbnumbytes = getLHbytes(mbnum);
        int LuciLength = bArr.length + 0 + 5;
        byte[] lucilengthbytes = getLHbytes(LuciLength);
        byte[] LUCI_packet = new byte[(LuciLength + 10)];
        System.arraycopy(new byte[]{0, 0, 2, mbnumbytes[0], mbnumbytes[1], 0, 0, 0, lucilengthbytes[0], lucilengthbytes[1], (byte) i, packet0lenbytes[0], packet0lenbytes[1], packet1lenbytes[0], packet1lenbytes[1]}, 0, LUCI_packet, 0, 15);
        System.arraycopy(bArr, 0, LUCI_packet, 15, bArr.length);
        return LUCI_packet;
    }

    public byte[] LUCI_WriteUARTPacket(long baudRate, byte[] uartPacket) {
        int bIndex = Arrays.asList(this.BAUDRATES).indexOf(Long.valueOf(baudRate));
        byte[] luciuartpacket = new byte[(uartPacket.length + 2)];
        System.arraycopy(uartPacket, 0, luciuartpacket, 2, uartPacket.length);
        luciuartpacket[0] = 0;
        luciuartpacket[1] = (byte) bIndex;
        return luciuartpacket;
    }

    public byte[] syncWriteAxMxPacket(int lenofdata, int startaddress, int[] ids, byte[][] datas) {
        int len = ((lenofdata + 1) * ids.length) + 4;
        byte[] sync_packet = new byte[(len + 4)];
        System.arraycopy(new byte[]{-1, -1, -2, (byte) len, -125, (byte) startaddress, (byte) lenofdata}, 0, sync_packet, 0, 7);
        int crc = len + 254 + 131 + startaddress + lenofdata;
        int j = 0;
        while (j < ids.length) {
            sync_packet[((lenofdata + 1) * j) + 7] = (byte) ids[j];
            int crc2 = crc + ids[j];
            for (int k = 0; k < lenofdata; k++) {
                sync_packet[((lenofdata + 1) * j) + 7 + k + 1] = datas[j][k];
                crc2 += datas[j][k];
            }
            j++;
            crc = crc2;
        }
        sync_packet[(((lenofdata + 1) * ids.length) + 8) - 1] = (byte) (255 - (crc & 255));
        return sync_packet;
    }
}
