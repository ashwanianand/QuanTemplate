# Energy Games Solver
[![pipeline status](https://gitlab.mpi-sws.org/ag_synthesis/energygamessolver/badges/main/pipeline.svg)](https://gitlab.mpi-sws.org/ag_synthesis/energygamessolver/-/commits/main) 
[![test status](https://gitlab.mpi-sws.org/ag_synthesis/energygamessolver/-/jobs/artifacts/main/raw/test_coverage.svg?job=test)](https://gitlab.mpi-sws.org/ag_synthesis/energygamessolver/-/commits/main)


## Building the project
If you would like to run the project run the following commands in the directory
```
./gradlew build
```
This command will compile the code and package it into a JAR file. The output is placed in ```build/libs/``` directory. To run the software, run the following command
```
java -jar build/libs/<JAR-file> inputfile.txt
```
The above command will be updated with the correct JAR file location.

## Downloading the binaries
You may directly download the binaries and run the application. [Click here](https://gitlab.mpi-sws.org/ag_synthesis/energygamessolver/-/jobs/artifacts/main/raw/output/app.zip?job=package) to download the binaries.

## Contributing
The source files are located in ```/app/src/main/java/com/energygamessolver```



### TODOs
- [x] Setup CI/CD pipeline
- [] Setup checkstyle (code commented out due to issues)
- [x] toString for the newly defined classes
- [x] Parser for energy games
- [x] Old solver for energy games
- [x] New solver for energy games
- [] Multi-energy games
- [] Energy parity games
- [] Script to run the tool
- [] Benchmarking the solvers