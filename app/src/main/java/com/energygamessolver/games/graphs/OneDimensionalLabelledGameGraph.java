/*
 * OneDimensionalLabelledGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;

public class OneDimensionalLabelledGameGraph<VER, T extends Comparable<T>> extends MultiLabelledGameGraph<VER, T> {

    public OneDimensionalLabelledGameGraph() {
        super();
    }

    public OneDimensionalLabelledGameGraph(OneDimensionalLabelledGameGraph<VER, T> graph) {
        super(graph);
    }

    public void addVertexOneDimensionalLabel(VER vertex, T label, Player owner) {
        super.addVertex(vertex, new Label<>(label), owner);
    }

    public void addEdgeOneDimensionalLabel(VER source, VER target, T label) {
        super.addEdge(source, target, new Label<>(label));
    }

    public Label<T> getVertexLabel(VER vertex) {
        return (Label<T>) super.getVertexLabel(vertex);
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
