/*
 * VertexLabelledGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;
import lombok.extern.java.Log;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


@Log
public class VertexLabelledGameGraph<VER, VLABEL extends Comparable<VLABEL>> extends GameGraph<VER, VLABEL, Void> {


    public VertexLabelledGameGraph() {
        super();
    }

    public VertexLabelledGameGraph(VertexLabelledGameGraph<VER, VLABEL> graph) {
        super(graph);
    }

    public VertexLabelledGameGraph(HashSet<VER> vertices,
                                   HashMap<VER, VLABEL> vertexLabels,
                                   HashMap<VER, Player> ownership) {
        super(vertices, vertexLabels, ownership);
    }

    public VertexLabelledGameGraph(HashSet<VER> vertices,
                                   HashMap<VER, VLABEL> vertexLabels,
                                   ArrayList<Pair<VER, VER>> edges,
                                   HashMap<VER, Player> ownership) {
        super(vertices, vertexLabels, ownership);
        for (Pair<VER, VER> edge : edges) {
            addEdge(edge.getValue0(), edge.getValue1());
        }
    }

    public VertexLabelledGameGraph(HashSet<VER> vertices,
                                   HashMap<VER, VLABEL> vertexLabels,
                                   HashMap<VER, HashSet<VER>> outgoingEdges,
                                   HashMap<VER, HashSet<VER>> incomingEdges,
                                   HashMap<VER, Player> ownership) {
        super(vertices, vertexLabels, getEdgesMaps(outgoingEdges), getEdgesMaps(incomingEdges), ownership);
    }

    private static <VER> HashMap<VER, HashMap<VER, Void>> getEdgesMaps(HashMap<VER, HashSet<VER>> map) {
        HashMap<VER, HashMap<VER, Void>> edges = new HashMap<>();
        for (Map.Entry<VER, HashSet<VER>> entry : map.entrySet()) {
            for (VER target : entry.getValue()) {
                edges.putIfAbsent(entry.getKey(), new HashMap<>());
                edges.get(entry.getKey()).put(target, null);
            }
        }
        return edges;
    }

    public void addEdge(VER source, VER target) {
        addEdge(source, target, null);
    }

    public Void getEdgeLabel(VER source, VER target) {
        log.warning("Edge labels are not supported in this graph");
        return null;
    }

    public VLABEL getVertexLabel(VER vertex) {
        return vertexLabels.get(vertex);
    }

    public void setVertexLabel(VER vertex, VLABEL label) {
        vertexLabels.put(vertex, label);
    }

    public void setEdgeLabel(VER source, VER target, Void label) {
        log.warning("Edge labels are not supported in this graph");
    }


    public HashSet<VER> getOutgoingEdgesNoLabels(VER source) {
        return new HashSet<>(super.getOutNeighbors(source).keySet());
    }

    public HashSet<VER> getIncomingEdgesNoLabels(VER target) {
        return new HashSet<>(super.getInNeighbors(target).keySet());
    }

    public VLABEL getMaximumVertexLabel() {
        VLABEL max = null;
        for (VER vertex : vertices) {
            VLABEL label = getVertexLabel(vertex);
            if (max == null || label.compareTo(max) > 0) {
                max = label;
            }
        }
        return max;
    }
}
