package com.example.pathfindingsimulator.Graph;

import java.util.LinkedList;

public class Vertex implements Comparable<Vertex> {
    public double d_value = Double.POSITIVE_INFINITY;
    public boolean discovered = false;
    public LinkedList<Edge> edges = new LinkedList<>();
    public double f_value = Double.POSITIVE_INFINITY;
    public double h_value = 0.0d;
    public int id;
    public Vertex parent = null;
    public double x;
    public double y;

    public Vertex(int id2) {
        this.id = id2;
    }

    public Vertex(int id2, double x2, double y2) {
        this.id = id2;
        this.x = x2;
        this.y = y2;
    }

    public int compareTo(Vertex o) {
        return Double.compare(this.d_value, o.d_value);
    }
}
