#!/bin/bash

# Check if directory is provided
if [ -z "$2" ]; then
    echo "Usage: $0 <stopOnDeadend|allowDeadend|noDeadend> <directory>"
    exit 1
fi

directory=$2
termination=$1
datestamp=$(date +"%Y%m%d%H%M%S")
output_file="results_$datestamp.csv"
# Initialize the output CSV file only if the first line is not already the header
if [ ! -f "$output_file" ] || ! head -n 1 "$output_file" | grep -q "filename,attempt1,attempt2,attempt3,attempt4,attempt5,attempt6,attempt7,attempt8,attempt9,attempt10"; then
    echo "filename,attempt1,attempt2,attempt3,attempt4,attempt5,attempt6,attempt7,attempt8,attempt9,attempt10" > "$output_file"
    echo -e "\e[34mResults file created: $output_file\e[0m"
fi

# Create a directory called temp if it does not exist already
if [ ! -d "temp" ]; then
    mkdir temp
    echo -e "\e[34mDirectory 'temp' created.\e[0m"
fi

# Iterate over each .epg file in the directory
for file in "$directory"/*.epg; do
    if [ -f "$file" ]; then

        printf "\nTesting %s at $(date +"%H:%M")\n" "$(basename "$file")"

        # Check if the file is in done
        if grep -Fxq "$(basename "$file")" done.txt; then
            echo -e "\t\e[32mDone already!\e[0m"
            continue
        fi
        numbers=()
        skip=false
        for i in {1..10}; do
            if [ "$skip" = true ]; then
                numbers+=("N/A")
                continue
            # else 
            #     printf "\tAttempt %d\n" "$i"
            fi
            
            # Execute solver.sh and capture the output, saving it to a file
            output_file_temp="temp/$(basename "$file")_$i.txt"
            ./solver.sh --solver checkRobustness --robustness $termination --input "$file" > "$output_file_temp"

            # Get the last non-empty line from the output file
            last_line=$(awk 'NF {line=$0} END {print line}' "$output_file_temp")
            
            # Get the first word of the last non-empty line
            first_word=$(echo "$last_line" | awk '{print $1}')
            
            # Check if the first word is a number
            if [[ "$first_word" =~ ^[0-9]+$ ]]; then
                numbers+=("$first_word")
                printf "\tAttempt %d at $(date +"%H:%M"): %s\n" "$i" "$first_word"  
            else
                if [ "$skip" = false ]; then
                    printf "\e[33mAttempt failed for %s\e[0m\n" "$(basename "$file")"
                    printf "Output: %s\n" "$output"
                fi
                numbers+=("N/A")  # Use "N/A" if the first word is not a number
                skip=true
            fi
        done
        
        # Append the result to the CSV file
        echo "$(basename "$file"),$(IFS=,; echo "${numbers[*]}")" >> "$output_file"
        echo "$(basename "$file")" >> done.txt
    fi
done