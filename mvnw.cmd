@echo off
rem ----------------------------------------------------------------------------
rem Maven Wrapper (Windows)
rem ----------------------------------------------------------------------------
setlocal
set PRG=%~f0
set PRGDIR=%~dp0
set BASEDIR=%PRGDIR%..

set CLASSPATH=%BASEDIR%\.mvn\wrapper\maven-wrapper.jar

if not exist "%CLASSPATH%" (
  echo maven-wrapper.jar not found in .mvn\wrapper\. Please download it:
  echo PowerShell example:
  echo   Invoke-WebRequest -OutFile .\.mvn\wrapper\maven-wrapper.jar https://repo1.maven.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar
  echo or run 'mvn -N io.takari:maven:wrapper' if you have Maven installed.
  exit /b 1
)

if defined JAVA_HOME (
  set JAVA_CMD=%JAVA_HOME%\bin\java
) else (
  set JAVA_CMD=java
)

"%JAVA_CMD%" -classpath "%CLASSPATH%" org.apache.maven.wrapper.MavenWrapperMain %*
