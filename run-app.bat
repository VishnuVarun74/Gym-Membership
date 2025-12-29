@echo off
echo Starting Spring Boot Gym Management Application...
echo.
echo Prerequisites:
echo 1. MySQL server running on localhost:3306
echo 2. Database 'appdb' created
echo 3. User 'root' with password 'examly'
echo.
cd springapp
mvnw.cmd spring-boot:run