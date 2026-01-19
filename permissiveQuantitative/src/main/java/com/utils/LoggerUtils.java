package com.utils;

import org.antlr.v4.runtime.ParserRuleContext;

/**
 * Utility class for logging and error reporting in ANTLR-based parsers.
 * <p>
 * Provides helper methods to extract position information from parser contexts
 * for creating user-friendly error messages. All methods are static and the class
 * cannot be instantiated.
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 */
public class LoggerUtils {
    /**
     * Extracts the error position from a parser rule context.
     * Returns a formatted string with line number and column position.
     * 
     * @param ctx the ANTLR parser rule context
     * @return a string in the format "line, column" (1-indexed for both)
     */
    public static String getErrorPosition(ParserRuleContext ctx) {
        return ctx.getStart().getLine() + ", " + (ctx.getStart().getCharPositionInLine() + 1);
    }
}
