#!/bin/sh
MAVEN_VERSION="3.9.6"
MAVEN_DIR="$(dirname "$0")/.mvn/apache-maven-$MAVEN_VERSION"
MAVEN_ZIP="$(dirname "$0")/.mvn/maven.zip"

if [ ! -d "$MAVEN_DIR" ]; then
    echo "[INFO] Apache Maven not found. Downloading version $MAVEN_VERSION..."
    mkdir -p "$(dirname "$0")/.mvn"
    curl -sfL "https://archive.apache.org/dist/maven/maven-3/$MAVEN_VERSION/binaries/apache-maven-$MAVEN_VERSION-bin.zip" -o "$MAVEN_ZIP"
    echo "[INFO] Extracting Maven..."
    unzip -q "$MAVEN_ZIP" -d "$(dirname "$0")/.mvn"
    rm -f "$MAVEN_ZIP"
fi

"$MAVEN_DIR/bin/mvn" "$@"
