1. Compilar tu código
    javac SftpControlApp.java
2. Crear un JAR ejecutable:
    Crea un archivo manifest.txt con este contenido:
        Main-Class: SftpControlApp
    Empaqueta tu programa:
        jar cfm SftpControlApp.jar manifest.txt *.class
    Ahora puedes ejecutar tu app con:
        java -jar SftpControlApp.jar

generar instalador .exe
jpackage --input . --name SftpControlApp --main-jar SftpControlApp.jar --main-class SftpControlApp --type msi
jpackage --input . --name SftpControlApp --main-jar SftpControlApp.jar --main-class SftpControlApp --type msi --icon icon.ico --win-shortcut --win-menu

Tambien podemos usar uno que se llama launch4j


Para "instalar" openssh desde powershell
Add-WindowsCapability -Online -Name OpenSSH.Server~~~~0.0.1.0
Start-Service sshd
Stop-Service sshd
para saber el estatus: Get-Service sshd

a mi no me funcionaba conectarme desde el celular, asi que agrege una nueva regla en el firewall
New-NetFirewallRule -Name "OpenSSH" -DisplayName "OpenSSH" -Enabled True -Direction Inbound -Protocol TCP -Action Allow -LocalPort 22
cambio-- eliminar renglon
