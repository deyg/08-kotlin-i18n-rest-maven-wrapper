@ECHO OFF
SETLOCAL
SET BASE_DIR=%~dp0
SET WRAPPER_JAR=%BASE_DIR%\.mvn\wrapper\maven-wrapper.jar
SET WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar

IF NOT EXIST "%WRAPPER_JAR%" (
    ECHO Downloading Maven Wrapper jar from %WRAPPER_URL%
    POWERSHELL -Command "New-Item -ItemType Directory -Force -Path '%BASE_DIR%\.mvn\wrapper' > $null"
    POWERSHELL -Command "Invoke-WebRequest -UseBasicParsing -Uri '%WRAPPER_URL%' -OutFile '%WRAPPER_JAR%'"
    IF %ERRORLEVEL% NEQ 0 (
        ECHO Failed to download maven-wrapper.jar
        EXIT /B 1
    )
)

IF DEFINED JAVA_HOME (
    SET JAVA_EXE=%JAVA_HOME%\bin\java.exe
) ELSE (
    SET JAVA_EXE=java.exe
)

"%JAVA_EXE%" -Dmaven.multiModuleProjectDirectory="%BASE_DIR%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
