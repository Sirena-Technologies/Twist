package com.example.pathfindingsimulator.Graph;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;

public class Graph {
    public ArrayList<Vertex> vertex = new ArrayList<>();

    public void addVertex(int id) {
        this.vertex.add(new Vertex(id));
    }

    public void addVertex(int id, double x, double y) {
        this.vertex.add(new Vertex(id, x, y));
    }

    public void addEdge(Vertex source, Vertex destination, double weight) {
        source.edges.add(new Edge(source, destination, weight));
        destination.edges.add(new Edge(destination, source, weight));
    }

    public void addEdgeGrid(Vertex source, Vertex destination, double weight) {
        source.edges.add(new Edge(source, destination, weight));
    }

    public Vertex getV(double x, double y) {
        for (int i = 0; i < this.vertex.size(); i++) {
            if (this.vertex.get(i).x == x && this.vertex.get(i).y == y) {
                return this.vertex.get(i);
            }
        }
        return null;
    }

    public void linkedlist() {
        for (int i = 0; i < this.vertex.size(); i++) {
            PrintStream printStream = System.out;
            printStream.print(this.vertex.get(i).id + ": ");
            for (int j = 0; j < this.vertex.get(i).edges.size(); j++) {
                PrintStream printStream2 = System.out;
                printStream2.print("=>" + this.vertex.get(i).edges.get(j).destination.id);
            }
            System.out.println();
        }
    }

    public String Dijkstra(Vertex start, Vertex destination) {
        long startTime;
        long startTime2;
        Vertex vertex2 = start;
        Vertex vertex3 = destination;
        long startTime3 = System.nanoTime();
        LinkedList<Vertex> set = new LinkedList<>();
        PriorityQueue<Vertex> queue = new PriorityQueue<>();
        queue.add(vertex2);
        vertex2.d_value = 0.0d;
        while (true) {
            int i = 0;
            if (queue.isEmpty()) {
                startTime = startTime3;
                break;
            }
            Vertex extracted = queue.poll();
            extracted.discovered = true;
            set.add(extracted);
            if (extracted == vertex3) {
                startTime = startTime3;
                break;
            }
            while (i < extracted.edges.size()) {
                Edge edge = extracted.edges.get(i);
                Vertex neighbor = edge.destination;
                if (!neighbor.discovered) {
                    startTime2 = startTime3;
                    if (neighbor.d_value > extracted.d_value + edge.weight) {
                        neighbor.d_value = extracted.d_value + edge.weight;
                        neighbor.parent = extracted;
                        queue.remove(neighbor);
                        queue.add(neighbor);
                    }
                } else {
                    startTime2 = startTime3;
                }
                i++;
                startTime3 = startTime2;
            }
        }
        long stopTime = System.nanoTime();
        if (vertex3.parent == null) {
            return "This path does not exist";
        }
        String text = "Alg: Dijkstra " + " Vertex ne set: " + set.size();
        Stack<Vertex> stack = new Stack<>();
        for (Vertex current = vertex3; current != null; current = current.parent) {
            stack.push(current);
        }
        double path_length = vertex3.d_value;
        return text + " Nr.Hops:" + (stack.size() - 1) + " Path length: " + String.format("%.2f", new Object[]{Double.valueOf(path_length)}) + " Time: " + (stopTime - startTime) + " ns";
    }

    public String Astar(Vertex start, Vertex destination) {
        long startTime;
        long startTime2;
        Vertex extracted;
        Vertex vertex2 = start;
        Vertex vertex3 = destination;
        long startTime3 = System.nanoTime();
        LinkedList<Vertex> CLOSED = new LinkedList<>();
        boolean z = true;
        PriorityQueue<Vertex> OPEN = new PriorityQueue<>(1, new astarcomparator());
        vertex2.d_value = 0.0d;
        vertex2.f_value = 0.0d;
        OPEN.add(vertex2);
        while (true) {
            if (OPEN.isEmpty()) {
                startTime = startTime3;
                break;
            }
            Vertex extracted2 = OPEN.poll();
            extracted2.discovered = z;
            CLOSED.add(extracted2);
            if (extracted2 == vertex3) {
                startTime = startTime3;
                break;
            }
            int i = 0;
            while (i < extracted2.edges.size()) {
                Edge edge = extracted2.edges.get(i);
                Vertex neighbor = edge.destination;
                if (!neighbor.discovered) {
                    heuristic(neighbor, vertex3);
                    startTime2 = startTime3;
                    Vertex extracted3 = extracted2;
                    if (neighbor.f_value > extracted2.f_value + edge.weight) {
                        extracted = extracted3;
                        neighbor.d_value = extracted.d_value + edge.weight;
                        heuristic(neighbor, vertex3);
                        neighbor.f_value = neighbor.d_value + neighbor.h_value;
                        neighbor.parent = extracted;
                        OPEN.remove(neighbor);
                        OPEN.add(neighbor);
                    } else {
                        extracted = extracted3;
                    }
                } else {
                    startTime2 = startTime3;
                    extracted = extracted2;
                }
                i++;
                extracted2 = extracted;
                startTime3 = startTime2;
            }
            z = true;
        }
        long stopTime = System.nanoTime();
        if (vertex3.parent == null) {
            return "This path does not exist";
        }
        String text = "Alg: A*(A star) " + " Vertex ne CLOSED: " + CLOSED.size();
        System.out.println();
        Stack<Vertex> stack = new Stack<>();
        for (Vertex current = vertex3; current != null; current = current.parent) {
            stack.push(current);
        }
        double path_length = vertex3.d_value;
        return text + " Nr.Hops:" + (stack.size() - 1) + " Path length: " + String.format("%.2f", new Object[]{Double.valueOf(path_length)}) + " Time: " + (stopTime - startTime) + " ns";
    }

    public void heuristic(Vertex v, Vertex destination) {
        v.h_value = Math.sqrt(((v.x - destination.x) * (v.x - destination.x)) + ((v.y - destination.y) * (v.y - destination.y)));
    }
}
