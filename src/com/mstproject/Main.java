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

        System.out.println("--- 1. Initial MST Construction ---");
        List<Edge> initialMST = buildMST(graph);
        printMST("Initial MST", initialMST);

        System.out.println("\n--- 2. Removing an Edge ---");
        Edge edgeToRemove = null;

        for (Edge e : initialMST) {
            if ((e.u == 1 && e.v == 4) || (e.u == 4 && e.v == 1)) {
                edgeToRemove = e;
                break;
            }
        }

        if (edgeToRemove == null && !initialMST.isEmpty()) {
            edgeToRemove = initialMST.get(0);
        }

        if (edgeToRemove == null) {
            System.out.println("Error: MST is empty.");
            return;
        }

        System.out.println("Removing edge: " + edgeToRemove);

        System.out.println("\n--- 3. Reconnecting Components ---");
        List<Edge> newMST = findAndReconnect(graph, initialMST, edgeToRemove);

        System.out.println("\n--- 4. Final Result ---");
        printMST("Recovered MST", newMST);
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

    public static List<Edge> findAndReconnect(Graph graph, List<Edge> initialMST, Edge edgeToRemove) {
        List<Edge> brokenMST = new ArrayList<>(initialMST);
        brokenMST.remove(edgeToRemove);

        Set<Integer> component1 = findComponent(edgeToRemove.u, brokenMST, graph.V);
        Set<Integer> component2 = new HashSet<>();
        for (int i = 0; i < graph.V; i++) {
            if (!component1.contains(i)) {
                component2.add(i);
            }
        }

        System.out.println("Component 1: " + component1);
        System.out.println("Component 2: " + component2);

        Edge replacementEdge = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge candidateEdge : graph.allEdges) {
            boolean isCrossEdge = (component1.contains(candidateEdge.u) && component2.contains(candidateEdge.v)) ||
                    (component1.contains(candidateEdge.v) && component2.contains(candidateEdge.u));

            if (isCrossEdge && candidateEdge.weight < minWeight) {
                if (!candidateEdge.equals(edgeToRemove)) {
                    minWeight = candidateEdge.weight;
                    replacementEdge = candidateEdge;
                }
            }
        }

        if (replacementEdge != null) {
            System.out.println("Replacement edge found: " + replacementEdge);
            brokenMST.add(replacementEdge);
            Collections.sort(brokenMST);
            return brokenMST;
        } else {
            System.out.println("Error: Could not find replacement edge.");
            return initialMST;
        }
    }

    public static Set<Integer> findComponent(int startNode, List<Edge> mstEdges, int numVertices) {
        Set<Integer> component = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numVertices; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (Edge e : mstEdges) {
            adj.get(e.u).add(e.v);
            adj.get(e.v).add(e.u);
        }

        queue.add(startNode);
        component.add(startNode);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : adj.get(u)) {
                if (!component.contains(v)) {
                    component.add(v);
                    queue.add(v);
                }
            }
        }
        return component;
    }

    public static void printMST(String title, List<Edge> mst) {
        System.out.println(title + ":");
        int totalCost = 0;
        for (Edge e : mst) {
            System.out.println("  " + e);
            totalCost += e.weight;
        }
        System.out.println("Total Cost: " + totalCost);
    }
}