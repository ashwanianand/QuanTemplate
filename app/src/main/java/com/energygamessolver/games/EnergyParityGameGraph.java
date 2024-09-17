/*
 * EnergyParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/16/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;

import static com.utils.GraphsUtils.getDistinctParityValues;
import static com.utils.GraphsUtils.getNewPriorityMap;

public class EnergyParityGameGraph extends GeneralizedGameGraph {
    public EnergyParityGameGraph() {
        super();
    }

    public EnergyParityGameGraph(EnergyParityGameGraph energyParityGameGraph) {
        super(energyParityGameGraph);
    }

    public EnergyParityGameGraph(Integer numVertices, HashMap<Integer, Player> ownership) {
        super(numVertices, ownership);
    }

    public EnergyParityGameGraph(Integer numVertices,
                                 HashMap<Integer, Player> ownership,
                                 ArrayList<Triplet<Integer, Integer, MultiLabel>>edges) {
        super(numVertices, ownership,1, 1, edges);
    }

    public Integer getPriority(Integer sourceVertex, Integer targetVertex) {
        return getLabels(sourceVertex, targetVertex).getLabel(1);
    }

    public Integer getEnergy(Integer sourceVertex, Integer targetVertex) {
        return getLabels(sourceVertex, targetVertex).getLabel(0);
    }

    public Integer getMaxPriority() {
        return super.getMaxLabel(1);
    }

    public Integer getMaxEnergy() {
        return super.getMaxLabel(0);
    }

    public void modifyPriority(Integer sourceVertex, Integer targetVertex, Integer priority) {
        MultiLabel labels = getLabels(sourceVertex, targetVertex);
        labels.changeLabel(1, priority);
        addEdge(sourceVertex, targetVertex, labels);
    }

    public void modifyEnergy(Integer sourceVertex, Integer targetVertex, Integer energy) {
        MultiLabel labels = getLabels(sourceVertex, targetVertex);
        labels.changeLabel(0, energy);
        addEdge(sourceVertex, targetVertex, labels);
    }

    public void reduceParity() {
        ArrayList<Integer> distinctParityValues = getDistinctParityValues(this);
        HashMap<Integer, Integer> newPriorityMap = getNewPriorityMap(distinctParityValues);

        for (int i = 0; i <= numVertices; i++) {
            for (Integer target : outNeighbors.get(i).keySet()) {
                Integer priority = getPriority(i, target);
                modifyPriority(i, target, newPriorityMap.get(priority));
            }
        }
    }

    @Override
    public EnergyGameGraph getEnergyGameGraph(int index) {
        return super.getEnergyGameGraph(0);
    }

    @Override
    public ParityGameGraph getParityGameGraph(int index) {
        return super.getParityGameGraph(1);
    }

    public ArrayList<Integer> allVerticesWithPriority(int priority) {

    }


}
