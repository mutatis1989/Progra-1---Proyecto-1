# Generador de Nanogramas

Este programa es un generador de Nanogramas (también conocidos como Picross o Griddlers) desarrollado en Java. La aplicación lee un archivo de texto que representa un diseño de pixel art y, a partir de este, calcula y genera el rompecabezas de nanograma correspondiente.

El programa ofrece dos formatos de salida:
* **Formato ASCII:** Imprime el nanograma directamente en la terminal.
* **Formato SVG:** Genera un archivo de imagen vectorial (`.svg`) de alta calidad.

Adicionalmente, el usuario puede controlar si la solución del rompecabezas se muestra o se oculta.

---

## Funcionalidades y Argumentos

El comportamiento del programa se controla mediante los siguientes argumentos de línea de comandos.

#### Salida a la Consola
* **`-so`**: (Del inglés *Standard Output*). Imprime el resultado en la consola.

#### Generación de Archivo SVG
* **`-svg [ruta] [tamaño]`**: Crea un archivo SVG. Requiere dos parámetros adicionales:
    * `ruta`: El nombre y la ubicación del archivo a crear (ej: `output/rompecabezas.svg`).
    * `tamaño`: Un número que define el tamaño en píxeles de cada celda (ej: `20`).

#### Control de la Solución
* **`-v`**: (Visible). Muestra la solución del nanograma.
* **`-h`**: (Oculto, del inglés *Hidden*). Oculta la solución, mostrando la cuadrícula vacía.

---

## Requisitos de Software

Para compilar y ejecutar este proyecto, se requieren las siguientes herramientas.

* **Git:** Para descargar (clonar) el código fuente desde GitHub.
    * [**Descargar Git desde el sitio oficial**](https://git-scm.com/downloads)
* **Java Development Kit (JDK):** Versión 17 o superior.
    * Se recomienda la distribución **Eclipse Temurin** desde [**Adoptium**](https://adoptium.net/temurin/releases).
* **Editor de Código (Opcional):** Se puede utilizar cualquier editor, pero se recomienda **Visual Studio Code**.
    * [**Descargar Visual Studio Code**](https://code.visualstudio.com/download)

---

## Guía de Instalación y Ejecución

Siga estos pasos desde una terminal para poner en marcha el programa.

### Paso 1: Abrir una Terminal y Clonar el Proyecto

Primero, abra una terminal (Git Bash en Windows, o Terminal en Linux/macOS) y clone el repositorio. **Recuerde reemplazar la URL por la de este repositorio.**

```bash
# Clonar el repositorio
git clone [https://github.com/mutatis1989/Progra-1---Proyecto-1t](https://github.com/mutatis1989/Progra-1---Proyecto-1)

# Navegar a la carpeta del proyecto
cd repositorio
```

### Paso 2: Compilar y Empaquetar el Proyecto

Los siguientes comandos compilarán el código fuente y lo empaquetarán en un archivo `.jar` ejecutable. Son idénticos para Windows (Git Bash), Linux y macOS.

```bash
# 1. Compilar el código en la carpeta 'bin'
mkdir -p bin
javac -d bin --source-path src/main/java src/main/java/ucr/ci0112/nanogramas/Main.java

# 2. Empaquetar el código compilado en un archivo JAR
jar cfe Nanograma.jar ucr.ci0112.nanogramas.Main -C bin .
```

### Paso 3: Ejecutar el Programa

Una vez creado el archivo `Nanograma.jar`, puede ejecutarlo con los argumentos deseados.

```bash
# Ejemplo con salida a la consola (ASCII)
java -jar Nanograma.jar -so -v < tests/input000.txt

# Ejemplo generando un archivo SVG
java -jar Nanograma.jar -svg output/resultado.svg 20 -v < tests/input000.txt
```

## Casos de Prueba Incluidos

La carpeta /tests contiene los siguientes archivos de entrada, diseñados para validar el programa bajo diversas condiciones:

1. input_all_dots.txt

2. input_all_x.txt

3. input_checker.txt

4. input_gra.txt

5. input_med.txt

6. input_peq.txt

Para ejecutar el programa con cualquiera de estos casos, simplemente se debe cambiar el nombre del archivo en el comando. Por ejemplo:

Bash

# Probar el archivo input_check.txt
java -jar Nanograma.jar -svg output/checker.svg 15 -v < tests/input_checker.txt
---

## Créditos

* **Universidad:** Universidad de Costa Rica
* **Escuela:** Escuela de Ciencias de la Computación
* **Curso:** CI-0112 Programación 1
* **Estudiante:** Ignacio Cubero Hernández, Carné C5E611