

# 💳 Pasarela de Pago – Java

Aplicación de consola desarrollada en Java que simula un sistema de gestión de pagos mediante diferentes métodos de cobro: efectivo, tarjeta bancaria y transferencia bancaria.

El proyecto permite practicar conceptos fundamentales de programación, estructuras de control, manipulación de cadenas, operaciones matemáticas y validación de datos.

## 🚀 Funcionalidades

La aplicación dispone de tres modalidades de pago:

### 1. Pago en efectivo

- Introducción del importe de la factura.

- Introducción de la cantidad entregada por el cliente.

- Cálculo automático de la devolución.

- Desglose de la devolución en billetes y monedas de euros.

### 2. Pago con tarjeta bancaria

- Introducción del número de tarjeta.

- Eliminación de espacios, barras y guiones.

- Comprobación de la longitud del número de tarjeta (16 dígitos).

- Identificación orientativa de la tarjeta mediante su primer dígito.

- Comprobación matemática del número mediante el algoritmo de Luhn.

### 3. Transferencia bancaria

- Introducción del importe de la transferencia.

- Introducción del número de cuenta bancaria.

- Comprobación de la longitud del número de cuenta (20 dígitos).

- Cálculo de los dígitos de control mediante operaciones matemáticas.

- Verificación de los dígitos de control antes de mostrar la confirmación de la operación.

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Java

- **Entrada de datos:** Scanner

- **Estructuras de control:** switch, if / else

- **Bucles:** for

- **Manipulación de cadenas:** String, substring(), replace(), trim(), charAt()

- **Operaciones matemáticas:** divisiones, módulo y conversiones de tipos.

- **Validación:** comprobaciones de longitud y algoritmos de dígitos de control.

## 📋 Requisitos

- Java JDK 14 o superior.

- Terminal o entorno de desarrollo compatible con Java.

## ⚙️ Instalación y ejecución

Clona el repositorio:

```
git clone git@github.com:JLuis83/PasarelaPago27.git
```

Accede al directorio:

```
cd PasarelaPago27
```

Compila la aplicación desde el directorio que contiene la carpeta `org`:

```
javac -d out org/example/Main.java
```

Ejecuta la aplicación:

```
java -cp out org.example.Main
```

## 📸 Funcionamiento

Al iniciar la aplicación se muestra un menú principal con las tres modalidades de pago disponibles:

```
____________________Bienvenido App Pagos--------------------1-Pagar con Efectivo2-Pagar con Tarjeta3-Pagar con Transferencia BancariaElija una opción:
```

El usuario selecciona el método de pago y sigue las instrucciones mostradas por consola.

## 🎯 Objetivos de aprendizaje

Este proyecto tiene como objetivo poner en práctica los siguientes conocimientos:

- Desarrollo de aplicaciones de consola con Java.

- Gestión de entradas de usuario.

- Uso de estructuras condicionales y repetitivas.

- Manipulación y validación de cadenas de texto.

- Aplicación de algoritmos matemáticos.

- Gestión de operaciones monetarias.

- Implementación de validaciones de datos bancarios.

## ⚠️ Limitaciones

Este proyecto es una práctica educativa de programación.

No realiza transacciones bancarias reales, no se conecta con entidades financieras y no procesa pagos mediante proveedores externos.

Las validaciones implementadas son ejercicios de programación y no deben utilizarse para verificar tarjetas o cuentas bancarias en entornos
