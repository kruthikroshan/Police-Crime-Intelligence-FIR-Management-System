#!/bin/bash
echo "Stopping all PCIFMS services..."
pkill -f "spring-boot:run" 2>/dev/null || true
pkill -f "pcifms" 2>/dev/null || true
echo "Done."
