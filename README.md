# 🖐 HandsControl

Control de la PC mediante gestos de mano usando cámara web y OpenCV.\
Proyecto experimental orientado a interacción humano--computadora sin
mouse ni teclado.

------------------------------------------------------------------------

## 🎯 Objetivo

Permitir que el usuario pueda:

-   Usar la computadora solo con las manos\
-   Interpretar movimientos captados por cámara\
-   Traducir gestos a acciones del sistema\
-   Base para accesibilidad y control touchless

------------------------------------------------------------------------

## 🧠 Concepto

El sistema captura video en tiempo real y servirá como base para:

-   Detección de manos\
-   Reconocimiento de dedos\
-   Mapeo a eventos:
    -   mover cursor\
    -   clicks\
    -   scroll\
    -   gestos personalizados

------------------------------------------------------------------------

## 🛠 Tecnologías

-   Java 17+\
-   OpenCV 4.13\
-   Maven\
-   Webcam

------------------------------------------------------------------------

## ⚙ Instalación

### 1. Requisitos

-   JDK 17 o superior\
-   OpenCV 4.13 instalado\
-   DLL configurada en:

-Djava.library.path=D:`\opencv`{=tex}`\build`{=tex}`\java`{=tex}`\x64`{=tex}

### 2. Dependencia local

mvn install:install-file -Dfile=opencv-4130.jar\
-DgroupId=opencv.local\
-DartifactId=opencv\
-Dversion=4.13.0\
-Dpackaging=jar

### 3. Ejecutar

mvn clean compile exec:java

------------------------------------------------------------------------

## 🚀 Estado actual

✔ Detección de cámara\
✔ Captura de frames\
✔ Visualización en tiempo real\
⬜ Detección de mano\
⬜ Mapeo a mouse\
⬜ Gestos avanzados

------------------------------------------------------------------------

## 📁 Estructura

handscontrol │── src/main/java │ └── com/ubora/handscontrol │ ├──
CameraView.java │ └── CameraTest.java │── pom.xml

------------------------------------------------------------------------

## 🧩 Próximos pasos

1.  Integrar detector de manos\
2.  Extraer landmarks\
3.  Convertir a:
    -   movimiento de cursor\
    -   click por gesto\
    -   control por distancia

------------------------------------------------------------------------

## 👤 Autor

**Ubora**

------------------------------------------------------------------------

## 📄 Licencia

MIT -- uso libre para aprendizaje y experimentación.
