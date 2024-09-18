// Generated from EpgGrammar.g4 by ANTLR 4.13.1
package com.parser.generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class EpgGrammarParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, WS=7, NEWLINE=8, INT=9;
	public static final int
		RULE_epgFile = 0, RULE_vertices = 1, RULE_outgoingEdgesFromVertex = 2, 
		RULE_priority = 3, RULE_vertex = 4, RULE_ownerType = 5, RULE_edge = 6, 
		RULE_nextVertex = 7, RULE_weight = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"epgFile", "vertices", "outgoingEdgesFromVertex", "priority", "vertex", 
			"ownerType", "edge", "nextVertex", "weight"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "':'", "','", "'MIN'", "'MAX'", "'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, "WS", "NEWLINE", "INT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "EpgGrammar.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public EpgGrammarParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EpgFileContext extends ParserRuleContext {
		public VerticesContext totalVertices;
		public OutgoingEdgesFromVertexContext outgoingEdgesFromVertex;
		public List<OutgoingEdgesFromVertexContext> edgesList = new ArrayList<OutgoingEdgesFromVertexContext>();
		public TerminalNode EOF() { return getToken(EpgGrammarParser.EOF, 0); }
		public VerticesContext vertices() {
			return getRuleContext(VerticesContext.class,0);
		}
		public List<OutgoingEdgesFromVertexContext> outgoingEdgesFromVertex() {
			return getRuleContexts(OutgoingEdgesFromVertexContext.class);
		}
		public OutgoingEdgesFromVertexContext outgoingEdgesFromVertex(int i) {
			return getRuleContext(OutgoingEdgesFromVertexContext.class,i);
		}
		public EpgFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_epgFile; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitEpgFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EpgFileContext epgFile() throws RecognitionException {
		EpgFileContext _localctx = new EpgFileContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_epgFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(18);
			((EpgFileContext)_localctx).totalVertices = vertices();
			setState(22);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==INT) {
				{
				{
				setState(19);
				((EpgFileContext)_localctx).outgoingEdgesFromVertex = outgoingEdgesFromVertex();
				((EpgFileContext)_localctx).edgesList.add(((EpgFileContext)_localctx).outgoingEdgesFromVertex);
				}
				}
				setState(24);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(25);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VerticesContext extends ParserRuleContext {
		public Token totalVerticesNumber;
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public VerticesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertices; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitVertices(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VerticesContext vertices() throws RecognitionException {
		VerticesContext _localctx = new VerticesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_vertices);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(27);
			((VerticesContext)_localctx).totalVerticesNumber = match(INT);
			setState(28);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OutgoingEdgesFromVertexContext extends ParserRuleContext {
		public VertexContext source;
		public PriorityContext priority;
		public List<PriorityContext> priorities = new ArrayList<PriorityContext>();
		public OwnerTypeContext owner;
		public EdgeContext edge;
		public List<EdgeContext> outgoingEdges = new ArrayList<EdgeContext>();
		public VertexContext vertex() {
			return getRuleContext(VertexContext.class,0);
		}
		public OwnerTypeContext ownerType() {
			return getRuleContext(OwnerTypeContext.class,0);
		}
		public List<PriorityContext> priority() {
			return getRuleContexts(PriorityContext.class);
		}
		public PriorityContext priority(int i) {
			return getRuleContext(PriorityContext.class,i);
		}
		public List<EdgeContext> edge() {
			return getRuleContexts(EdgeContext.class);
		}
		public EdgeContext edge(int i) {
			return getRuleContext(EdgeContext.class,i);
		}
		public OutgoingEdgesFromVertexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_outgoingEdgesFromVertex; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitOutgoingEdgesFromVertex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OutgoingEdgesFromVertexContext outgoingEdgesFromVertex() throws RecognitionException {
		OutgoingEdgesFromVertexContext _localctx = new OutgoingEdgesFromVertexContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_outgoingEdgesFromVertex);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			((OutgoingEdgesFromVertexContext)_localctx).source = vertex();
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(31);
				((OutgoingEdgesFromVertexContext)_localctx).priority = priority();
				((OutgoingEdgesFromVertexContext)_localctx).priorities.add(((OutgoingEdgesFromVertexContext)_localctx).priority);
				setState(36);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__1) {
					{
					{
					setState(32);
					match(T__1);
					setState(33);
					((OutgoingEdgesFromVertexContext)_localctx).priority = priority();
					((OutgoingEdgesFromVertexContext)_localctx).priorities.add(((OutgoingEdgesFromVertexContext)_localctx).priority);
					}
					}
					setState(38);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(41);
			((OutgoingEdgesFromVertexContext)_localctx).owner = ownerType();
			setState(50);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(42);
				((OutgoingEdgesFromVertexContext)_localctx).edge = edge();
				((OutgoingEdgesFromVertexContext)_localctx).outgoingEdges.add(((OutgoingEdgesFromVertexContext)_localctx).edge);
				setState(47);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__2) {
					{
					{
					setState(43);
					match(T__2);
					setState(44);
					((OutgoingEdgesFromVertexContext)_localctx).edge = edge();
					((OutgoingEdgesFromVertexContext)_localctx).outgoingEdges.add(((OutgoingEdgesFromVertexContext)_localctx).edge);
					}
					}
					setState(49);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(52);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PriorityContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public PriorityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_priority; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitPriority(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PriorityContext priority() throws RecognitionException {
		PriorityContext _localctx = new PriorityContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_priority);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VertexContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public VertexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertex; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitVertex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VertexContext vertex() throws RecognitionException {
		VertexContext _localctx = new VertexContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_vertex);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OwnerTypeContext extends ParserRuleContext {
		public OwnerTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ownerType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitOwnerType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OwnerTypeContext ownerType() throws RecognitionException {
		OwnerTypeContext _localctx = new OwnerTypeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ownerType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			_la = _input.LA(1);
			if ( !(_la==T__3 || _la==T__4) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EdgeContext extends ParserRuleContext {
		public NextVertexContext target;
		public WeightContext weight;
		public List<WeightContext> edgeWeights = new ArrayList<WeightContext>();
		public NextVertexContext nextVertex() {
			return getRuleContext(NextVertexContext.class,0);
		}
		public List<WeightContext> weight() {
			return getRuleContexts(WeightContext.class);
		}
		public WeightContext weight(int i) {
			return getRuleContext(WeightContext.class,i);
		}
		public EdgeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edge; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitEdge(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EdgeContext edge() throws RecognitionException {
		EdgeContext _localctx = new EdgeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_edge);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(60);
			((EdgeContext)_localctx).target = nextVertex();
			setState(70);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(61);
				match(T__1);
				setState(62);
				((EdgeContext)_localctx).weight = weight();
				((EdgeContext)_localctx).edgeWeights.add(((EdgeContext)_localctx).weight);
				setState(67);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__1) {
					{
					{
					setState(63);
					match(T__1);
					setState(64);
					((EdgeContext)_localctx).weight = weight();
					((EdgeContext)_localctx).edgeWeights.add(((EdgeContext)_localctx).weight);
					}
					}
					setState(69);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NextVertexContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public NextVertexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nextVertex; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitNextVertex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NextVertexContext nextVertex() throws RecognitionException {
		NextVertexContext _localctx = new NextVertexContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_nextVertex);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(72);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WeightContext extends ParserRuleContext {
		public WeightContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_weight; }
	 
		public WeightContext() { }
		public void copyFrom(WeightContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PositiveIntContext extends WeightContext {
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public PositiveIntContext(WeightContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitPositiveInt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NegativeIntContext extends WeightContext {
		public TerminalNode INT() { return getToken(EpgGrammarParser.INT, 0); }
		public NegativeIntContext(WeightContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EpgGrammarVisitor ) return ((EpgGrammarVisitor<? extends T>)visitor).visitNegativeInt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WeightContext weight() throws RecognitionException {
		WeightContext _localctx = new WeightContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_weight);
		try {
			setState(77);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				_localctx = new PositiveIntContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(74);
				match(INT);
				}
				break;
			case T__5:
				_localctx = new NegativeIntContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(75);
				match(T__5);
				setState(76);
				match(INT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\tP\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0001\u0000\u0005\u0000\u0015\b\u0000\n\u0000\f"+
		"\u0000\u0018\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002#\b"+
		"\u0002\n\u0002\f\u0002&\t\u0002\u0003\u0002(\b\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0005\u0002.\b\u0002\n\u0002\f\u00021\t"+
		"\u0002\u0003\u00023\b\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006B\b\u0006\n\u0006"+
		"\f\u0006E\t\u0006\u0003\u0006G\b\u0006\u0001\u0007\u0001\u0007\u0001\b"+
		"\u0001\b\u0001\b\u0003\bN\b\b\u0001\b\u0000\u0000\t\u0000\u0002\u0004"+
		"\u0006\b\n\f\u000e\u0010\u0000\u0001\u0001\u0000\u0004\u0005N\u0000\u0012"+
		"\u0001\u0000\u0000\u0000\u0002\u001b\u0001\u0000\u0000\u0000\u0004\u001e"+
		"\u0001\u0000\u0000\u0000\u00066\u0001\u0000\u0000\u0000\b8\u0001\u0000"+
		"\u0000\u0000\n:\u0001\u0000\u0000\u0000\f<\u0001\u0000\u0000\u0000\u000e"+
		"H\u0001\u0000\u0000\u0000\u0010M\u0001\u0000\u0000\u0000\u0012\u0016\u0003"+
		"\u0002\u0001\u0000\u0013\u0015\u0003\u0004\u0002\u0000\u0014\u0013\u0001"+
		"\u0000\u0000\u0000\u0015\u0018\u0001\u0000\u0000\u0000\u0016\u0014\u0001"+
		"\u0000\u0000\u0000\u0016\u0017\u0001\u0000\u0000\u0000\u0017\u0019\u0001"+
		"\u0000\u0000\u0000\u0018\u0016\u0001\u0000\u0000\u0000\u0019\u001a\u0005"+
		"\u0000\u0000\u0001\u001a\u0001\u0001\u0000\u0000\u0000\u001b\u001c\u0005"+
		"\t\u0000\u0000\u001c\u001d\u0005\u0001\u0000\u0000\u001d\u0003\u0001\u0000"+
		"\u0000\u0000\u001e\'\u0003\b\u0004\u0000\u001f$\u0003\u0006\u0003\u0000"+
		" !\u0005\u0002\u0000\u0000!#\u0003\u0006\u0003\u0000\" \u0001\u0000\u0000"+
		"\u0000#&\u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000\u0000$%\u0001\u0000"+
		"\u0000\u0000%(\u0001\u0000\u0000\u0000&$\u0001\u0000\u0000\u0000\'\u001f"+
		"\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000()\u0001\u0000\u0000"+
		"\u0000)2\u0003\n\u0005\u0000*/\u0003\f\u0006\u0000+,\u0005\u0003\u0000"+
		"\u0000,.\u0003\f\u0006\u0000-+\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000"+
		"\u0000/-\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u000003\u0001\u0000"+
		"\u0000\u00001/\u0001\u0000\u0000\u00002*\u0001\u0000\u0000\u000023\u0001"+
		"\u0000\u0000\u000034\u0001\u0000\u0000\u000045\u0005\u0001\u0000\u0000"+
		"5\u0005\u0001\u0000\u0000\u000067\u0005\t\u0000\u00007\u0007\u0001\u0000"+
		"\u0000\u000089\u0005\t\u0000\u00009\t\u0001\u0000\u0000\u0000:;\u0007"+
		"\u0000\u0000\u0000;\u000b\u0001\u0000\u0000\u0000<F\u0003\u000e\u0007"+
		"\u0000=>\u0005\u0002\u0000\u0000>C\u0003\u0010\b\u0000?@\u0005\u0002\u0000"+
		"\u0000@B\u0003\u0010\b\u0000A?\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000"+
		"\u0000CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DG\u0001\u0000"+
		"\u0000\u0000EC\u0001\u0000\u0000\u0000F=\u0001\u0000\u0000\u0000FG\u0001"+
		"\u0000\u0000\u0000G\r\u0001\u0000\u0000\u0000HI\u0005\t\u0000\u0000I\u000f"+
		"\u0001\u0000\u0000\u0000JN\u0005\t\u0000\u0000KL\u0005\u0006\u0000\u0000"+
		"LN\u0005\t\u0000\u0000MJ\u0001\u0000\u0000\u0000MK\u0001\u0000\u0000\u0000"+
		"N\u0011\u0001\u0000\u0000\u0000\b\u0016$\'/2CFM";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}