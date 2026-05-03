# 🌿 Sistema de Detección de Bordes en Imágenes Satelitales Agrícolas

> Taller – Estructura de Datos II | Segundo Corte  
> Universidad del Magdalena · 2026-1

---

## 📋 Descripción

Sistema que procesa imágenes satelitales de zonas agrícolas del municipio de **Aracataca, Magdalena (Colombia)** para identificar bordes entre áreas cultivadas y no cultivadas. El objetivo es apoyar la actualización de mapas de uso de suelo y optimizar la gestión del riego, ejecutándose con recursos computacionales y energéticos limitados (centros rurales con energía solar).

Un píxel se considera borde si cumple el siguiente criterio:

```
|I(i,j) − μ_k×k(i,j)| > T · σ_k×k(i,j)
```

donde `μ` es el promedio local y `σ` la desviación estándar dentro de una ventana `k×k`.

---

## ⚙️ Solución y Complejidad

El algoritmo opera en **O(n²)** usando dos tablas de **sumas acumuladas (prefix sums)**:

- Una sobre los valores de intensidad.
- Una sobre los valores al cuadrado.

Esto permite calcular la media y la desviación estándar de cualquier ventana `k×k` en tiempo **O(1)**, sin importar el tamaño de la ventana elegida.

---

## 🗂️ Estructura del Proyecto

```
├── Main.java               # Punto de entrada. Lee K por consola y ejecuta la detección.
├── Matriz.java             # Imagen de prueba (matriz 15×15).
└── DetectorDeBordes.java   # Lógica del negocio: sumas acumladas, detector de bordes.
```

---

## 🚀 Cómo ejecutar

**Requisitos:** Java 8 o superior.

```bash
# Compilar
javac Main.java Matriz.java DetectorDeBordes.java

# Ejecutar
java Main
```

Al ejecutarse, el programa solicita el valor de **K** (tamaño de ventana): debe ser un número **impar ≥ 3** y menor que el tamaño de la imagen.

**Parámetros:**
| Parámetro | Valor | Descripción |
|-----------|-------|-------------|
| `K` | Ingresado por consola (impar ≥ 3) | Tamaño de la ventana local |
| `T` | `1.5` (personalizable) | Umbral de sensibilidad |
| `N` | `15` | Dimensión de la imagen de prueba |

---

## 📊 Resultado esperado

El mapa de bordes se imprime en consola usando:
- **▮** → Píxel de borde detectado
- **▯** → Píxel sin borde

> Con `K=3` y `T=0.5`, el detector identifica las transiciones entre el fondo (10) y el anillo exterior (220).

---

## 👨‍💻 Integrantes

| Nombre | Código |
|--------|--------|
| Samuel David Dau Fernández | 2025114052 |
| Santiago Duica Plata | 2025114005 |
| Gustavo Daniel Olivos Rodríguez | 2025114009 |
---

## 🏫 Información Académica

| | |
|--|--|
| **Universidad** | Universidad del Magdalena |
| **Programa** | Ingeniería de Sistemas |
| **Asignatura** | Estructura de Datos II |
| **Grupo** | 5 |
| **Docente** | Nallig Eduardo Leal Narvaez |

---

## 📌 Notas adicionales

- La eficiencia del algoritmo O(n²) es clave para su viabilidad en entornos con energía limitada.
- Ajustar `T` o `K` modifica la sensibilidad del detector: valores más bajos de `T` detectan más bordes.
- El resultado de aprendizaje abordado es el **SO2 de ABET**, relacionando decisiones de ingeniería con impacto social y ambiental.
