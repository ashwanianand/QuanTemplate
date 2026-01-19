/*
 * OneDimensionalLabelledGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class OneDimensionalLabelledGameGraph<VER, T extends Comparable<T>> extends MultiLabelledGameGraph<VER, T> {

    public OneDimensionalLabelledGameGraph() {
        super();
    }

    public OneDimensionalLabelledGameGraph(OneDimensionalLabelledGameGraph<VER, T> graph) {
        super(graph);
    }

    public OneDimensionalLabelledGameGraph(HashSet<VER> vertices,
                                           HashMap<VER, T> vertexLabels,
                                           HashMap<VER, HashMap<VER, T>> outgoingEdges,
                                           HashMap<VER, HashMap<VER, T>> incomingEdges,
                                           HashMap<VER, Player> ownership) {

        super(vertices,
                getVerMultiLabelHashMap(vertices, vertexLabels),
                getEdgesMultiLabels(outgoingEdges),
                getEdgesMultiLabels(incomingEdges),
                ownership);
    }

    public OneDimensionalLabelledGameGraph(HashSet<VER> vertices,
                                           HashMap<VER, T> vertexLabels,
                                           HashMap<VER, Player> ownership) {

        super(vertices,
                getVerMultiLabelHashMap(vertices, vertexLabels),
                ownership);
    }

    public OneDimensionalLabelledGameGraph(HashSet<VER> vertices,
                                           HashMap<VER, T> vertexLabels,
                                           ArrayList<Triplet<VER, VER, T>> edges,
                                           HashMap<VER, Player> ownership) {

        super(vertices,
                getVerMultiLabelHashMap(vertices, vertexLabels),
                getEdgesMultiLabels(edges),
                ownership);
    }

    private static <VER, T extends Comparable<T>> HashMap<VER, HashMap<VER, MultiLabel<T>>> getEdgesMultiLabels(HashMap<VER, HashMap<VER, T>> outgoingEdges) {
        HashMap<VER, HashMap<VER, MultiLabel<T>>> outgoingEdgesMultiLabels = new HashMap<>();
        for (var entry : outgoingEdges.entrySet()) {
            VER source = entry.getKey();
            HashMap<VER, MultiLabel<T>> targetMultiLabels = new HashMap<>();
            for (var targetEntry : entry.getValue().entrySet()) {
                VER target = targetEntry.getKey();
                T label = targetEntry.getValue();
                targetMultiLabels.put(target, new MultiLabel<>(label));
            }
            outgoingEdgesMultiLabels.put(source, targetMultiLabels);
        }
        return outgoingEdgesMultiLabels;
    }

    private static <VER, T extends Comparable<T>> ArrayList<Triplet<VER, VER, MultiLabel<T>>> getEdgesMultiLabels(ArrayList<Triplet<VER, VER, T>> edges) {
        ArrayList<Triplet<VER, VER, MultiLabel<T>>> edgesMultiLabels = new ArrayList<>();
        for (Triplet<VER, VER, T> edge : edges) {
            edgesMultiLabels.add(new Triplet<>(edge.getValue0(), edge.getValue1(), new MultiLabel<>(edge.getValue2())));
        }
        return edgesMultiLabels;
    }

    private static <VER, T extends Comparable<T>> HashMap<VER, MultiLabel<T>> getVerMultiLabelHashMap(HashSet<VER> vertices, HashMap<VER, T> vertexLabels) {
        HashMap<VER, MultiLabel<T>> vertexMultiLabels = new HashMap<>();
        for (VER vertex : vertices) {
            vertexMultiLabels.put(vertex, new MultiLabel<>(vertexLabels.get(vertex)));
        }
        return vertexMultiLabels;
    }

    public void addVertexOneDimensionalLabel(VER vertex, T label, Player owner) {
        super.addVertex(vertex, new Label<>(label), owner);
    }

    public void addEdgeOneDimensionalLabel(VER source, VER target, T label) {
        super.addEdge(source, target, new Label<>(label));
    }

    public MultiLabel<T> getVertexLabel(VER vertex) {
        return super.getVertexLabel(vertex);
    }

    public Label<T> getEdgeLabel(VER source, VER target) {
        return (Label<T>) super.getEdgeLabel(source, target);
    }

    public void setEdgeOneDimensionalLabel(VER source, VER target, T label) {
        super.setEdgeLabel(source, target, new Label<>(label));
    }

    public void setVertexOneDimensionalLabel(VER vertex, T label) {
        super.setVertexLabel(vertex, new Label<>(label));
    }

    public T getMaximumVertexLabel() {
        return getMaximumVertexLabelAtIndex(0);
    }

    public T getMaximumEdgeLabel() {
        return getMaximumEdgeLabelAtIndex(0);
    }




}
