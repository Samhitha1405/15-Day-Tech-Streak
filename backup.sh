#!/bin/bash
set -euo pipefail

SOURCE="$HOME/linux-practice"
DEST="$HOME/backups"
if [[ ! -d "$SOURCE" ]]; then
	echo "Error: Source directory does not exist."
	exit 1
fi

mkdir -p "$DEST"

TIMESTAMP=$(date +"%Y-%m-%d_%H-%M-%S")

tar -czf "$DEST/linux-practice-$TIMESTAMP.tar.gz" \
	-C "$HOME" linux-practice

echo "Backup completed successfully!"
echo "Backup location: $DEST"

