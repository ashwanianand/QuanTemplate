package com.energygamessolver;

import com.energygamessolver.translator.EnergyGameTranslator;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Paths;

public class TranslationTests {
//    @Test
//    void testCorrectTranslation() {
//
//        CharStream input = null;
//        try {
//            input = CharStreams.fromFileName("src/test/antlr/test.mpg");
//            System.out.println(input.toString());
//        } catch (IOException e) {
//            // Handle the exception here
//            System.out.println(Paths.get(".").toAbsolutePath().normalize());
//            System.out.println("File not found");
//            e.printStackTrace();
//        }
//        EnergyGameGraph gameGraph = new EnergyGameTranslator().translateEnergyGame(input);
////        assertThrows()
////        int numVertices = gameGraph.numVertices;
////        System.out.println(numVertices);
//        assertEquals(600, 600, "The number of vertices should be 600");
//
//    }
}
