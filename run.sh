#!/usr/bin/env bash
set -euo pipefail
project_dir=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
cd -- "$project_dir"

# Maven and VS Code's Java extension normally populate this dependency cache.
dependency_path=${CAR_RENTAL_CLASSPATH:-"$HOME/.m2/repository/com/googlecode/lanterna/lanterna/3.1.3/lanterna-3.1.3.jar:$HOME/.m2/repository/com/google/code/gson/gson/2.13.2/gson-2.13.2.jar"}
IFS=: read -r -a dependencies <<< "$dependency_path"
for dependency in "${dependencies[@]}"; do
    if [[ ! -f "$dependency" ]]; then
        printf 'Missing Java dependency: %s\nImport pom.xml with Maven or set CAR_RENTAL_CLASSPATH to your Lanterna and Gson JARs.\n' "$dependency" >&2
        exit 1
    fi
done

mkdir -p target/run-classes
mapfile -t sources < <(find src -name '*.java' -print)
javac --release 17 -cp "$dependency_path" -d target/run-classes "${sources[@]}"
exec java -cp "target/run-classes:$dependency_path" carrental.Main "$@"
