#!/bin/bash
set -euo pipefail
LOG_FILE="$HOME/linux-toolkit/sample.log"

if [[ ! -f "$LOG_FILE" ]]; then
	echo "Error: Log file is not found."
	exit 1
fi

TOTAL=$(wc -l < "$LOG_FILE")
ERRORS=$(grep -c "ERROR" "$LOG_FILE" || true)
WARNINGS=$(grep -c "WARNING" "$LOG_FILE" || true)
INFO=$(grep -c "INFO" "$LOG_FILE" || true)
echo "===== LOG ANALYSIS REPORT ====="
echo "Total log entries : $TOTAL"
echo "ERROR entries: $ERRORS"
echo "WARNING entries: $WARNINGS"
echo "INFO entries: $INFO"
echo "==============================="
