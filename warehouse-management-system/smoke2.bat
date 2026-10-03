@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-22"
set "PATH=%JAVA_HOME%\bin;%PATH%"
cd /d E:\warehouse-management-system\warehouse-management-system
echo ==== TEST A: prod, no env vars ====
set SPRING_PROFILES_ACTIVE=prod
java -jar target\warehouse-management-system-0.0.1-SNAPSHOT.jar --server.port=18081 2>&1 | findstr /C:"Missing required" /C:"env:" /C:"for profile"
echo ==== TEST C: prod, DB+CORS set, JWT_SECRET unset ====
set "DB_URL=jdbc:mysql://127.0.0.1:1/nope"
set "DB_USERNAME=u"
set "DB_PASSWORD=p"
set "CORS_ALLOWED_ORIGINS=https://app.example.com"
set "JWT_SECRET="
java -jar target\warehouse-management-system-0.0.1-SNAPSHOT.jar --server.port=18081 2>&1 | findstr /C:"Missing required" /C:"env:" /C:"for profile"
echo ==== TEST D: prod, all set -> should pass validation, fail on DB ====
set "JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970"
java -jar target\warehouse-management-system-0.0.1-SNAPSHOT.jar --server.port=18081 2>&1 | findstr /C:"Missing required" /C:"Started Warehouse" /C:"Communications link" /C:"Unknown database" /C:"Access denied"
echo ==== TEST E: dev, no env vars -> config resolves from dev profile ====
set SPRING_PROFILES_ACTIVE=dev
set DB_URL=
set DB_USERNAME=
set DB_PASSWORD=
set JWT_SECRET=
set CORS_ALLOWED_ORIGINS=
java -jar target\warehouse-management-system-0.0.1-SNAPSHOT.jar --server.port=18081 2>&1 | findstr /C:"Missing required" /C:"Started Warehouse" /C:"Communications link" /C:"Unknown database" /C:"Access denied" /C:"Connection refused"
echo TESTS_DONE
