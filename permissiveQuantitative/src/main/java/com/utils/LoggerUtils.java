package com.utils;

import org.antlr.v4.runtime.ParserRuleContext;

public class LoggerUtils {
    public static String getErrorPosition(ParserRuleContext ctx) {
        return ctx.getStart().getLine() + ", " + (ctx.getStart().getCharPositionInLine() + 1);
    }
}
