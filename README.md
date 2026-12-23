Sistema de Control Térmico IoT

1. Descripción del proyecto

Este proyecto consiste en un sistema de control térmico basado en Internet de las Cosas (IoT), que permite monitorear la temperatura mediante un sensor simulado en Arduino y controlar el encendido y apagado de un ventilador desde una aplicación móvil.

El sistema está compuesto por un circuito Arduino simulado en SimulIDE, un backend desarrollado con Java y Spring Boot, y una aplicación móvil desarrollada con React Native y Expo.

2. Tecnologías utilizadas

Arduino: lectura del sensor y control del ventilador.

SimulIDE: simulación del circuito electrónico.

com0com: comunicación mediante puertos seriales virtuales.

Java 21: lenguaje utilizado para el backend.

Spring Boot: desarrollo de la API REST.

jSerialComm: comunicación serial entre Java y Arduino.

React Native: desarrollo de la aplicación móvil.

Expo: ejecución de la aplicación móvil.

Maven: gestión de dependencias del backend.

3. Estructura del proyecto

backend/: contiene el código fuente del servidor Spring Boot.

firmware_iot/: contiene el código Arduino y el archivo HEX para SimulIDE.

app_movil/: contiene el código fuente de la aplicación móvil.

4. Requisitos previos

Para ejecutar el proyecto se necesita:

Java JDK 21.

Node.js y npm.

SimulIDE 1.1.0.

com0com.

Expo Go instalado en un dispositivo móvil.

Conexión a la misma red Wi-Fi entre la computadora y el celular.

5. Configuración y ejecución

5.1. Configurar la comunicación serial

Instalar y configurar com0com.

Crear un par de puertos seriales virtuales.

Configurar COM4 para SimulIDE y COM6 para Spring Boot, o adaptar los puertos según la configuración del equipo.

Configurar la comunicación a 9600 baudios.

5.2. Ejecutar Arduino en SimulIDE

Abrir SimulIDE.

Cargar el circuito del proyecto.

Cargar el archivo firmware_iot.ino.hex en el Arduino.

Configurar el puerto serial correspondiente.

Iniciar la simulación.

5.3. Ejecutar el backend

Abrir una terminal dentro de la carpeta backend.

Configurar Java 21 como versión activa.

Ejecutar:

.\mvnw.cmd spring-boot:run

El servidor estará disponible en:

http://localhost:8080

5.4. Configurar y ejecutar la aplicación móvil

Abrir una terminal dentro de app_movil.

Instalar las dependencias:

npm install

Abrir el archivo App.js.

Modificar la dirección IP de la API para colocar la dirección IPv4 de la computadora donde se ejecuta Spring Boot.

Ejecutar:

npx expo start --lan

Escanear el código QR con Expo Go.

Importante: el celular y la computadora deben estar conectados a la misma red Wi-Fi.

6. Funcionamiento

El sistema permite:

Visualizar la temperatura recibida desde Arduino.

Actualizar la temperatura en la aplicación móvil.

Encender el ventilador desde la aplicación.

Apagar el ventilador desde la aplicación.

Recibir una alerta cuando la temperatura supera los 35 °C.

7. Consideraciones

Los puertos COM pueden variar según la computadora y deben configurarse correctamente.

La dirección IP configurada en App.js debe corresponder a la computadora donde se ejecuta el backend.

El backend, SimulIDE y Expo deben estar ejecutándose para que el sistema funcione correctamente.

No se debe utilizar localhost como dirección del backend en el celular; se debe utilizar la IPv4 de la computadora.