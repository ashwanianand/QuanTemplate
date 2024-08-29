/**
 * TotalVerticesTranslator
 * 
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 28/08/2024.
 */

package com.energygamessolver.translator;

import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarParser;
import com.utils.LoggerUtils;

import java.util.logging.Logger;

public class TotalVerticesTranslator extends MpgGrammarBaseVisitor<Integer> {

    private static final Logger logger = Logger.getLogger(TotalVerticesTranslator.class.getName());

    @Override
    public Integer visitVertices(MpgGrammarParser.VerticesContext ctx) {
        try {
            String totalVertices = ctx.INT().getText();
            return Integer.parseInt(totalVertices);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing total vertices at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
