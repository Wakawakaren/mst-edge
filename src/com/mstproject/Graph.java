package com.mstproject;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    int V;
    List<Edge> allEdges;

    public Graph(int v) {
        V = v;
        allEdges = new ArrayList<>();
    }

    public void addEdge(int u, int v, int weight) {
        allEdges.add(new Edge(u, v, weight));
    }
}