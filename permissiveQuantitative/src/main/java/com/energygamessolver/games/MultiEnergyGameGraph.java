/*
 * MultiEnergyGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/21/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.EdgeLabelledGameGraph;
import com.energygamessolver.games.graphs.MultiLabel;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MultiEnergyGameGraph extends EdgeLabelledGameGraph<Integer, MultiLabel<Integer>> {
    public MultiEnergyGameGraph() {
        super();
    }

    public MultiEnergyGameGraph(MultiEnergyGameGraph graph) {
        super(graph);
    }

    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, Player> ownership) {
        super(vertices, ownership);
    }

    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> outgoingEdges,
                                HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> incomingEdges,
                                HashMap<Integer, Player> ownership) {
        super(vertices, outgoingEdges, incomingEdges, ownership);
    }

    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, Player> ownership,
                                ArrayList<Triplet<Integer, Integer, MultiLabel<Integer>>> edges) {
        super(vertices, ownership, edges);
    }

    public Integer getEnergyAtIndex(Integer source, Integer target, Integer index) {
        return super.getEdgeLabel(source, target).getLabel(index);
    }

    public void setEnergyAtIndex(Integer source, Integer target, Integer energy, Integer index) {
        outgoingEdges.get(source).get(target).setLabel(index, energy);
        incomingEdges.get(target).get(source).setLabel(index, energy);
    }


    public Integer getMaximumAbsoluteEnergyAtIndex(Integer index) {
        int maxAbsoluteEnergy = 0;
        for (Integer vertex : getVertices()) {
            for (Integer outgoingVertex : getOutNeighbors(vertex).keySet()) {
                int energy = getEnergyAtIndex(vertex, outgoingVertex, index);
                if (Math.abs(energy) > maxAbsoluteEnergy) {
                    maxAbsoluteEnergy = Math.abs(energy);
                }
            }
        }
        return maxAbsoluteEnergy;
    }

    public Integer getDimension() {
        int dimension = 0;
        for (Map.Entry<Integer, HashMap<Integer, MultiLabel<Integer>>> outgoingEntry : outgoingEdges.entrySet()) {
            for (Map.Entry<Integer, MultiLabel<Integer>> edgeEntry : outgoingEntry.getValue().entrySet()) {
                dimension = edgeEntry.getValue().getDimension();
                return dimension;
            }
        }
        return dimension;
    }

}
