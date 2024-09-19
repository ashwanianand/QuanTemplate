/*
 * StandardEnergyParitySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.utils.GraphsUtils;

import java.util.HashSet;
import java.util.Map;

import static com.energygamessolver.Player.MAX;
import static com.energygamessolver.Player.MIN;

public class StandardEnergyParitySolver {
    protected EnergyParityGameGraph energyParityGameGraph;

    public StandardEnergyParitySolver(EnergyParityGameGraph energyParityGameGraph) {
        this.energyParityGameGraph = energyParityGameGraph;
    }

    public HashSet<Integer> solveForPlayer(Player player) {
        HashSet<Integer> winningRegion = solveForMinPlayer();
        if (player == MIN) {
            return winningRegion;
        } else {
            return GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), winningRegion);
        }
    }

    private HashSet<Integer> solveForMinPlayer() {
        if (energyParityGameGraph.getVertices().isEmpty()) {
            return new HashSet<>();
        }

        Integer maxParity = energyParityGameGraph.getMaximumParity();
        if (maxParity % 2 == 0) {
            return solveForEvenMaxParity(maxParity);
        } else {
            return solveForOddMaxParity(maxParity);
        }
    }

    private HashSet<Integer> solveForEvenMaxParity(Integer maxParity) {
        HashSet<Integer> winningRegion = new HashSet<>(energyParityGameGraph.getVertices());
        int oldSizeOfWinningRegion;
        int newSizeOfWinningRegion = winningRegion.size();
        do {
            oldSizeOfWinningRegion = newSizeOfWinningRegion;
            EnergyGameGraph energyGameGraph = GraphsUtils
                    .getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0);
            updateEnergyForEnergyParitySolver(energyGameGraph);
            StandardEnergySolver energySolver = new StandardEnergySolver(energyGameGraph);
            HashSet<Integer> winningRegionEnergyA = energySolver.solveForPlayer(MIN);
            HashSet<Integer> restrictedRegion = GraphsUtils.setMinusSet(winningRegionEnergyA,
                    energyGameGraph.attractor(GraphsUtils.setIntersectionSet(winningRegionEnergyA,
                                    energyParityGameGraph.getVerticesWithPriority(maxParity)),
                            Player.MIN));

            EnergyParityGameGraph restrictedGraph = subgraphNew(restrictedRegion);
            StandardEnergyParitySolver restrictedSolver = new StandardEnergyParitySolver(restrictedGraph);
            HashSet<Integer> winningRegionRestrictedZ = restrictedSolver.solveForPlayer(MAX);
            winningRegion = GraphsUtils.setMinusSet(winningRegionEnergyA, energyParityGameGraph.attractor(winningRegionRestrictedZ, MAX));
            newSizeOfWinningRegion = winningRegion.size();
            energyParityGameGraph.subgraph(winningRegion);
        } while (oldSizeOfWinningRegion != newSizeOfWinningRegion);
        return winningRegion;
    }

    private HashSet<Integer> solveForOddMaxParity(Integer maxParity) {
        HashSet<Integer> winningRegion = new HashSet<>(energyParityGameGraph.getVertices());
        int oldSizeOfWinningRegion;
        int newSizeOfWinningRegion = winningRegion.size();
        do {
            oldSizeOfWinningRegion = newSizeOfWinningRegion;
            HashSet<Integer> attractorY = energyParityGameGraph.attractor(GraphsUtils.setIntersectionSet(winningRegion, energyParityGameGraph.getVerticesWithPriority(maxParity)), MAX);
            HashSet<Integer> restrictedRegion = GraphsUtils.setMinusSet(winningRegion, attractorY);
            EnergyParityGameGraph restrictedGraph = subgraphNew(restrictedRegion);
            StandardEnergyParitySolver restrictedSolver = new StandardEnergyParitySolver(restrictedGraph);
            HashSet<Integer> winningRegionRestrictedZ = restrictedSolver.solveForPlayer(MIN);
            HashSet<Integer> attractorZ = energyParityGameGraph.attractor(winningRegionRestrictedZ, MIN);
            winningRegion = GraphsUtils.setMinusSet(winningRegion, attractorZ);
            newSizeOfWinningRegion = winningRegion.size();
        } while (oldSizeOfWinningRegion != newSizeOfWinningRegion);

        return GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), winningRegion);
    }



    private void updateEnergyForEnergyParitySolver(EnergyGameGraph energyGameGraph) {
        Integer maxParity = energyParityGameGraph.getMaximumParity();
        int numVertices = energyGameGraph.vertices.size();
        for (Integer vertex : energyGameGraph.getVertices()) {
            Integer parityOfSource = energyParityGameGraph.getParity(vertex);
            double scalingFactor = Math.pow(numVertices + 1, maxParity + 1);
            double deltaVertex = ((Math.pow(-1, parityOfSource)) * (Math.pow(numVertices + 1, parityOfSource)));
            for (Map.Entry<Integer, Integer> targetEntry : energyGameGraph.getOutNeighbors(vertex).entrySet()) {
                Integer newWeight =  (int) ((energyGameGraph.getEnergy(vertex, targetEntry.getKey()) * scalingFactor)
                        + deltaVertex);
                energyGameGraph.setEnergy(vertex, targetEntry.getKey(), newWeight);
            }
        }

    }

    public EnergyParityGameGraph subgraphNew(HashSet<Integer> vertices) {
        EnergyParityGameGraph newGraph = new EnergyParityGameGraph(this.energyParityGameGraph);
        HashSet<Integer> verticesToRemove = GraphsUtils.complementOfSet(newGraph.getVertices(), vertices);
        for (Integer vertex : verticesToRemove) {
            newGraph.removeVertex(vertex);
        }
        return newGraph;
    }



}
