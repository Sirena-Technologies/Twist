package com.example.pathfindingsimulator.Graph;

import java.util.Comparator;

public class astarcomparator implements Comparator<Vertex> {
    public int compare(Vertex arg0, Vertex arg1) {
        return Double.compare(arg0.f_value, arg1.f_value);
    }
}
