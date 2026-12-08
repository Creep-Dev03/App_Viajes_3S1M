```markdown
# App_Viajes_3S1M — Sistema de Gestión de Viajes en Consola

Aplicación de consola desarrollada en **Java (JDK 21+)** bajo el paradigma de **Programación Orientada a Objetos (POO)** que simula el núcleo operativo de una plataforma de transporte privado. El proyecto integra estructuras de datos lineales y no lineales junto con una implementación manual del **algoritmo de Dijkstra** para el cálculo de rutas óptimas, asignación equitativa de conductores y control de historiales.

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Paradigma](https://img.shields.io/badge/Paradigma-POO%20%7C%20Capas-007396?style=flat)
![Estructuras](https://img.shields.io/badge/Estructuras-Grafos%20%7C%20Colas%20%7C%20Pilas-2EA44F?style=flat)
![Dependencias](https://img.shields.io/badge/Dependencias-Ninguna%20(Java%20SE)-success?style=flat)

---

## Estructuras de Datos y Algoritmos Implementados

| Estructura / Algoritmo | Implementación en Java | Aplicación en el Sistema | Complejidad / Política |
| :--- | :--- | :--- | :--- |
| **Grafo Ponderado No Dirigido** | `HashMap<String, Ubicacion>` + `HashMap<String, HashMap<String, Double>>` | Modelado de la red vial de la ciudad (nodos y calles bidireccionales con distancia en km). | Búsqueda de nodos y vecinos en $O(1)$ promedio |
| **Algoritmo de Dijkstra** | Implementación manual (`DijkstraEngine`) con mapas de distancias, predecesores y `HashSet` | Cálculo de la ruta de menor distancia entre origen y destino, detectando nodos aislados. | Voraz (*Greedy*) con relajación de aristas |
| **Cola de Turnos** | `Queue<Conductor>` (`LinkedList`) | Asignación justa de conductores disponibles mediante `.offer()` y `.poll()`. | **FIFO** (*First-In, First-Out*) |
| **Pila de Historial y Auditoría** | `Stack<Viaje>` y `Stack<String>` | Consulta de viajes de usuarios/conductores y bitácora de eventos del más reciente al más antiguo. | **LIFO** (*Last-In, First-Out*) |
| **Listas Dinámicas** | `ArrayList<T>` | Almacenamiento general de usuarios, catálogo total de conductores y registro histórico de viajes. | Acceso por índice $O(1)$ |

---

## Arquitectura del Proyecto

El código fuente está organizado en **16 clases** distribuidas en **5 paquetes** bajo el principio de responsabilidad única e inyección de dependencias desde `Main`:

```text
App_Viajes_3S1M/
└── src/
    ├── Main.java                      # Punto de entrada e inyección de dependencias
    ├── model/                         # Entidades del dominio, herencia y enumeraciones
    │   ├── Persona.java               # Clase base abstracta (id, nombre, teléfono)
    │   ├── Usuario.java               # Extiende de Persona (+ correo)
    │   ├── Conductor.java             # Extiende de Persona (+ vehículo, placas, estado)
    │   ├── Ubicacion.java             # Vértice del grafo urbano
    │   ├── Viaje.java                 # Registro integral de traslado, ruta y costo
    │   ├── EstadoConductor.java       # Enum: DISPONIBLE, OCUPADO, DESCONECTADO
    │   └── EstadoViaje.java           # Enum: SOLICITADO, ASIGNADO, EN_CURSO, COMPLETADO, CANCELADO
    ├── graph/                         # Red vial y motor de camino mínimo
    │   ├── GrafoCiudad.java           # Grafo ponderado no dirigido mediante tablas hash
    │   ├── DijkstraEngine.java        # Cálculo manual de ruta óptima y reconstrucción
    │   └── ResultadoRuta.java         # DTO con lista de ubicaciones, distancia y validez
    ├── service/                       # Reglas de negocio y estructuras lineales
    │   ├── UsuarioService.java        # Gestión CRUD de pasajeros (ArrayList)
    │   ├── ConductorService.java      # Padrón general + cola FIFO de turnos (Queue)
    │   ├── ViajeService.java          # Solicitudes, tarifas, cierres e historial LIFO (Stack)
    │   └── AuditoriaService.java      # Bitácora cronológica inversa de operaciones (Stack)
    ├── util/                          # Herramientas de soporte y precarga
    │   ├── DataSeeder.java            # Escenario inicial (7 nodos, 11 calles, usuarios y choferes)
    │   └── InputValidator.java        # Lectura segura desde consola con manejo de excepciones
    └── ui/                            # Interfaz de usuario
        └── MenuConsola.java           # Menú interactivo de 10 opciones y captura de errores

```

---

## Funcionalidades Principales

1. **Administración de Usuarios:** Alta, búsqueda por ID, modificación de datos y listado general.
2. **Administración de Conductores:** Registro de vehículos, conexión/desconexión controlada de jornada e ingreso ordenado a la cola FIFO.
3. **Administración Dinámica del Mapa:** Visualización de adyacencias en modo texto, creación de nuevas ubicaciones y conexión bidireccional de rutas ponderadas.
4. **Solicitud Inteligente de Viajes:** Validación de disponibilidad, cálculo de ruta más corta con Dijkstra, asignación automática del siguiente conductor en turno y cálculo de tarifa (`Tarifa Base + Distancia × Costo/km`).
5. **Gestión del Ciclo de Vida del Viaje:** Consulta de viajes activos, finalización (liberando y reencolando al conductor) y cancelación controlada.
6. **Historiales LIFO y Auditoría:** Consulta de viajes por usuario o conductor ordenados del más reciente al más antiguo, además de registro de auditoría con marca de tiempo.
7. **Reportes y Estadísticas:** Resumen en tiempo real de usuarios, conductores en cola, viajes completados, kilómetros acumulados e ingresos generados.

---

## Cómo Ejecutar el Proyecto

### Requisitos

* **Java Development Kit (JDK)** 21 o superior.
* Terminal o IDE compatible (**IntelliJ IDEA**, Eclipse, VS Code).

### Opción 1: Desde Terminal

```bash
# 1. Clonar el repositorio
git clone [https://github.com/Creep-Dev03/app_viajes_3s1m.git](https://github.com/Creep-Dev03/app_viajes_3s1m.git)
cd app_viajes_3s1m

# 2. Compilar todas las clases hacia el directorio out/
javac -d out src/model/*.java src/graph/*.java src/service/*.java src/util/*.java src/ui/*.java src/Main.java

# 3. Ejecutar la aplicación
java -cp out Main

```

### Opción 2: Desde IntelliJ IDEA

1. Abre la carpeta raíz `App_Viajes_3S1M` en IntelliJ IDEA.
2. Verifica que la carpeta `src` esté marcada como *Sources Root* y que el SDK esté configurado en **Java 21+**.
3. Ejecuta el método `main` dentro de `src/Main.java`.

---

## Escenario Precargado (`DataSeeder`)

Al iniciar, el sistema carga automáticamente una red urbana conectada de **7 ubicaciones** (`A`–`G`) y **11 conexiones bidireccionales**, junto con **3 usuarios** y **3 conductores** (dos de ellos conectados inicialmente en la cola FIFO) para probar todas las operaciones de inmediato.

---

## Contexto Académico

* **Institución:** Instituto Tecnológico de Estudios Superiores de Los Cabos (ITES Los Cabos)
* **Carrera:** Ingeniería en Sistemas Computacionales — Grupo `3S1M`
* **Asignatura:** Estructura de Datos
