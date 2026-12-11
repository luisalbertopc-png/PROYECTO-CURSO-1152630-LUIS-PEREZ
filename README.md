<h1 align="center">🚌 COPETRAN · Sistema de venta de tiquetes</h1>

<p align="center">
  Aplicación de escritorio en <b>Java</b> para administrar rutas, buses y salidas de una empresa de transporte,
  vender tiquetes, manejar la caja y generar reportes.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/GUI-Swing-5382A1?style=for-the-badge&logo=java&logoColor=white" alt="Swing" />
  <img src="https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white" alt="NetBeans" />
  <img src="https://img.shields.io/badge/UFPS-Programaci%C3%B3n%20Orientada%20a%20Objetos-c8102e?style=for-the-badge" alt="UFPS POO" />
</p>

<p align="center">
  <img src="docs/inicio.png" width="620" alt="Pantalla de inicio" />
</p>

---

## ✨ Funcionalidades

| Módulo | Qué hace |
|---|---|
| 🏗️ **Creación** | Registrar buses, rutas, salidas y clientes |
| 🎫 **Venta** | Vender tiquetes sencillos o de **ida y vuelta** y consultar las **sillas disponibles** |
| ❌ **Cancelaciones** | Cancelar salidas programadas |
| 💰 **Caja** | Abrir caja con monto inicial y ver el reporte de caja |
| 📈 **Reportes** | Reporte de rutas y reporte de ventas por rango de fechas |
| 📋 **Listado de salidas** | Consultar las salidas de una fecha |

<p align="center">
  <img src="docs/venta.png" width="380" alt="Módulo de venta" />
</p>

---

## 🧱 Arquitectura

El proyecto separa la lógica de negocio de la interfaz gráfica en dos paquetes:

```
src/main/java
├── NEGOCIO/          → Modelo y reglas de negocio
│   ├── Empresa       (clase central: guarda buses, rutas, salidas, clientes, tiquetes)
│   ├── Persona
│   │   ├── Cliente
│   │   └── Usuario
│   ├── Bus  ── Asiento
│   ├── Ruta
│   ├── Salida
│   └── Tiquete
└── PRESENTACION/     → Ventanas Swing (JFrame)
    ├── FormEmpresa          (menú principal)
    ├── FormParametrizacion  (creación)
    ├── FormVenta
    ├── FormCancelaciones
    ├── FormCaja
    └── FormReporte
```

```mermaid
classDiagram
    Persona <|-- Cliente
    Persona <|-- Usuario
    Empresa "1" o-- "*" Bus : TreeSet
    Empresa "1" o-- "*" Ruta
    Empresa "1" o-- "*" Salida
    Empresa "1" o-- "*" Cliente
    Empresa "1" o-- "*" Usuario
    Empresa "1" o-- "*" Tiquete
    Salida --> Ruta
    Salida --> Bus
    Bus "1" *-- "*" Asiento
    Tiquete --> Cliente
    Tiquete --> Salida
    Tiquete --> Asiento
```

Conceptos de POO aplicados: **encapsulamiento**, **herencia** (`Cliente` y `Usuario` heredan de `Persona`), **composición** (`Bus` y sus `Asiento`), **interfaces** (`Bus implements Comparable<Bus>`) y colecciones (`ArrayList`, `TreeSet` y arreglos).

---

## ▶️ Cómo ejecutarlo

**Requisitos:** JDK 21 o superior y Maven.

```bash
git clone https://github.com/Luisp-Corzo/PROYECTO-ECOPETRAN.git
cd "PROYECTO-ECOPETRAN/PROYECTO SEMESTRE LUIS PEREZ 1152630"
mvn compile exec:java
```

O ábrelo directamente en **NetBeans** o **IntelliJ IDEA** como proyecto Maven y ejecuta `PRESENTACION.FormEmpresa`.

> Los datos se guardan en memoria mientras la aplicación está abierta.

---

## 👥 Autores

Proyecto del curso de **Programación Orientada a Objetos** — Ingeniería de Sistemas, Universidad Francisco de Paula Santander (UFPS), Cúcuta.

- **Luis Alberto Pérez Corzo** · [@Luisp-Corzo](https://github.com/Luisp-Corzo)
- **Jesús**
