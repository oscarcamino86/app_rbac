@ECHO OFF
setlocal

set WRAPPER_JAR="%~dp0\.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

set JAVA_EXE=java

%JAVA_EXE% -classpath %WRAPPER_JAR% %WRAPPER_LAUNCHER% %*
