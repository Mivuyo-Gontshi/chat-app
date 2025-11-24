#!/usr/bin/env bash
# ----------------------------------------------------------------------------
# Maven Wrapper
# ----------------------------------------------------------------------------
set -e
PRG="$0"
while [ -h "$PRG" ] ; do
  ls=`ls -ld "$PRG"`
  link=`expr "$ls" : '.*-> \(.*\)$'`
  if expr "$link" : '/.*' > /dev/null; then
    PRG="$link"
  else
    PRG=`dirname "$PRG"`"/$link"
  fi
done
PRGDIR=`dirname "$PRG"`
BASEDIR=`cd "$PRGDIR"/.. >/dev/null; pwd`

CLASSPATH="$BASEDIR/.mvn/wrapper/maven-wrapper.jar"

if [ ! -f "$CLASSPATH" ]; then
  echo "maven-wrapper.jar not found in .mvn/wrapper/. Please download it:
  Invoke-WebRequest -OutFile ./.mvn/wrapper/maven-wrapper.jar https://repo1.maven.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar
  or run 'mvn -N io.takari:maven:wrapper' if you have Maven installed." >&2
  exit 1
fi

JAVA_CMD=${JAVA_HOME:+$JAVA_HOME/bin/java}
if [ -z "$JAVA_CMD" ]; then
  JAVA_CMD=java
fi

exec "$JAVA_CMD" -classpath "$CLASSPATH" org.apache.maven.wrapper.MavenWrapperMain "$@"
