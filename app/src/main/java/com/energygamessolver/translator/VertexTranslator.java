package com.energygamessolver.translator;

import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarParser;
import com.utils.LoggerUtils;

import java.util.logging.Logger;

public class VertexTranslator extends MpgGrammarBaseVisitor<Integer> {

    private static final Logger logger = Logger.getLogger(VertexTranslator.class.getName());

    @Override
    public Integer visitVertex(MpgGrammarParser.VertexContext ctx) {
        try {
            String vertex = ctx.getChild(0).getText();
            return Integer.parseInt(vertex);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing vertex at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }

    @Override
    public Integer visitNextVertex(MpgGrammarParser.NextVertexContext ctx) {
        try {
            String vertex = ctx.getChild(0).getText();
            return Integer.parseInt(vertex);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing the target vertex at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
