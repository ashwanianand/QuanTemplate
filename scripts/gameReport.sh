#!/bin/bash

# Check if directory is provided
if [ -z "$1" ]; then
    echo "Usage: $0 <directory>"
    exit 1
fi

directory=$1
output_file="graphInformation.csv"
check_file="check.txt"

# Initialize the output CSV file
echo "filename,vertices,edges,maxWeight" > "$output_file"

# Iterate over each .epg file in the directory
for file in "$directory"/*.epg; do
    if [ -f "$file" ]; then
        printf "\nTesting %s\n" "$(basename "$file")"
        numbers=()
        vertices=0
        edges=0
        maxWeight=0

        # Execute solver.sh and capture the output
        output=$(./solver.sh energy getReport 500000000 300000000 "$file")
        
        # Extract vertices, edges, and maxWeight from the output
        vertices=$(echo "$output" | grep "vertices" | awk '{print $2}')
        edges=$(echo "$output" | grep "edges" | awk '{print $2}')
        maxWeight=$(echo "$output" | grep "maxWeight" | awk '{print $2}')

        # Check if vertices * maxWeight exceeds the threshold
        if (( vertices * maxWeight > 2147483646 )); then
            # Create the filtered directory if it doesn't exist
            filtered_directory="$directory/filtered"
            mkdir -p "$filtered_directory"
            
            # Move the file to the filtered directory
            mv "$file" "$filtered_directory/"
            break
        fi

        # Append the result to the CSV file
        echo "$(basename "$file"),$vertices,$edges,$maxWeight" >> "$output_file"
    fi
done