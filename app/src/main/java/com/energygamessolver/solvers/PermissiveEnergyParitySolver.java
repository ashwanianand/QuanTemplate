/*
 * PermissiveEnergyParitySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.utils.GraphsUtils;

import java.util.HashMap;
import java.util.HashSet;

import static com.energygamessolver.Player.MIN;

public class PermissiveEnergyParitySolver {

    protected EnergyParityGameGraph energyParityGameGraph;

    public PermissiveEnergyParitySolver(EnergyParityGameGraph energyParityGameGraph) {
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
        return null;
    }
}
