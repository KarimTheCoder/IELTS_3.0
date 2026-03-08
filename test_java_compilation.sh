#!/bin/bash
# Verify the code modifications syntax directly because jitpack.io failures prevent gradle execution
find app/src/main/java -name "*.java" > sources.txt
javac -d out_classes @sources.txt 2> compile_errors.txt
cat compile_errors.txt
