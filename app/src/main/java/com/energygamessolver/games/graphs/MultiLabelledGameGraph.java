/*
 * MultiLabelledGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/18/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class MultiLabelledGameGraph<VER, T extends Comparable<T>> extends GameGraph<VER, MultiLabel<T>, MultiLabel<T>> {

    public MultiLabelledGameGraph() {
        super();
    }

    public MultiLabelledGameGraph(HashSet<VER> vertices,
                     HashMap<VER, MultiLabel<T>> vertexLabels,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.outgoingEdges = new HashMap<>();
        this.incomingEdges = new HashMap<>();
        this.ownership = new HashMap<>(ownership);
    }

    public MultiLabelledGameGraph(HashSet<VER> vertices,
                     HashMap<VER, MultiLabel<T>> vertexLabels,
                     HashMap<VER, HashMap<VER, MultiLabel<T>>> outgoingEdges,
                     HashMap<VER, HashMap<VER, MultiLabel<T>>> incomingEdges,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.outgoingEdges = new HashMap<>(outgoingEdges);
        this.incomingEdges = new HashMap<>(incomingEdges);
        this.ownership = new HashMap<>(ownership);
    }

    public MultiLabelledGameGraph(HashSet<VER> vertices,
                     HashMap<VER, MultiLabel<T>> vertexLabels,
                     ArrayList<Triplet<VER, VER, MultiLabel<T>>> edges,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.ownership = new HashMap<>(ownership);
        this.outgoingEdges = new HashMap<>();
        this.incomingEdges = new HashMap<>();
        for (VER vertex : vertices) {
            this.outgoingEdges.put(vertex, new HashMap<>());
            this.incomingEdges.put(vertex, new HashMap<>());
        }
        for (Triplet<VER, VER, MultiLabel<T>> edge : edges) {
            VER source = edge.getValue0();
            VER target = edge.getValue1();
            MultiLabel<T> label = edge.getValue2();
            if (!this.vertices.contains(source) || !this.vertices.contains(target)) {
                throw new IllegalArgumentException("Vertices " + source + " or " + target + " are not valid vertices.");
            }
            if (!this.outgoingEdges.containsKey(source)) {
                this.outgoingEdges.put(source, new HashMap<>());
            }
            if (!this.incomingEdges.containsKey(target)) {
                this.incomingEdges.put(target, new HashMap<>());
            }
            this.outgoingEdges.get(source).put(target, label);
            this.incomingEdges.get(target).put(source, label);
        }
    }

    public MultiLabelledGameGraph(MultiLabelledGameGraph<VER, T> graph) {
        super(graph);
    }

    public T getVertexLabelAtIndex(VER vertex, int index) {
        return getVertexLabel(vertex).getLabel(index);
    }

    public void setVertexLabelAtIndex(VER vertex, int index, T label) {
        getVertexLabel(vertex).setLabel(index, label);
    }

    public T getEdgeLabelAtIndex(VER source, VER target, int index) {
        return getEdgeLabel(source, target).getLabel(index);
    }

    public void setEdgeLabelAtIndex(VER source, VER target, int index, T label) {
        getEdgeLabel(source, target).setLabel(index, label);
    }

    public T getMaximumVertexLabelAtIndex(int index) {
        T max = null;
        for (VER vertex : vertices) {
            T label = getVertexLabelAtIndex(vertex, index);
            if (max == null || label.compareTo(max) > 0) {
                max = label;
            }
        }
        return max;
    }

    public T getMaximumEdgeLabelAtIndex(int index) {
        T max = null;
        for (VER vertex : vertices) {
            for (VER target : outgoingEdges.get(vertex).keySet()) {
                T label = getEdgeLabelAtIndex(vertex, target, index);
                if (max == null || label.compareTo(max) > 0) {
                    max = label;
                }
            }
        }
        return max;
    }


}
