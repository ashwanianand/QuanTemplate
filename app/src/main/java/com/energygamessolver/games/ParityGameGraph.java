/*
 * ParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/16/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.utils.GraphsUtils;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ParityGameGraph extends GameGraph {



    public ParityGameGraph() {
        super();
    }

    public ParityGameGraph(Integer numVertices,
                           HashMap<Integer, Player> ownership) {
        super(numVertices, ownership);
    }

    public ParityGameGraph(Integer numVertices,
                           HashMap<Integer, Player> ownership,
                           ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(numVertices, ownership, edges);
    }

    public Integer getPriority(Integer sourceVertex, Integer targetVertex) {
        return getWeight(sourceVertex, targetVertex);
    }

    public Integer getMaxPriority() {
        return super.getMaxWeight();
    }

    public void modifyPriority(Integer sourceVertex, Integer targetVertex, Integer priority) {
        addEdge(sourceVertex, targetVertex, priority);
    }


    public void reduceParity() {
        ArrayList<Integer> distinctParityValues = GraphsUtils.getDistinctParityValues(this);
        HashMap<Integer, Integer> newPriorityMap = GraphsUtils.getNewPriorityMap(distinctParityValues);

        for (int i = 0; i <= numVertices; i++) {
            for (Map.Entry<Integer, Integer> entry : outNeighbors.get(i).entrySet()) {
                Integer target = entry.getKey();
                Integer priority = entry.getValue();
                modifyPriority(i, target, newPriorityMap.get(priority));
            }
        }

    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= numVertices; i++) {
            if (outNeighbors.containsKey(i)) {
                sb.append(i).append(" ").append(getOwner(i)).append(" ");
                sb.append(edgesFromVertex(i));
            }
        }
        return sb.toString();
    }




}
