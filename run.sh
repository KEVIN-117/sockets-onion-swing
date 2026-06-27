#!/bin/bash

# build a welcome banner

echo "===================================="
echo "      Welcome to the Sockets App     "
echo "===================================="

# Start server in background
java -cp "common/src:server/src" bootstrap.MainServer &

# Start client in foreground
java -cp "common/src:client/src" bootstrap.MainClient
