package com.example.pathfindingsimulator;

//import androidx.media.session.MediaSessionCompat;

import androidx.core.view.InputDeviceCompat;
import android.view.KeyEvent;
import android.util.Log;
import java.lang.reflect.Array;
import java.util.HashMap;

public class emotion_bundle implements RobotCom.ConnectionListener { // Implement the new interface
    float[] Angle;
    GridActivity GA;
    GridView GRID;
    byte[] bbend = {-1, -1, -2, 40, -125, 30, 2, 1, 0, 2, 4, 0, 2, 7, 0, 2, 10, 0, 2, 5, -112, 1, 2, 88, 2, 11, 88, 2, 8, -112, 1, 12, -18, 2, 3, -1, 0, 6, -18, 2, 9, -1, 0, 44};
    byte[] fbend = {-1, -1, -2, 40, -125, 30, 2, 1, 0, 2, 4, 0, 2, 7, 0, 2, 10, 0, 2, 5, 88, 2, 2, -112, 1, 11, -112, 1, 8, 88, 2, 12, -18, 2, 3, -1, 0, 6, -18, 2, 9, -1, 0, 44};
    int[][] frontx = {new int[]{304, 344, 82, 632, 634, 923, 391, 335, 65, 719, 680, 942}, new int[]{313, 310, 59, 635, 635, 924, 395, 335, 66, 716, 681, 944}, new int[]{323, 277, 40, 638, 635, 924, 398, 335, 67, 713, 682, 946}, new int[]{332, 246, 24, 642, 635, 924, 401, 336, 68, 710, 683, 947}, new int[]{342, 221, 13, 645, 635, 925, 404, 336, 69, 707, 684, 949}, new int[]{352, 203, 5, 649, 635, 925, 408, 337, 70, 704, 685, 950}, new int[]{362, 193, 1, 652, 635, 925, 411, 338, 71, 701, 685, 952}, new int[]{372, 191, 0, 655, 635, 925, 414, 338, 72, 698, 686, 953}, new int[]{383, 198, 3, 659, 635, 925, 417, 339, 73, 694, 687, 954}, new int[]{393, 213, 9, 662, 635, 925, 420, 340, 75, 691, 687, 955}, new int[]{402, 236, 19, 665, 635, 925, 424, 341, 76, 688, 688, 956}, new int[]{412, 264, 33, 669, 635, 924, 427, 342, 78, 685, 688, 957}, new int[]{422, 296, 51, 672, 635, 924, 430, 343, 79, 681, 689, 958}, new int[]{431, 331, 73, 675, 635, 924, 433, 344, 81, 678, 689, 958}, new int[]{432, 344, 81, 679, 634, 923, 429, 325, 69, 675, 690, 959}, new int[]{429, 343, 79, 682, 634, 922, 420, 291, 48, 671, 690, 959}, new int[]{426, 342, 77, 685, 634, 922, 411, 259, 31, 668, 690, 960}, new int[]{423, 341, 76, 689, 633, 921, 401, 231, 17, 665, 690, 960}, new int[]{420, 340, 74, 692, 633, 920, 391, 210, 8, 661, 690, 960}, new int[]{417, 339, 73, 695, 632, 919, 381, 197, 2, 658, 691, 961}, new int[]{413, 338, 72, 698, 632, 918, 371, 191, 0, 655, 691, 961}, new int[]{410, 338, 71, 701, 631, 917, 361, 194, 2, 651, 691, 961}, new int[]{407, 337, 69, 705, 631, 915, 351, 206, 6, 648, 690, 960}, new int[]{404, 336, 68, 708, 630, 914, 341, 225, 14, 644, 690, 960}, new int[]{400, 336, 68, 711, 630, 913, 331, 251, 27, 641, 690, 960}, new int[]{397, 335, 67, 714, 629, 911, 321, 282, 43, 638, 690, 959}, new int[]{394, 335, 66, 717, 628, 909, 312, 316, 63, 634, 690, 959}, new int[]{391, 335, 65, 720, 627, 908, 305, 344, 82, 631, 689, 958}, new int[]{387, 334, 65, 711, 660, 933, 308, 343, 80, 628, 689, 958}, new int[]{384, 334, 64, 701, 692, 956, 311, 342, 78, 624, 688, 957}, new int[]{381, 334, 64, 692, 722, 974, 314, 341, 77, 621, 688, 956}, new int[]{377, 334, 64, 682, 746, 988, 317, 340, 75, 618, 687, 955}, new int[]{374, 333, 63, 672, 764, 997, 320, 339, 74, 615, 687, 954}, new int[]{370, 333, 63, 662, 775, 1003, 323, 339, 72, 611, 686, 953}, new int[]{367, 333, 63, 652, 776, 1003, 326, 338, 71, 608, 685, 951}, new int[]{364, 333, 64, 641, 769, 1000, 330, 337, 70, 605, 684, 950}, new int[]{360, 334, 64, 631, 754, 992, 333, 337, 69, 602, 684, 949}, new int[]{357, 334, 64, 622, 732, 980, 336, 336, 68, 599, 683, 947}, new int[]{354, 334, 64, 612, 704, 963, 339, 336, 67, 596, 682, 946}, new int[]{350, 334, 65, 602, 673, 943, 343, 335, 66, 593, 681, 944}, new int[]{347, 335, 65, 593, 641, 918, 346, 335, 66, 590, 682, 944}, new int[]{344, 335, 66, 592, 628, 909, 349, 334, 65, 599, 716, 966}, new int[]{340, 335, 67, 595, 629, 911, 353, 334, 65, 609, 750, 985}, new int[]{337, 336, 68, 598, 629, 912, 356, 334, 64, 618, 779, 1000}, new int[]{334, 336, 69, 601, 630, 914, 359, 334, 64, 628, 804, 1012}, new int[]{331, 337, 70, 604, 631, 915, 363, 334, 64, 638, 822, 1019}, new int[]{327, 338, 71, 607, 631, 916, 366, 333, 63, 648, 831, 1023}, new int[]{324, 338, 72, 611, 632, 917, 369, 333, 63, 658, 832, 1023}, new int[]{321, 339, 73, 614, 632, 919, 373, 333, 63, 668, 825, 1021}, new int[]{318, 340, 75, 617, 633, 920, 376, 334, 64, 678, 810, 1014}, new int[]{315, 341, 76, 620, 633, 920, 380, 334, 64, 688, 787, 1004}, new int[]{312, 342, 78, 624, 634, 921, 383, 334, 64, 698, 758, 990}, new int[]{308, 343, 79, 627, 634, 922, 386, 334, 65, 707, 725, 972}, new int[]{305, 344, 81, 630, 634, 923, 390, 334, 65, 717, 691, 950}};
    int height = 0;
    int i;
    int j;
    byte[] lbend = {-1, -1, -2, 40, -125, 30, 2, 1, 0, 2, 4, 0, 2, 7, 0, 2, 10, 0, 2, 5, 88, 2, 2, 88, 2, 11, -112, 1, 8, -112, 1, 12, -18, 2, 3, -1, 0, 6, -18, 2, 9, -1, 0, 44};
    byte[] lucipacket;
    byte[] luciuartpacket;
    int[] motor_offset = {0, this.height + 10, 10, 0, this.height + 8, -5, 0, this.height + 10, 10, 0, this.height - 10, -10, 0, 0};
    HashMap<String, Integer> myMap = new HashMap<>();
    int[] neutralangles = {150, 90, 0, 150, 210, 300, 150, 90, 0, 150, 210, 300, 150, 150};
    int[][] packet_front = ((int[][]) Array.newInstance(int.class, new int[]{55, 12}));
    int[][] packet_right = ((int[][]) Array.newInstance(int.class, new int[]{55, 12}));
    byte[] rbend = {-1, -1, -2, 40, -125, 30, 2, 1, 0, 2, 4, 0, 2, 7, 0, 2, 10, 0, 2, 5, -112, 1, 2, -112, 1, 11, 88, 2, 8, 88, 2, 12, -18, 2, 3, -1, 0, 6, -18, 2, 9, -1, 0, 44};
    int[][] rightx = {new int[]{578, 342, 125, 533, 634, 878, 449, 344, KeyEvent.KEYCODE_MEDIA_PAUSE, 488, 689, 913}, new int[]{569, 308, 103, 536, 634, 878, 452, 343, 125, 491, 690, 914}, new int[]{559, 274, 84, 540, 634, 877, 455, 342, 123, 494, 690, 914}, new int[]{550, 245, 69, 543, 634, 876, 458, 341, 122, 498, 690, 915}, new int[]{540, 220, 57, 546, 633, 875, 461, 340, 120, 501, 690, 915}, new int[]{530, 202, 50, 549, 633, 874, 464, 339, 119, 505, 690, 915}, new int[]{520, 193, 46, 553, 632, 873, 467, 339, 117, 508, 691, 916}, new int[]{510, 192, 46, 556, 632, 872, 470, 338, 116, 511, 691, 916}, new int[]{500, 199, 48, 559, 631, 871, 474, 337, 115, 515, 691, 916}, new int[]{490, 214, 55, 562, 631, 870, 477, 337, 114, 518, 690, 915}, new int[]{480, 237, 65, 565, 630, 868, 480, 336, 113, 521, 690, 915}, new int[]{470, 266, 79, 568, 629, 867, 483, 336, 112, 525, 690, 915}, new int[]{461, 299, 97, 572, 629, 865, 487, 335, 111, 528, 690, 914}, new int[]{451, 333, 119, 575, 628, 864, 490, 335, 111, 531, 690, 914}, new int[]{450, 344, KeyEvent.KEYCODE_MEDIA_PLAY, 571, 644, 876, 493, 334, 110, 535, 689, 913}, new int[]{453, 343, 124, 562, 677, 900, 497, 334, 110, 538, 689, 913}, new int[]{456, 342, 122, 552, 707, 920, 500, 334, 109, 541, 688, 912}, new int[]{459, 341, 121, 543, 735, 936, 503, 334, 109, 545, 688, 911}, new int[]{462, 340, 119, 533, 756, 948, 507, 334, 109, 548, 687, 910}, new int[]{466, 339, 118, 523, 770, 956, 510, 333, 108, 551, 687, 909}, new int[]{469, 338, 117, InputDeviceCompat.SOURCE_DPAD, 777, 958, InputDeviceCompat.SOURCE_DPAD, 333, 108, 554, 686, 908}, new int[]{472, 338, 116, 502, 774, 957, 517, 333, 108, 557, 685, 906}, new int[]{475, 337, 114, 492, 763, 952, 520, 334, 109, 561, 684, 905}, new int[]{478, 336, 113, 482, 744, 942, 524, 334, 109, 564, 684, 904}, new int[]{482, 336, 113, 473, 719, 927, 527, 334, 109, 567, 683, 902}, new int[]{485, 335, 112, 463, 689, 908, 530, 334, 110, 570, 682, 901}, new int[]{488, 335, 111, 454, 657, 886, 534, 334, 110, 573, 681, 899}, new int[]{492, 335, 110, 446, 628, 863, 537, 335, 111, 576, 680, 897}, new int[]{495, 334, 110, 449, 628, 865, 540, 335, 111, 567, 714, 920}, new int[]{498, 334, 109, 452, 629, 866, 544, 336, 112, 557, 747, 939}, new int[]{502, 334, 109, 456, 630, 868, 547, 336, 113, 548, 778, 955}, new int[]{505, 334, 109, 459, 630, 869, 550, 337, 114, 538, 803, 966}, new int[]{508, 333, 108, 462, 631, 871, 553, 337, 115, 528, 821, 974}, new int[]{512, 333, 108, 465, 632, 872, 557, 338, 116, 518, 831, 978}, new int[]{515, 333, 108, 468, 632, 873, 560, 339, 118, 508, 833, 979}, new int[]{518, 333, 109, 471, 633, 874, 563, 340, 119, 497, 826, 976}, new int[]{522, 334, 109, 475, 633, 875, 566, 340, 120, 487, 811, 970}, new int[]{525, 334, 109, 478, 633, 876, 569, 341, 122, 478, 788, 960}, new int[]{529, 334, 109, 481, 634, 877, 572, 342, 123, 468, 760, 946}, new int[]{532, 334, 110, 484, 634, 877, 575, 343, 125, 458, 728, 928}, new int[]{535, 335, 110, 488, 634, 878, 578, 342, 125, 449, 693, 906}, new int[]{539, 335, 111, 491, 635, 879, 569, 308, 103, 448, 680, 898}, new int[]{542, 335, 112, 494, 635, 879, 559, 274, 84, 451, 681, 900}, new int[]{545, 336, 113, 498, 635, 879, 550, 245, 69, 454, 682, 902}, new int[]{548, 336, 114, 501, 635, 880, 540, 220, 57, 457, 683, 903}, new int[]{552, 337, 115, 505, 635, 880, 530, 202, 50, 460, 684, 905}, new int[]{555, 338, 116, 508, 635, 880, 520, 193, 46, 463, 685, 906}, new int[]{558, 338, 117, 511, 635, 880, 510, 192, 46, 467, 686, 907}, new int[]{561, 339, 118, 515, 635, 880, 500, 199, 48, 470, 686, 908}, new int[]{564, 340, 120, 518, 635, 880, 490, 214, 55, 473, 687, 910}, new int[]{568, 341, 121, 521, 635, 880, 480, 237, 65, 476, 688, 911}, new int[]{571, 342, 123, 525, 635, 879, 470, 266, 79, 480, 688, 911}, new int[]{574, 343, 124, 528, 635, 879, 461, 299, 97, 483, 689, 912}, new int[]{577, 344, KeyEvent.KEYCODE_MEDIA_PLAY, 531, 635, 879, 451, 333, 119, 486, 689, 913}};
    RobotCom robot;

