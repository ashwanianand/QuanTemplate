grammar EpgGrammar;

epgFile: totalVertices=vertices edgesList+=outgoingEdgesFromVertex* EOF;

vertices: totalVerticesNumber=INT';';

outgoingEdgesFromVertex: source=vertex (priorities+=priority (':' priorities+=priority)*)? owner=ownerType (outgoingEdges+=edge (',' outgoingEdges+=edge)*)? ';';

priority: INT;

vertex: INT;

ownerType: 'MIN' | 'MAX';

edge: target=nextVertex (':' edgeWeights+=weight (':' edgeWeights+=weight)*)?;

nextVertex: INT;

weight: INT         # PositiveInt
      | '-'INT      # NegativeInt
      ;


WS      : [ \t\r\n]+ -> skip;

NEWLINE : [\r\n]+ -> skip;

INT     : [0-9]+ ;