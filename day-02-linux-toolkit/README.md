# Linux Toolkit

A beginner-friendly collection of Bash scripts built while learning Linux and Command Line fundamentals.

## Project Scripts

### 1. Backup Script

- Creates compressesd backupd using tar.
- Generates timestamp-based backup filenames.
- Checks whether the source directory exists.

### 2. Log Analyzer

- Counts total log entries.
- Identifies ERROR, WARNING, and INFO messages.
- Validates whether the log file exists.

### 3. System Health Monitor

- Displays username and hostname.
- Reports disk usage.
- Reports memory usage.
- Displays system uptime.

## Technologies Used

- Linux (Ubuntu 24.04)
- Bash Shell Scripting
- Git and GitHub

## How to Run

Clone the repository and navigate into it.

```bash

chmod +x backup.sh log_analyzer.sh system_monitor.sh
./backup.sh
./log_analyzer.sh
./system_monitor.sh

Save using `Ctrl + O`, `Enter`, `Ctrl + X`.
Then run:
```bash
cat README.md
