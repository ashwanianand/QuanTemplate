/*
 * MultiEnergySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/21/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.PermissiveEnergyStrategy;
import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.MultiEnergyGameGraph;
import com.utils.GraphsUtils;


import java.util.HashMap;
import java.util.HashSet;

public class MultiEnergySolver {
    protected MultiEnergyGameGraph multiEnergyGameGraph;
    protected HashMap<Integer, HashSet<Integer>> deletedEdges;
    protected HashMap<Integer, EnergyGameGraph> energyGameGraphs;
//    protected HashMap<Integer, PermissiveEnergyStrategy<Integer>> strategies;
    protected HashMap<Integer, PermissiveEnergySolver> solvers;
    protected boolean solved = false;

    public MultiEnergySolver(MultiEnergyGameGraph multiEnergyGameGraph) {
        this.multiEnergyGameGraph = multiEnergyGameGraph;
        this.deletedEdges = new HashMap<>();
        this.energyGameGraphs = new HashMap<>();
//        this.strategies = new HashMap<>();
        this.solvers = new HashMap<>();

    }

    private void initialize() {
        if (!solved) {
            for (Integer vertex : multiEnergyGameGraph.getVertices()) {
                deletedEdges.put(vertex, new HashSet<>());
            }
            for (int index = 0; index < multiEnergyGameGraph.getDimension(); index++) {
                EnergyGameGraph energyGameGraph = GraphsUtils
                        .getEnergyGameGraphFromMultiEnergyGameGraph(multiEnergyGameGraph, index);
                energyGameGraphs.put(index, energyGameGraph);
                solvers.put(index, new PermissiveEnergySolver(energyGameGraph));
            }
        }
        solved = true;
    }

    public HashSet<Integer> solveForPlayer(Player player, Boolean parallel) {

        // Initialize all the variables
        initialize();






        solved = true;
        return getWinningRegion(player);
    }

    public HashSet<Integer> getWinningRegion(Player player) {
        HashSet<Integer> minWinningRegion = new HashSet<>();
        HashSet<Integer> maxWinningRegion = new HashSet<>();
        //TODO: Implement this when there is an algorithm for multi-energy games
        return player == Player.MIN ? minWinningRegion : maxWinningRegion;
    }

}
