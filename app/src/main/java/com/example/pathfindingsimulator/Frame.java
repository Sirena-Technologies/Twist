package com.example.pathfindingsimulator;

import java.util.Arrays;

class Frame {
    public double duration;
    public double pause;
    public double[] positions;

    // Create a frame with fixed motor count, initialised to 180 degrees
    Frame(int numMotors) {
        this.positions = new double[numMotors];
        Arrays.fill(this.positions, 180.0d);
        this.duration = 1.0d;
        this.pause = 0.0d;
    }

    // Create a frame from an existing set of positions (defensive copy)
    Frame(double[] positionsInput) {
        this.positions = Arrays.copyOf(positionsInput, positionsInput.length);
        this.duration = 1.0d;
        this.pause = 0.0d;
    }

    // Deep copy constructor
    Frame(Frame other) {
        this.positions = Arrays.copyOf(other.positions, other.positions.length);
        this.duration = other.duration;
        this.pause = other.pause;
    }

    @Override
    public String toString() {
        return "Frame{" +
                "duration=" + duration +
                ", pause=" + pause +
                ", positions=" + Arrays.toString(positions) +
                '}';
    }
}


