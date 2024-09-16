grammar EpgGrammar;

epgFile: fileType totalVertices=vertices edgesFromVertexList+=edgesFromVertex* EOF;

// The first line contains information about the dimention of the weights on the edges
// It also contains the type of the weight function. E for Energy and P for Parity.
// EPP would represent that the first coordinate is Energy, the second is Parity and the third is Parity.
// We also allow for empty file type, and the graph obtained will have no labels.
fileType: 'E:' noOfEnergy=INT ',' 'P:'noOfParity=INT ';';

// The second line contains the total number of vertices in the graph
vertices: totalVerticesNumber=INT';';

// The subsequent lines contain the edges of the graph.
// For every vertex, there is a line that contains
// the vertex number, the owner type (MIN or MAX) and the outgoing edges.
edgesFromVertex: source=vertex owner=ownerType (outgoingEdges+=edge (',' outgoingEdges+=edge)*)? ';';

// A vertex is just an integer
vertex: INT;

// The owner type is either MIN or MAX
ownerType: 'MIN' | 'MAX';

// An edge is a target vertex and a list of weights
edge: target=nextVertex (':' edgeWeights+=weight)*;

// The next vertex is just an integer
nextVertex: INT;

// A weight is either a positive integer or a negative integer
weight: INT         # PositiveInt
      | '-'INT      # NegativeInt
      ;


WS      : [ \t\r\n]+ -> skip;

NEWLINE : [\r\n]+ -> skip;

INT     : [0-9]+ ;