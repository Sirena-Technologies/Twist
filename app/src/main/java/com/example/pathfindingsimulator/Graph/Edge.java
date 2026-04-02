package com.example.pathfindingsimulator.Graph;

public class Edge {
    public Vertex destination;
    public int isPath = 0;
    public Vertex source;
    public double weight;

    public Edge(Vertex source2, Vertex destination2, double weight2) {
        this.source = source2;
        this.destination = destination2;
        this.weight = weight2;
    }
}
