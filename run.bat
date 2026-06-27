@echo off

@REM build a welcome banner
echo ============================================
echo          Sockets Onion Swing
echo ============================================

@REM  Start server in background
start java -cp "common\src;server\src" bootstrap.MainServer

@REM  Start client in background
start java -cp "common\src;client\src" bootstrap.MainClient