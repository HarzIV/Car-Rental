#!/usr/bin/env bash
set -euo pipefail
project_dir=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
# Override CAR_RENTAL_TEST_CLASSPATH if dependencies are stored elsewhere.
dependency_path=${CAR_RENTAL_TEST_CLASSPATH:-"$HOME/.m2/repository/com/googlecode/lanterna/lanterna/3.1.3/lanterna-3.1.3.jar:$HOME/.m2/repository/com/google/code/gson/gson/2.13.2/gson-2.13.2.jar"}
test_dir=$(mktemp -d)
trap 'rm -rf -- "$test_dir"' EXIT
mkdir -p "$test_dir/classes"
mapfile -t sources < <(find "$project_dir/src" "$project_dir/test" -name '*.java' -print)
javac --release 17 -cp "$dependency_path" -d "$test_dir/classes" "${sources[@]}"
cd -- "$test_dir"
java -cp "$test_dir/classes:$dependency_path" carrental.controller.UIIntegrationTest
