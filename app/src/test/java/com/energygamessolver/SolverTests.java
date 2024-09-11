/*
 * SolverTests
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver;


import com.energygamessolver.solvers.StandardEnergySolver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SolverTests {

    @Test
    void testStandardEnergySolverConstructor() {

        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(Player.MIN);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addEdge(0, 1, -1);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(1, 0, 2);
        energyGameGraph.addEdge(1, 1, 0);
        energyGameGraph.addEdge(2, 0, 2);
        energyGameGraph.addEdge(2, 2, -1);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        assertNotNull(solver, "solver should be created");
    }

    @Test
    void testStandardEnergySolverValues() {
        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(Player.MIN);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addEdge(0, 1, -1);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(1, 0, 2);
        energyGameGraph.addEdge(1, 1, 0);
        energyGameGraph.addEdge(2, 0, 2);
        energyGameGraph.addEdge(2, 2, -1);
    }

}
