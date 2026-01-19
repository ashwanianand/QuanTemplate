/*
 * StandardMeanpayoffCoBuechiSolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 10/7/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.utils.GraphsUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;

import static com.utils.SolverUtils.computeAttractor;
import static com.utils.SolverUtils.subgraphNew;

public class StandardMeanpayoffCoBuechiSolver {
    private static final Logger log = LoggerFactory.getLogger(StandardMeanpayoffCoBuechiSolver.class);
    
    EnergyParityGameGraph energyParityGameGraph;
    HashSet<Integer> minWinningRegion;
    boolean isSolved = false;

    public StandardMeanpayoffCoBuechiSolver(EnergyParityGameGraph energyParityGameGraph) {
        this.energyParityGameGraph = new EnergyParityGameGraph(energyParityGameGraph);
    }

    public HashSet<Integer> getWinningRegion(Player player) {
        if (!isSolved) {
            solveForMin();
        }
        if (player == Player.MIN) {
            return minWinningRegion;
        } else {
            return GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), minWinningRegion);
        }
    }

    public void solveForMin() {

        HashSet<Integer> verticesWithPriorityOne = energyParityGameGraph.getVerticesWithPriority(1);
        minWinningRegion = new HashSet<>();
        HashSet<Integer> oneAttractor = computeAttractor(energyParityGameGraph, Player.MAX, verticesWithPriorityOne);
        HashSet<Integer> complementOfOneAttractor = GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), oneAttractor);
        if (!complementOfOneAttractor.isEmpty()) {
            EnergyParityGameGraph subgraph = subgraphNew(energyParityGameGraph, complementOfOneAttractor);
            EnergyGameGraph subgraphEnergyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(subgraph, 0);
            log.debug("\tsubgraph has {} vertices", subgraph.getVertices().size());
            StandardEnergySolver energySolver = new StandardEnergySolver(subgraphEnergyGameGraph);
            HashSet<Integer> safetyInSubgraph = energySolver.solveForPlayer(Player.MIN);
//            PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(subgraphEnergyGameGraph);
//            HashSet<Integer> safetyInSubgraph = permissiveEnergySolver.solveForPlayer(Player.MIN);
//            HashSet<Integer> safetyInSubgraphPermissive = permissiveEnergySolver.solveForPlayer(Player.MIN);
            if (safetyInSubgraph.isEmpty()) {
                isSolved = true;
                return;
            }
            HashSet<Integer> attractorOfSafetyWinningRegion = computeAttractor(energyParityGameGraph, Player.MIN, safetyInSubgraph);
            minWinningRegion.addAll(attractorOfSafetyWinningRegion);
            HashSet<Integer> complementOfAttractorOfSafetyWinningRegion = GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), attractorOfSafetyWinningRegion);
            if (!complementOfAttractorOfSafetyWinningRegion.isEmpty()) {
                subgraph = subgraphNew(energyParityGameGraph, complementOfAttractorOfSafetyWinningRegion);
                StandardMeanpayoffCoBuechiSolver subgraphMeanpayoffCoBuechiSolver = new StandardMeanpayoffCoBuechiSolver(subgraph);
                minWinningRegion.addAll(subgraphMeanpayoffCoBuechiSolver.getWinningRegion(Player.MIN));
            }
        }

        isSolved = true;

    }

    public void subgraph(HashSet<Integer> vertices) {
        energyParityGameGraph.subgraph(vertices);
        isSolved = false;
    }

    public HashSet<Integer> solveIncrementally(HashSet<Integer> additionalCoBuechi, Player player) {
        for (Integer vertex : additionalCoBuechi) {
            if (energyParityGameGraph.vertices.contains(vertex)) {
                energyParityGameGraph.setParity(vertex, 1);
            }
        }
        isSolved = false;

        return getWinningRegion(player);
    }
}
