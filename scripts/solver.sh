#!/bin/bash

if [ "$#" -ne 5 ]; then
    echo "Usage: $0 <energy|parity> <standardSolver|permissiveSolver|assertCorrectness|checkRobustness> <vertex limit> <energy/parity limit> <file-location>"
    exit 1
fi

MODE=$1
SOLVER=$2
VERTEX_LIMIT=$3
ENERGY_LIMIT=$4
FILE_LOCATION=$5

java -jar ../permissiveQuantitative/build/libs/permissiveQuantitative-all.jar "$MODE" "$SOLVER" "$VERTEX_LIMIT" "$ENERGY_LIMIT" "$FILE_LOCATION"