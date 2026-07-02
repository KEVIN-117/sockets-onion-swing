# Sockets Onion Swing 🚀

Un proyecto educativo estructurado en Java Swing que demuestra la implementación de un sistema Cliente-Servidor mediante **Sockets TCP/IP**, integrando arquitectura por módulos (Onion Architecture), diseño de interfaces con **Atomic Design** y un **Motor de Temas Reactivo**.

---

## 🏛️ Arquitectura del Proyecto

El proyecto está diseñado bajo un modelo de capas y módulos que promueve la escalabilidad y el bajo acoplamiento.

```mermaid
graph TD
    subgraph Red Sockets
        ClientNetwork((Instancias de Cliente)) <-->|TCP/IP Sockets| ServerNetwork((Servidor Central))
    end
    
    subgraph Arquitectura de Módulos
        Client[Módulo Client]
        Server[Módulo Server]
        Common[Módulo Common]
        
        Client -->|Depende de| Common
        Server -->|Depende de| Common
    end
    
    subgraph Módulo Common: Interfaz y Estilos
        Config[Configuración y Motor de Temas]
        UI[Componentes UI - Atomic Design]
        
        UI -->|Observa cambios de| Config
        
        subgraph Atomic Design
            Pages[Pages] --> Organisms[Organisms]
            Organisms --> Molecules[Molecules]
            Molecules --> Atoms[Atoms]
        end
        UI -.-> Pages
    end
```

### Descripción de la Arquitectura
1. **Separación de Responsabilidades**: El código está particionado en tres módulos físicos:
   - **[Common](./common/README.md)**: Alberga toda la capa visual (Componentes base, Temas de color, Tipografías). Actúa como la capa más interna y agnóstica de la arquitectura Onion respecto a la UI.
   - **[Server](./server/README.md)**: Contiene el ciclo de vida del Servidor, escucha de sockets, concurrencia (manejo de hilos) y la interfaz de Administración.
   - **[Client](./client/README.md)**: Contiene la lógica del cliente que consumirá los servicios expuestos por el Servidor y la interfaz gráfica de usuario final.

---

## 🛠️ Requisitos Previos (Prerequisites)

Para compilar y ejecutar este proyecto, necesitas:
- **Java Development Kit (JDK)**: Versión 11 o superior (recomendado JDK 17 o 21).
- **IDE Recomendado**: IntelliJ IDEA, Eclipse o Visual Studio Code (con *Extension Pack for Java*).
- **Terminal/Consola**: Para ejecuciones manuales vía `javac` y `java`.

---

## 🚀 Guía de Compilación y Ejecución (Nivel Microscópico)

Dado que el proyecto utiliza múltiples directorios fuente (`common/src`, `server/src`, `client/src`), la compilación manual requiere especificar el `sourcepath`.

### Opción 1: Ejecución vía IDE (Recomendado)
1. Abre la carpeta raíz `sockets-onion-swing` en tu IDE (IntelliJ, Eclipse, VSCode).
2. Asegúrate de que las carpetas `common/src`, `server/src` y `client/src` estén marcadas como **Source Roots** (Directorios de código fuente).
3. **Para arrancar el Servidor**: Busca la clase `bootstrap.MainServer` (en `server/src/.../MainServer.java`), haz clic derecho y selecciona **"Run"**.
4. **Para arrancar el Cliente**: Busca la clase principal del cliente en el módulo `client` y presiona **"Run"**. Puedes ejecutar esto múltiples veces para simular varios clientes.

### Opción 2: Compilación y Ejecución manual (Línea de Comandos)

Abre una terminal en la **raíz del proyecto** (`sockets-onion-swing`) y sigue estos pasos:

**1. Crear directorio de salida para los binarios (`.class`):**
```bash
mkdir out
```

**2. Compilar el Servidor (incluyendo Common):**
```bash
# En Windows (usando ; como separador)
javac -d out -sourcepath common/src;server/src server/src/bootstrap/MainServer.java

# En Linux/Mac (usando : como separador)
javac -d out -sourcepath common/src:server/src server/src/bootstrap/MainServer.java
```

**3. Compilar el Cliente (incluyendo Common):**
*(Nota: Si ya creaste una clase MainClient, ajusta la ruta)*
```bash
# En Windows
javac -d out -sourcepath common/src;client/src client/src/ui/pages/ClientLoginPage.java
```

**4. Ejecutar el Servidor:**
```bash
java -cp out bootstrap.MainServer
```

**5. Ejecutar el Cliente:**
*(Asegúrate de que el servidor esté encendido en otra consola)*
```bash
java -cp out bootstrap.MainClient # Ajusta el nombre de tu clase principal de cliente
```

---

## 🎨 Motor de Temas e Inversión de Control
El proyecto no aplica colores manualmente en cada ventana. Utiliza un patrón **Observer** administrado por un Singleton (`ThemeManager`). Cuando el administrador o el usuario cambian el tema, el `ThemeManager` notifica a todos los componentes visuales instanciados en memoria (gracias al `ThemeBinder`) para que se repinten. Esto evita lag y reseteos, manteniendo un hilo de la interfaz fluido.
