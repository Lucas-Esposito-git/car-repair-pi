@echo off
cd /d %~dp0
echo Iniciando interface Swing do Car Repair...
set JAVA_HOME=C:\Program Files\Java\jdk-21.0.10
set PATH=%JAVA_HOME%\bin;%PATH%
call mvn -Dexec.mainClass=com.mycompany.car.repair.pi.view.SwingLauncher -Dexec.classpathScope=runtime process-classes org.codehaus.mojo:exec-maven-plugin:3.5.1:exec
pause
