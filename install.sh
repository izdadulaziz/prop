#!/usr/bin/env bash
set -e

BINARY_OUT="target/prop"
INSTALL_PATH="/usr/local/bin/prop"

if [ ! -f "$BINARY_OUT" ]; then
    echo "Error: Binary not found at $BINARY_OUT. Run ./compile.sh first."
    exit 1
fi

echo "Installing binary to $INSTALL_PATH..."
sudo cp "$BINARY_OUT" "$INSTALL_PATH"
sudo chmod +x "$INSTALL_PATH"

echo "Installation complete! Run 'prop --help' to verify."
