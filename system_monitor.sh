#!/bin/bash

set -euo pipefail

echo "================================="
echo "	SYSTEM HEALTH REPORT"
echo "================================="

echo "Username: $(whoami)"
echo "Hostname: $(hostname)"
echo "Date: $(date)"

echo ""
echo "-----DISK USAGE-----"
df -h /

echo ""
echo "-----MEMORY USAGE-----"
free -h

echo ""
echo "-----SYSTEM UPTIME-----"
uptime -p

echo ""
echo "System report generated successfully!"