    public emotion_bundle() {
    }

    public void initialise_dictionary() {
        this.myMap.put("WakeUp", 1);
        this.myMap.put("Angry", 2);
        this.myMap.put("Fear", 3);
        this.myMap.put("Shy", 4);
        this.myMap.put("Aww", 5);
        this.myMap.put("Sorry", 6);
        this.myMap.put("Loved", 7);
        this.myMap.put("Sleeping", 8);
        this.myMap.put("Sleepy", 9);
        this.myMap.put("Surprised", 10);
        this.myMap.put("Recognised", 11);
        this.myMap.put("Proud", 12);
        this.myMap.put("Neutral", 13);
        this.myMap.put("Bored", 14);
        this.myMap.put("Confused", 15);
        this.myMap.put("Called", 16);
        this.myMap.put("Excited", 17);
        this.robot = new RobotCom(this); // Pass 'this' as the ConnectionListener
        this.GA = new GridActivity();
        this.i = 0;
        while (this.i <= 53) {
            this.j = 0;
            while (this.j <= 11) {
                this.packet_front[this.i][this.j] = this.robot.map(this.frontx[this.i][this.j], 0, 1023, 0, 300);
                this.j++;
            }
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.i++;
        }
        try {
            Thread.sleep(1);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.i = 0;
        while (this.i <= 53) {
            this.j = 0;
            while (this.j <= 11) {
                this.packet_right[this.i][this.j] = this.robot.map(this.rightx[this.i][this.j], 0, 1023, 0, 300);
                this.j++;
            }
            try {
                Thread.sleep(1);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            this.i++;
        }
        try {
            Thread.sleep(1);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
    }

    @Override
    public void onConnectionSuccess() {
        Log.d("EmotionBundle", "Robot connected successfully. Moving to neutral position.");
        neutral();
    }

    @Override
    public void onConnectionFailure(String errorMessage) {
        Log.e("EmotionBundle", "Robot connection failed: " + errorMessage);
        // Optionally, you can add more sophisticated error handling here, like a Toast message via GridActivity
    }

    public void Connect_eb(String serverip) {
        // Use the TcpClient's isConnected() method directly for current status
        if (this.robot.mTcpClient == null || !this.robot.mTcpClient.isConnected()) {
            Log.d("EmotionBundle", "Attempting to connect to robot via openTcp.");
            this.robot.openTcp(serverip);
        } else {
            Log.d("EmotionBundle", "Robot is already connected. Disconnecting.");
            this.robot.mTcpClient.stopClient();
        }
    }

    public void Excited() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{(float) this.myMap.get("Excited").intValue(), (float) this.myMap.get("Excited").intValue()}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) this.neutralangles[6], (float) this.neutralangles[7], (float) this.neutralangles[8], (float) this.neutralangles[9], (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.neutralangles[0] + 30), (float) this.neutralangles[1], (float) this.neutralangles[2], (float) (this.neutralangles[3] + 30), (float) this.neutralangles[4], (float) this.neutralangles[5], (float) (this.neutralangles[6] + 30), (float) this.neutralangles[7], (float) this.neutralangles[8], (float) (this.neutralangles[9] + 30), (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.neutralangles[0] - 30), (float) this.neutralangles[1], (float) this.neutralangles[2], (float) (this.neutralangles[3] - 30), (float) this.neutralangles[4], (float) this.neutralangles[5], (float) (this.neutralangles[6] - 30), (float) this.neutralangles[7], (float) this.neutralangles[8], (float) (this.neutralangles[9] - 30), (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(200);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) this.neutralangles[6], (float) this.neutralangles[7], (float) this.neutralangles[8], (float) this.neutralangles[9], (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
    }

    public void neutral() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{2.0f, 2.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) this.neutralangles[6], (float) this.neutralangles[7], (float) this.neutralangles[8], (float) this.neutralangles[9], (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void Walking_Stance() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{2.0f, 2.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[53][0] + this.motor_offset[0]), (float) (this.packet_front[53][1] + this.motor_offset[1]), (float) (this.packet_front[53][2] + this.motor_offset[2]), (float) (this.packet_front[53][3] + this.motor_offset[3]), (float) (this.packet_front[53][4] + this.motor_offset[4]), (float) (this.packet_front[53][5] + this.motor_offset[5]), (float) (this.packet_front[53][6] + this.motor_offset[6]), (float) (this.packet_front[53][7] + this.motor_offset[7]), (float) (this.packet_front[53][8] + this.motor_offset[8]), (float) (this.packet_front[53][9] + this.motor_offset[9]), (float) (this.packet_front[53][10] + this.motor_offset[10]), (float) (this.packet_front[53][11] + this.motor_offset[11]), (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void Transition() {
        this.robot.writeDegreesSyncAxMx(new int[]{3, 6, 9, 12}, new int[]{1, 1, 1, 1}, new float[]{(float) (this.neutralangles[2] + 50), (float) (this.neutralangles[5] - 50), (float) (this.neutralangles[8] + 50), (float) (this.neutralangles[11] - 50)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 4, 7, 10}, new int[]{1, 1, 1, 1}, new float[]{(float) this.packet_front[this.i][0], (float) this.packet_front[this.i][3], (float) this.packet_front[this.i][6], (float) this.packet_front[this.i][9]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.i = 53;
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[this.i][0] + this.motor_offset[0]), (float) (this.packet_front[this.i][1] + this.motor_offset[1]), (float) (this.packet_front[this.i][2] + this.motor_offset[2]), (float) (this.packet_front[this.i][3] + this.motor_offset[3]), (float) (this.packet_front[this.i][4] + this.motor_offset[4]), (float) (this.packet_front[this.i][5] + this.motor_offset[5]), (float) (this.packet_front[this.i][6] + this.motor_offset[6]), (float) (this.packet_front[this.i][7] + this.motor_offset[7]), (float) (this.packet_front[this.i][8] + this.motor_offset[8]), (float) (this.packet_front[this.i][9] + this.motor_offset[9]), (float) (this.packet_front[this.i][10] + this.motor_offset[10]), (float) (this.packet_front[this.i][11] + this.motor_offset[11]), 150.0f, 150.0f}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
    }

    public void Transition_from_neutral_to_walking_stance() {
        neutral();
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) (this.neutralangles[1] - 50), (float) this.neutralangles[2], (float) this.neutralangles[3], (float) (this.neutralangles[4] + 50), (float) this.neutralangles[5], (float) this.neutralangles[6], (float) (this.neutralangles[7] - 50), (float) this.neutralangles[8], (float) this.neutralangles[9], (float) (this.neutralangles[10] + 50), (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Walking_Stance();
    }

    public void Transition_from_walking_stance_to_neutral() {
        Walking_Stance();
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) (this.neutralangles[1] - 50), (float) this.neutralangles[2], (float) this.neutralangles[3], (float) (this.neutralangles[4] + 50), (float) this.neutralangles[5], (float) this.neutralangles[6], (float) (this.neutralangles[7] - 50), (float) this.neutralangles[8], (float) this.neutralangles[9], (float) (this.neutralangles[10] + 50), (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void diagonal_front() {
        for (int j2 = 0; j2 < 4; j2++) {
            this.i = 0;
            while (this.i <= 53) {
                try {
                    Thread.sleep(30);
                    this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.packet_front[this.i][0], (float) (this.packet_front[this.i][1] + 10), (float) ((this.packet_front[this.i][2] - 10) + 20), (float) this.packet_front[this.i][3], (float) ((this.packet_front[this.i][4] + 9) - 10), (float) ((this.packet_front[this.i][5] + 10) - 20), (float) this.packet_front[this.i][6], (float) (this.packet_front[this.i][7] + 10), (float) ((this.packet_front[this.i][8] - 10) + 20), (float) this.packet_front[this.i][9], (float) (this.packet_front[this.i][10] - 10), (float) ((this.packet_front[this.i][11] - 20) + 10), 1.0f, 1.0f}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
                } catch (Exception e) {
                    Log.e("SOCKET", "exception", e);
                }
                this.i++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void front() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{2.0f, 2.0f}, new float[]{30.0f, 30.0f}, 222222);
        for (int j2 = 0; j2 < 2; j2++) {
            this.i = 0;
            while (this.i <= 53) {
                try {
                    Thread.sleep(30);
                    this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[this.i][0] + this.motor_offset[0]), (float) (this.packet_front[this.i][1] + this.motor_offset[1]), (float) (this.packet_front[this.i][2] + this.motor_offset[2]), (float) (this.packet_front[this.i][3] + this.motor_offset[3]), (float) (this.packet_front[this.i][4] + this.motor_offset[4]), (float) (this.packet_front[this.i][5] + this.motor_offset[5]), (float) (this.packet_front[this.i][6] + this.motor_offset[6]), (float) (this.packet_front[this.i][7] + this.motor_offset[7]), (float) (this.packet_front[this.i][8] + this.motor_offset[8]), (float) (this.packet_front[this.i][9] + this.motor_offset[9]), (float) (this.packet_front[this.i][10] + this.motor_offset[10]), (float) (this.packet_front[this.i][11] + this.motor_offset[11]), (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
                } catch (Exception e) {
                    Log.e("SOCKET", "exception", e);
                }
                this.i++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void back() {
        for (int r = 0; r < 2; r++) {
            int i2 = 53;
            while (true) {
                this.i = i2;
                if (this.i < 0) {
                    break;
                }
                try {
                    Thread.sleep(30);
                    this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.packet_front[this.i][0], (float) this.packet_front[this.i][1], (float) (this.packet_front[this.i][2] - 10), (float) this.packet_front[this.i][3], (float) (this.packet_front[this.i][4] + 9), (float) (this.packet_front[this.i][5] + 10), (float) this.packet_front[this.i][6], (float) this.packet_front[this.i][7], (float) (this.packet_front[this.i][8] - 10), (float) this.packet_front[this.i][9], (float) this.packet_front[this.i][10], (float) (this.packet_front[this.i][11] + 10)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
                } catch (Exception e) {
                    Log.e("SOCKET", "exception", e);
                }
                i2 = this.i - 1;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void left45() {
        TurnTo("left45");
        Walking_Stance();
    }

    /* access modifiers changed from: package-private */
    public void left135() {
        TurnTo("left45");
        TurnTo("left45");
        TurnTo("left45");
        Walking_Stance();
    }

    /* access modifiers changed from: package-private */
    public void left90() {
        TurnTo("left45");
        TurnTo("left45");
        Walking_Stance();
    }

    /* access modifiers changed from: package-private */
    public void right45() {
        TurnTo("right45");
        Walking_Stance();
    }

    /* access modifiers changed from: package-private */
    public void right135() {
        TurnTo("right45");
        TurnTo("right45");
        TurnTo("right45");
        Walking_Stance();
    }

    /* access modifiers changed from: package-private */
    public void right90() {
        TurnTo("right45");
        TurnTo("right45");
        Walking_Stance();
    }

    public void TurnTo(String turn) {
        String str = turn;
        if (str == "right45") {
            this.robot.writeDegreesSyncAxMx(new int[]{2, 3, 5, 6, 8, 9, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[53][1] - 30), (float) (this.packet_front[53][2] - 30), (float) (this.packet_front[53][4] + 30), (float) (this.packet_front[53][5] + 30), (float) (this.packet_front[53][7] - 30), (float) (this.packet_front[53][8] - 30), (float) (this.packet_front[53][10] + 30), (float) (this.packet_front[53][11] + 30)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.robot.writeDegreesSyncAxMx(new int[]{1, 4, 7, 10}, new int[]{1, 1, 1, 1}, new float[]{(float) (this.packet_front[53][1] - 75), (float) (this.packet_front[53][4] - 75), (float) (this.packet_front[53][7] - 75), (float) (this.packet_front[53][10] - 75)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.robot.writeDegreesSyncAxMx(new int[]{2, 5, 8, 11}, new int[]{1, 1, 1, 1}, new float[]{(float) this.packet_front[53][1], (float) this.packet_front[53][4], (float) this.packet_front[53][7], (float) this.packet_front[53][10]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            this.i = 53;
            this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[this.i][0] + this.motor_offset[0]), (float) (this.packet_front[this.i][1] + this.motor_offset[1]), (float) (this.packet_front[this.i][2] + this.motor_offset[2]), (float) (this.packet_front[this.i][3] + this.motor_offset[3]), (float) (this.packet_front[this.i][4] + this.motor_offset[4]), (float) (this.packet_front[this.i][5] + this.motor_offset[5]), (float) (this.packet_front[this.i][6] + this.motor_offset[6]), (float) (this.packet_front[this.i][7] + this.motor_offset[7]), (float) (this.packet_front[this.i][8] + this.motor_offset[8]), (float) (this.packet_front[this.i][9] + this.motor_offset[9]), (float) (this.packet_front[this.i][10] + this.motor_offset[10]), (float) (this.packet_front[this.i][11] + this.motor_offset[11]), (float) (this.neutralangles[12] + 0), (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e4) {
                e4.printStackTrace();
            }
        }
        if (str == "left45") {
            this.robot.writeDegreesSyncAxMx(new int[]{2, 3, 5, 6, 8, 9, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[53][1] - 30), (float) (this.packet_front[53][2] - 30), (float) (this.packet_front[53][4] + 30), (float) (this.packet_front[53][5] + 30), (float) (this.packet_front[53][7] - 30), (float) (this.packet_front[53][8] - 30), (float) (this.packet_front[53][10] + 30), (float) (this.packet_front[53][11] + 30)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e5) {
                e5.printStackTrace();
            }
            this.robot.writeDegreesSyncAxMx(new int[]{1, 4, 7, 10}, new int[]{1, 1, 1, 1}, new float[]{(float) (this.packet_front[53][1] + 75), (float) (this.packet_front[53][4] + 75), (float) (this.packet_front[53][7] + 75), (float) (this.packet_front[53][10] + 75)}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e6) {
                e6.printStackTrace();
            }
            this.robot.writeDegreesSyncAxMx(new int[]{2, 5, 8, 11}, new int[]{1, 1, 1, 1}, new float[]{(float) this.packet_front[53][1], (float) this.packet_front[53][4], (float) this.packet_front[53][7], (float) this.packet_front[53][10]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            this.i = 53;
            this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.packet_front[this.i][0] + this.motor_offset[0]), (float) (this.packet_front[this.i][1] + this.motor_offset[1]), (float) (this.packet_front[this.i][2] + this.motor_offset[2]), (float) (this.packet_front[this.i][3] + this.motor_offset[3]), (float) (this.packet_front[this.i][4] + this.motor_offset[4]), (float) (this.packet_front[this.i][5] + this.motor_offset[5]), (float) (this.packet_front[this.i][6] + this.motor_offset[6]), (float) (this.packet_front[this.i][7] + this.motor_offset[7]), (float) (this.packet_front[this.i][8] + this.motor_offset[8]), (float) (this.packet_front[this.i][9] + this.motor_offset[9]), (float) (this.packet_front[this.i][10] + this.motor_offset[10]), (float) (this.packet_front[this.i][11] + this.motor_offset[11]), (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
        }
        try {
            Thread.sleep(500);
        } catch (InterruptedException e9) {
            e9.printStackTrace();
        }
    }

    public void move() {
        do {
        } while (!this.GRID.status);
        String[] directions = new String[this.GRID.Direction_angles.length];
        this.j = 1;
        while (this.j < this.GRID.Direction_angles.length) {
            if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 90) {
                directions[this.j - 1] = "left90";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 45) {
                directions[this.j - 1] = "left45";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 0) {
                directions[this.j - 1] = "front";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == -45) {
                directions[this.j - 1] = "right45";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == -90) {
                directions[this.j - 1] = "right90";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 135) {
                directions[this.j - 1] = "left135";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 225) {
                directions[this.j - 1] = "right135";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 180) {
                directions[this.j - 1] = "back";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == -315) {
                directions[this.j - 1] = "left45";
            } else if (this.GRID.Direction_angles[this.j] - this.GRID.Direction_angles[this.j - 1] == 315) {
                directions[this.j - 1] = "right45";
            } else {
                this.GRID.Direction_angles[this.j] = this.GRID.Direction_angles[this.j];
                this.GRID.Direction_angles[this.j - 1] = this.GRID.Direction_angles[this.j - 1];
                directions[this.j - 1] = "Don't Know";
            }
            this.j++;
        }
        Transition_from_neutral_to_walking_stance();
        for (int r = 0; r < directions.length; r++) {
            imuupdate();
            if (directions[r] == "right90") {
                TurnTo("right45");
                TurnTo("right45");
                front();
            }
            if (directions[r] == "right45") {
                TurnTo("right45");
                diagonal_front();
            }
            if (directions[r] == "front") {
                front();
            }
            if (directions[r] == "left45") {
                TurnTo("left45");
                diagonal_front();
            }
            if (directions[r] == "left90") {
                TurnTo("left45");
                TurnTo("left45");
                front();
            }
            if (directions[r] == "left135") {
                TurnTo("left45");
                TurnTo("left45");
                TurnTo("left45");
                diagonal_front();
            }
            if (directions[r] == "right135") {
                TurnTo("right45");
                TurnTo("right45");
                TurnTo("right45");
                diagonal_front();
            }
            if (directions[r] == "back") {
                TurnTo("left45");
                TurnTo("left45");
                TurnTo("left45");
                TurnTo("left45");
                front();
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Transition_from_walking_stance_to_neutral();
    }

    public void imuupdate() {
        this.Angle = imu();
        String valueOf = String.valueOf(this.Angle[1]);
    }

    /* access modifiers changed from: package-private */
    public float[] imu() {
        return this.robot.LUCI_createBarePacket(270, "IMU".getBytes());
    }

    /* access modifiers changed from: package-private */
    public void wake_up() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{0.0f, 0.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.direct_play("TwistMeTWist.mp3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void angry() {
        this.robot.direct_play("TwistAgree.mp3");
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{1.0f, 1.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{140.0f, 120.0f, 30.0f, 140.0f, 180.0f, 270.0f, 140.0f, 120.0f, 30.0f, 140.0f, 180.0f, 270.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int h = 0;
        while (true) {
            int h2 = h;
            if (h2 <= 10) {
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{135.0f, 120.0f, 30.0f, 145.0f, 180.0f, 270.0f, 145.0f, 120.0f, 30.0f, 145.0f, 180.0f, 270.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{165.0f, 120.0f, 30.0f, 155.0f, 180.0f, 270.0f, 155.0f, 120.0f, 30.0f, 155.0f, 180.0f, 270.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                h = h2 + 1;
            } else {
                neutral();
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void jump() {
        int jj = 0;
        while (true) {
            int jj2 = jj;
            if (jj2 < 4) {
                this.robot.direct_play("TwistHappy.mp3");
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) (this.neutralangles[6] - 45), (float) this.neutralangles[7], (float) this.neutralangles[8], (float) (this.neutralangles[9] + 45), (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f}, 222222);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) (this.neutralangles[0] - 40), (float) (this.neutralangles[1] + 150), (float) (this.neutralangles[2] + 150), (float) (this.neutralangles[3] + 40), (float) (this.neutralangles[4] - 150), (float) (this.neutralangles[5] - 150), (float) (this.neutralangles[6] + 40), (float) (this.neutralangles[7] + 150), (float) (this.neutralangles[8] + 150), (float) (this.neutralangles[9] - 40), (float) (this.neutralangles[10] - 150), (float) (this.neutralangles[11] - 150), (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f, 90.0f}, 222222);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) this.neutralangles[6], (float) this.neutralangles[7], (float) this.neutralangles[8], (float) this.neutralangles[9], (float) this.neutralangles[10], (float) this.neutralangles[11], (float) this.neutralangles[12], (float) this.neutralangles[13]}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                jj = jj2 + 1;
            } else {
                neutral();
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void fear() {
        this.robot.direct_play("TwistSad.mp3");
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{2.0f, 2.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{140.0f, 100.0f, 30.0f, 140.0f, 200.0f, 270.0f, 140.0f, 100.0f, 30.0f, 140.0f, 200.0f, 270.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int h = 0;
        while (true) {
            int h2 = h;
            if (h2 <= 10) {
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{135.0f, 100.0f, 30.0f, 145.0f, 200.0f, 270.0f, 145.0f, 100.0f, 30.0f, 145.0f, 200.0f, 270.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{165.0f, 100.0f, 30.0f, 155.0f, 200.0f, 270.0f, 155.0f, 100.0f, 30.0f, 155.0f, 200.0f, 270.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                h = h2 + 1;
            } else {
                neutral();
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void shy() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{3.0f, 3.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{13, 14}, new int[]{1, 1}, new float[]{150.0f, 170.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{(float) this.neutralangles[0], (float) this.neutralangles[1], (float) this.neutralangles[2], (float) this.neutralangles[3], (float) this.neutralangles[4], (float) this.neutralangles[5], (float) this.neutralangles[6], (float) this.neutralangles[7], (float) this.neutralangles[8], (float) this.neutralangles[9], (float) this.neutralangles[10], (float) this.neutralangles[11]}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void aww() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{4.0f, 4.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void sorry() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{5.0f, 5.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void loved() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{6.0f, 6.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void sleeping() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{7.0f, 7.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void sleepy() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{8.0f, 8.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void surprised() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{9.0f, 9.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void recognise() {
        this.robot.direct_play("TwistHappy.mp3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{10.0f, 10.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f, 120.0f, 150.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{180.0f, 90.0f, 0.0f, 180.0f, 210.0f, 300.0f, 180.0f, 90.0f, 0.0f, 180.0f, 210.0f, 300.0f, 120.0f, 180.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{120.0f, 90.0f, 0.0f, 120.0f, 210.0f, 300.0f, 120.0f, 90.0f, 0.0f, 120.0f, 210.0f, 300.0f, 120.0f, 120.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(200);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f, 120.0f, 150.0f}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 90.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e5) {
            e5.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void proud() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{11.0f, 11.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void neutral1() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{12.0f, 12.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void bored() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{13.0f, 13.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void confused() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{14.0f, 14.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void called() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{15.0f, 15.0f}, new float[]{30.0f, 30.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void excited() {
        this.robot.direct_play("TwistFunny.mp3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{16.0f, 16.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{180.0f, 150.0f, 150.0f, 120.0f, 150.0f, 150.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        int h = 0;
        while (true) {
            int h2 = h;
            if (h2 <= 5) {
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{180.0f, 150.0f, 140.0f, 120.0f, 150.0f, 140.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{180.0f, 150.0f, 160.0f, 120.0f, 150.0f, 160.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f}, 222222);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e4) {
                    e4.printStackTrace();
                }
                h = h2 + 1;
            } else {
                neutral();
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void greet() {
        this.robot.direct_play("TwistHappy.mp3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{17.0f, 17.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{200.0f, 90.0f, 0.0f, 100.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{200.0f, 80.0f, 100.0f, 100.0f, 130.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f}, 222222);
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void happy() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{18.0f, 18.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 50.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 300.0f}, new float[]{100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 250.0f, 150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 300.0f}, new float[]{100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 50.0f, 150.0f, 210.0f, 300.0f}, new float[]{100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 15.0f, 150.0f, 210.0f, 250.0f}, new float[]{100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f, 100.0f}, 222222);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void stand() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{19.0f, 19.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.LUCI_WriteUARTPacket(222222, "StandF".getBytes());
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 150.0f, 50.0f, 150.0f, 150.0f, 250.0f, 150.0f, 150.0f, 50.0f, 150.0f, 150.0f, 250.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
    }

    /* access modifiers changed from: package-private */
    public void yoga() {
        neutral();
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 90.0f, 0.0f, 200.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 150.0f, 150.0f, 200.0f, 150.0f, 150.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 150.0f, 150.0f, 200.0f, 150.0f, 150.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{50.0f, 120.0f, 150.0f, 220.0f, 150.0f, 150.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{50.0f, 170.0f, 50.0f, 220.0f, 150.0f, 250.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e5) {
            e5.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{50.0f, 170.0f, 50.0f, 220.0f, 150.0f, 250.0f, 200.0f, 150.0f, 150.0f, 100.0f, 150.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e6) {
            e6.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{50.0f, 170.0f, 50.0f, 220.0f, 150.0f, 250.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e7) {
            e7.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{50.0f, 120.0f, 150.0f, 220.0f, 150.0f, 150.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 150.0f, 150.0f, 200.0f, 150.0f, 150.0f, 200.0f, 260.0f, 150.0f, 100.0f, 40.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e9) {
            e9.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 150.0f, 150.0f, 200.0f, 150.0f, 150.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{100.0f, 90.0f, 0.0f, 200.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f, 150.0f, 90.0f, 0.0f, 150.0f, 210.0f, 300.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e12) {
            e12.printStackTrace();
        }
        neutral();
    }

    /* access modifiers changed from: package-private */
    public void hibernate() {
        this.robot.direct_play("TwistSad1.mp3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{20.0f, 20.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.robot.writeDegreesSyncAxMx(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new float[]{150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f, 150.0f}, new float[]{15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f, 15.0f}, 222222);
        try {
            Thread.sleep(5);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void bendleft() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{21.0f, 21.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.luciuartpacket = this.robot.LUCI_WriteUARTPacket(222222, this.lbend);
        this.lucipacket = this.robot.LUCI_createPacket(254, 0, this.luciuartpacket, (byte[]) null);
        this.robot.sendTCP(this.lucipacket);
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void bendright() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{22.0f, 22.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.luciuartpacket = this.robot.LUCI_WriteUARTPacket(222222, this.rbend);
        this.lucipacket = this.robot.LUCI_createPacket(254, 0, this.luciuartpacket, (byte[]) null);
        this.robot.sendTCP(this.lucipacket);
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void bendfront() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{23.0f, 23.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.luciuartpacket = this.robot.LUCI_WriteUARTPacket(222222, this.fbend);
        this.lucipacket = this.robot.LUCI_createPacket(254, 0, this.luciuartpacket, (byte[]) null);
        this.robot.sendTCP(this.lucipacket);
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: package-private */
    public void showoff() {
        for (int jj = 0; jj <= 2; jj++) {
            this.robot.direct_play("TwistAgree.mp3");
            bendfront();
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            bendleft();
            try {
                Thread.sleep(250);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            bendback();
            try {
                Thread.sleep(250);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            bendright();
            try {
                Thread.sleep(250);
            } catch (InterruptedException e4) {
                e4.printStackTrace();
            }
            neutral();
        }
    }

    /* access modifiers changed from: package-private */
    public void bendback() {
        this.robot.writeDegreesSyncAxMx(new int[]{15, 16}, new int[]{1, 1}, new float[]{24.0f, 24.0f}, new float[]{30.0f, 30.0f}, 222222);
        this.luciuartpacket = this.robot.LUCI_WriteUARTPacket(222222, this.bbend);
        this.lucipacket = this.robot.LUCI_createPacket(254, 0, this.luciuartpacket, (byte[]) null);
        this.robot.sendTCP(this.lucipacket);
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Special action: Hold object with front six legs (motors 1,2,3,4,5,6) in true opposing directions for gripping
    public void holdObject() {
        // Motors 1,2,3 move to 60, 4,5,6 move to -60 (opposing grip)
        this.robot.writeDegreesSyncAxMx(
            new int[]{1, 2, 3, 4, 5, 6},
            new int[]{1, 1, 1, 1, 1, 1},
            new float[]{60, 60, 60, -60, -60, -60}, // Opposing grip angles
            new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f},
            222222L
        );
    }

    // New action: Dance1 - move motors 1, 4, 7, 11 in a pattern
    public void dance1() {
        int[] ids = new int[]{1, 4, 7, 11};
        int[] types = new int[]{1, 1, 1, 1};
        float[] rpms = new float[]{20.0f, 20.0f, 20.0f, 20.0f};
        // Step 1: Move all selected motors forward
        float[] step1 = new float[]{180, 180, 180, 180};
        // Step 2: Move all selected motors backward
        float[] step2 = new float[]{120, 120, 120, 120};
        // Step 3: Return to neutral
        float[] neutral = new float[]{150, 150, 150, 150};
        for (int i = 0; i < 2; i++) {
            this.robot.writeDegreesSyncAxMx(ids, types, step1, rpms, 222222L);
            try { Thread.sleep(400); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, step2, rpms, 222222L);
            try { Thread.sleep(400); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        this.robot.writeDegreesSyncAxMx(ids, types, neutral, rpms, 222222L);
    }

    // New action: Dance - multi-step dance routine
    public void Dance() {
        int[] ids = new int[]{1,2,3,4,5,6,7,8,9,10,11,12};
        int[] types = new int[12];
        java.util.Arrays.fill(types, 1);
        float[] rpms = new float[12];
        java.util.Arrays.fill(rpms, 14.0f); // Smooth but a bit faster
        // Neutral pose
        float[] neutral = new float[]{150, 90, 0, 150, 210, 300, 150, 90, 0, 150, 210, 300};
        // Step 1: Zig-zag (alternate legs forward/back)
        float[] step1 = new float[]{170, 70, 20, 130, 230, 320, 130, 110, -20, 170, 190, 280};
        // Step 2: All legs forward
        float[] step2 = new float[]{180, 120, 60, 180, 240, 360, 180, 120, 60, 180, 240, 360};
        // Step 3: All legs back
        float[] step3 = new float[]{120, 60, -60, 120, 180, 240, 120, 60, -60, 120, 180, 240};
        // Step 4: Cross pattern (legs 1,3,5,7,9,11 forward, others back)
        float[] step4 = new float[]{170, 60, 20, 130, 240, 280, 170, 60, 20, 130, 240, 280};
        // Step 5: Sway (legs 1-6 left, 7-12 right)
        float[] step5 = new float[]{160, 80, 10, 140, 220, 310, 140, 100, 0, 160, 200, 300};
        for (int i = 0; i < 2; i++) {
            this.robot.writeDegreesSyncAxMx(ids, types, step1, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, step2, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, step3, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, step4, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, step5, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
            this.robot.writeDegreesSyncAxMx(ids, types, neutral, rpms, 222222L);
            try { Thread.sleep(350); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }
}
