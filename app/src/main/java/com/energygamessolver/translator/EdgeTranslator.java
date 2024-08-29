package com.energygamessolver.translator;

import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarParser;
import com.utils.LoggerUtils;
import org.javatuples.Pair;

import java.util.logging.Logger;

public class EdgeTranslator extends MpgGrammarBaseVisitor<Pair<Integer, Integer>> {

    private static final Logger logger = Logger.getLogger(EdgeTranslator.class.getName());

    @Override
    public Pair<Integer, Integer> visitEdge(MpgGrammarParser.EdgeContext ctx) {

        Pair<Integer, Integer> edge;
        try {
            Integer target = new VertexTranslator().visitNextVertex(ctx.nextVertex());
            Integer weight;
            if (ctx.edgeWeight instanceof MpgGrammarParser.PositiveIntContext) {
                weight = new WeightTranslator().visitPositiveInt((MpgGrammarParser.PositiveIntContext) ctx.edgeWeight);
            } else {
                weight = new WeightTranslator().visitNegativeInt((MpgGrammarParser.NegativeIntContext) ctx.edgeWeight);
            }
            edge = new Pair<>(target, weight);
            return edge;
        } catch (Exception ParseException) {
            logger.severe("Error in parsing edge at line "
                    + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
