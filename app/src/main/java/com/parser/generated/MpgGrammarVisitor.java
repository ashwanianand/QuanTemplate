// Generated from MpgGrammar.g4 by ANTLR 4.13.1
package com.parser.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MpgGrammarParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MpgGrammarVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#mpgFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMpgFile(MpgGrammarParser.MpgFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#vertices}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertices(MpgGrammarParser.VerticesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#edges}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEdges(MpgGrammarParser.EdgesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#vertex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertex(MpgGrammarParser.VertexContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#ownerType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOwnerType(MpgGrammarParser.OwnerTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#edge}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEdge(MpgGrammarParser.EdgeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MpgGrammarParser#nextVertex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNextVertex(MpgGrammarParser.NextVertexContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PositiveInt}
	 * labeled alternative in {@link MpgGrammarParser#weight}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositiveInt(MpgGrammarParser.PositiveIntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NegativeInt}
	 * labeled alternative in {@link MpgGrammarParser#weight}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegativeInt(MpgGrammarParser.NegativeIntContext ctx);
}