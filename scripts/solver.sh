#!/bin/bash

# Function to display usage
usage() {
    echo "Usage: $0 [--game <energy|parity>] [--solver <standardSolver|permissiveSolver|assertCorrectness|checkRobustness>] [--robustness <stopOnDeadend|allowDeadend|noDeadend>] [--vertexLimit <limit>] [--weightLimit <limit>] --input <file-location>"
    exit 1
}

# Parse arguments
while [[ "$#" -gt 0 ]]; do
    case $1 in
        --game) MODE="$2"; shift ;;
        --solver) SOLVER="$2"; shift ;;
        --robustness) ROBUSTNESS="$2"; shift ;;
        --vertexLimit) VERTEX_LIMIT="$2"; shift ;;
        --weightLimit) WEIGHT_LIMIT="$2"; shift ;;
        --input) FILE_LOCATION="$2"; shift ;;
        *) usage ;;
    esac
    shift
done

# Check mandatory arguments
if [ -z "$FILE_LOCATION" ]; then
    usage
fi

# Construct the java command
CMD="java -jar ../permissiveQuantitative/build/libs/permissiveQuantitative-all.jar --input \"$FILE_LOCATION\""

# Add optional arguments if they are set
[ -n "$MODE" ] && CMD="$CMD --game \"$MODE\""
[ -n "$SOLVER" ] && CMD="$CMD --solver \"$SOLVER\""
[ -n "$ROBUSTNESS" ] && CMD="$CMD --robustness \"$ROBUSTNESS\""
[ -n "$VERTEX_LIMIT" ] && CMD="$CMD --vertexLimit \"$VERTEX_LIMIT\""
[ -n "$WEIGHT_LIMIT" ] && CMD="$CMD --weightLimit \"$WEIGHT_LIMIT\""

# Execute the command
eval $CMD