/*
 * IncompleteMeanpayoffCoBuechiSolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 10/8/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.PermissiveEnergyStrategy;
import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.templates.CoLive;
import com.energygamessolver.templates.Unsafe;
import com.utils.GraphsUtils;
import com.utils.SolverUtils;
import lombok.Getter;
import org.javatuples.Triplet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashSet;

public class IncompleteMeanpayoffCoBuechiSolver {
    private static final Logger log = LoggerFactory.getLogger(IncompleteMeanpayoffCoBuechiSolver.class);
    
    EnergyParityGameGraph energyParityGameGraph;
    HashSet<Integer> winningRegionMP;
    HashSet<Integer> winningRegionCoBuechi;

    StandardEnergySolver energySolver;
    PermissiveEnergyStrategy<Integer> permissiveEnergyStrategy;
    Unsafe<Integer> unsafeMP;
    Unsafe<Integer> unsafeCoBuechi;
    CoLive<Integer> coLive;

    @Getter
    Integer numRounds = 1;
    @Getter
    ArrayList<Integer> conflictsPerRoundCoBuechi = new ArrayList<>();
    @Getter
    ArrayList<Integer> conflictsPerRoundMP = new ArrayList<>();

    public IncompleteMeanpayoffCoBuechiSolver(EnergyParityGameGraph energyParityGameGraph) {
        this.energyParityGameGraph = new EnergyParityGameGraph(energyParityGameGraph);
    }

    public HashSet<Integer> getMinWinningRegion() {
        if (energySolver == null) {
            energySolver = new StandardEnergySolver(GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0));
        }

        Triplet<HashSet<Integer>, Unsafe<Integer>, CoLive<Integer>> solvedCoBuechi = SolverUtils.solveCoBuechi(energyParityGameGraph);
        winningRegionCoBuechi = solvedCoBuechi.getValue0();
        unsafeCoBuechi = solvedCoBuechi.getValue1();
        coLive = solvedCoBuechi.getValue2();

        this.energyParityGameGraph.subgraph(winningRegionCoBuechi);
        this.energySolver.subgraph(winningRegionCoBuechi);
        log.debug("energy parity graph now has {} vertices, and energy game has {} vertices", 
                energyParityGameGraph.getVertices().size(), energySolver.energyGameGraph.getVertices().size());

        winningRegionMP = energySolver.solveForPlayer(Player.MIN);
        unsafeMP = energySolver.getUnsafe(Player.MIN);
        permissiveEnergyStrategy = energySolver.getPermissiveEnergyStrategy();


        HashSet<Integer> conflictedCoBuechi = findConflictedCoBuechi();
        HashSet<Integer> conflictedMP = findConflictedMP(energySolver);

        conflictsPerRoundCoBuechi.add(conflictedCoBuechi.size());
        conflictsPerRoundMP.add(conflictedMP.size());

        while (!(conflictedMP.isEmpty() && conflictedCoBuechi.isEmpty())) {
            log.debug("Round: {} Conflicted CoBuechi: {} Conflicted MP: {}", numRounds, conflictedCoBuechi.size(), conflictedMP.size());
            solvedCoBuechi = SolverUtils.solveCoBuechi(energyParityGameGraph);
            winningRegionCoBuechi = solvedCoBuechi.getValue0();
            unsafeCoBuechi = solvedCoBuechi.getValue1();
            coLive = solvedCoBuechi.getValue2();

            this.energyParityGameGraph.subgraph(winningRegionCoBuechi);
            this.energySolver.subgraph(winningRegionCoBuechi);
            log.debug("energy parity graph now has {} vertices, and energy game has {} vertices",
                    energyParityGameGraph.getVertices().size(), energySolver.energyGameGraph.getVertices().size());

            winningRegionMP = energySolver.solveForPlayer(Player.MIN);
            unsafeMP = energySolver.getUnsafe(Player.MIN);
            permissiveEnergyStrategy = energySolver.getPermissiveEnergyStrategy();

            conflictedCoBuechi = findConflictedCoBuechi();
            conflictedMP = findConflictedMP(energySolver);

            conflictsPerRoundCoBuechi.add(conflictedCoBuechi.size());
            conflictsPerRoundMP.add(conflictedMP.size());

            numRounds++;
        }
//        System.out.println("coBuechi Winning region: " + winningRegionCoBuechi);
//        System.out.println("MP Winning region: " + winningRegionMP);
        return GraphsUtils.setIntersectionSet(winningRegionMP, winningRegionCoBuechi);
    }

    private HashSet<Integer> findConflictedMP(StandardEnergySolver energySolver) {
        HashSet<Integer> conflictedMP = new HashSet<>();
        for (Integer vertex: energyParityGameGraph.getVerticesOwnedBy(Player.MIN)) {
            if (!winningRegionMP.contains(vertex)) {
                continue;
            }
            boolean isConflicted = true;
            for (Integer neighbor: permissiveEnergyStrategy.getEdgesWithMinActivationEnergy(vertex)) {
                if (!(unsafeMP.contains(vertex, neighbor) || unsafeCoBuechi.contains(vertex, neighbor) || coLive.contains(vertex, neighbor))) {
                    isConflicted = false;
                    break;
                }
                energySolver.energyGameGraph.removeEdge(vertex, neighbor);
            }
            if (isConflicted) {
                conflictedMP.add(vertex);
            }
        }
        return conflictedMP;
    }

    private HashSet<Integer> findConflictedCoBuechi() {
        HashSet<Integer> conflictedCoBuechi = new HashSet<>();
        for (Integer vertex: energyParityGameGraph.getVerticesOwnedBy(Player.MIN)) {
            if (!winningRegionCoBuechi.contains(vertex)) {
                continue;
            }
            boolean isConflicted = true;
            for (Integer neighbor: energyParityGameGraph.getOutNeighborsSet(vertex)) {
                if (!(unsafeMP.contains(vertex, neighbor) || unsafeCoBuechi.contains(vertex, neighbor) || coLive.contains(vertex, neighbor))) {
                    isConflicted = false;
                    break;
                }
            }
            if (isConflicted) {
                conflictedCoBuechi.add(vertex);
                energyParityGameGraph.setParity(vertex, 1);
            }
        }
        return conflictedCoBuechi;
    }


    public HashSet<Integer> solveIncrementally(HashSet<Integer> additionalCoBuechi, Player player) { //TODO: Implement for MAX player
        for (Integer vertex : additionalCoBuechi) {
            if (energyParityGameGraph.getVertices().contains(vertex)) {
                energyParityGameGraph.setParity(vertex, 1);
            }
        }


        return getMinWinningRegion();

    }

    public void subgraph(HashSet<Integer> vertices) {
        energyParityGameGraph.subgraph(vertices);
        energySolver.subgraph(vertices);
    }

}
