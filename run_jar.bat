@echo off
cd /d "d:\Programming_College\Sem-4\Game Engine In Java"
echo Running JAR file...
if not exist target\jade-engine-1.0.0-jar-with-dependencies.jar (
  echo Build artifact missing. Running build first...
  call build.cmd
)
java -jar target\jade-engine-1.0.0-jar-with-dependencies.jar
echo Exit code: %ERRORLEVEL%
pause
