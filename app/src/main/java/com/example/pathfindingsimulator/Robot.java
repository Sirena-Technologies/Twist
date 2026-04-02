package com.example.pathfindingsimulator;

/**
 * Robot configuration for a robot with 12 AX-12A motors.
 */
class Robot {

    // Motor type codes
    public final byte AX12 = 0;

    // Number of motors in this robot
    public final int NumberOfMotors = 12;

    // Communication Baudrate
    public int Baudrate = 222222;

    // Motor IDs: 1 through 12
    public byte[] IDs = new byte[NumberOfMotors];

    // Motor types: all AX12A
    public byte[] MotorTypes = new byte[NumberOfMotors];

    // Neutral (default) positions in degrees (all 180°)
    public double[] Neutral_Positions = new double[NumberOfMotors];

    // Neutral RPMs (all set to 10.0 for safe default)
    public double[] Neutral_RPMs = new double[NumberOfMotors];

    // Enable/disable arrays
    public byte[] AllEnabled = new byte[NumberOfMotors];
    public byte[] AllDisabled = new byte[NumberOfMotors];

    Robot() {
        // Provided neutral angles (first 12 used)
        double[] neutralAngles = new double[]{150, 90, 0, 150, 210, 300, 150, 90, 0, 150, 210, 300, 150, 150};

        for (int i = 0; i < NumberOfMotors; i++) {
            IDs[i] = (byte) (i + 1);           // Motor IDs 1–12
            MotorTypes[i] = 1;                 // All motors are type 1 (like emotion_bundle)
            Neutral_Positions[i] = neutralAngles[i];
            Neutral_RPMs[i] = 10.0d;           // Default RPM
            AllEnabled[i] = 1;                 // Enabled
            AllDisabled[i] = 0;                // Disabled
        }
    }
}


