@echo off
echo ==========================================
echo  1. Compilando auth-usuario-service (9091)
echo ==========================================
cd auth-usuario-service
call mvnw.cmd clean package -DskipTests
cd ..

echo ==========================================
echo  2. Compilando academico-service (9092)
echo ==========================================
cd academico-service
call mvnw.cmd clean package -DskipTests
cd ..

echo ==========================================
echo  3. Compilando producto-service (9093)
echo ==========================================
cd producto-service
call mvnw.cmd clean package -DskipTests
cd ..

echo ==========================================
echo  COMPILACION DE LOS 3 MICROSERVICIOS LISTA
echo ==========================================
pause