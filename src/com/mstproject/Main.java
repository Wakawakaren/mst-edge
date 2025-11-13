package com.mstproject;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        int numVertices = 6;
        Graph graph = new Graph(numVertices);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 2);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 7);
        graph.addEdge(2, 4, 6);
        graph.addEdge(3, 4, 1);
        graph.addEdge(3, 5, 8);
        graph.addEdge(4, 5, 9);
        graph.addEdge(0, 5, 15);
        graph.addEdge(1, 4, 4);

        System.out.println("--- 1. Построение начального MST (Алгоритм Крускала) ---");
        List<Edge> initialMST = buildMST(graph);
        printMST("Начальное MST", initialMST);
    }

    public static List<Edge> buildMST(Graph graph) {
        List<Edge> mstEdges = new ArrayList<>();
        List<Edge> sortedEdges = new ArrayList<>(graph.allEdges);
        Collections.sort(sortedEdges);

        DSU dsu = new DSU(graph.V);
        int edgesCount = 0;
        int i = 0;

        while (edgesCount < graph.V - 1 && i < sortedEdges.size()) {
            Edge currentEdge = sortedEdges.get(i++);
            if (dsu.union(currentEdge.u, currentEdge.v)) {
                mstEdges.add(currentEdge);
                edgesCount++;
            }
        }
        return mstEdges;
    }

    public static void printMST(String title, List<Edge> mst) {
        System.out.println(title + ":");
        int totalCost = 0;
        for (Edge e : mst) {
            System.out.println("  " + e);
            totalCost += e.weight;
        }
        System.out.println("Общая стоимость: " + totalCost);
    }
}