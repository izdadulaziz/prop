#!/usr/bin/env bash
set -e

JAR_FILE="target/prop-1.0.jar"
BINARY_OUT="target/prop"

if ! command -v native-image >/dev/null 2>&1; then
    echo "Error: 'native-image' command not found in PATH."
    exit 1
fi

echo "[1/2] Compiling project with Maven..."
mvn clean compile package

echo "[2/2] Building native binary with GraalVM..."
native-image \
    --no-fallback \
    -J-Xmx1536m \
    -jar "$JAR_FILE" \
    "$BINARY_OUT"

echo "Build complete! Binary created at $BINARY_OUT"
