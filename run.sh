#!/usr/bin/env bash
# Compile and run one lab program:  ./run.sh 1  ...  ./run.sh 10
set -e
cd "$(dirname "$0")"

declare -A CLASSES=(
  [1]=MatrixAddition
  [2]=stack.StackDemo
  [3]=Details.StudentDemo
  [4]=shape.ShapeDemo
  [5]=resize.Main
  [6]=test.Main
  [7]=exception.DivisionDemo
  [8]=thread.ThreadDemo
  [9]=enumeration.DepartmentDemo
  [10]=marks.MarksDemo
)

N="${1:-1}"
if [ -z "${CLASSES[$N]}" ]; then
  echo "Usage: ./run.sh <1-10>"
  exit 1
fi

mkdir -p build
javac -d build $(find . -name "*.java")
java -cp build "${CLASSES[$N]}"
