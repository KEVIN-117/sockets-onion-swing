# Módulo Server 🖥️

El módulo **Server** aloja la lógica del hilo principal (Main Thread) del servidor TCP/IP y la interfaz del administrador para gobernar las conexiones de la red.

## 🌐 Flujo Arquitectónico del Servidor

```mermaid
graph TD
    A[MainServer Bootstrap] --> B[ThemeManager Initialization]
    B --> C[Renderizar UI: AdminLoginPage]
    C -->|Submit Login: admin/admin| D{Validar Credenciales}
    D -- Correctas --> E[Inicializar ServerSocket]
    D -- Incorrectas --> F[Mostrar JOptionPane Error]
    
    E --> G[Hilo de Escucha: Accept()]
    G -->|Nuevo Cliente| H[Generar ClientHandler Thread]
    H --> G
```

## 🔍 Descripción Microscópica de Componentes Internos

### 1. `bootstrap.MainServer`
Es el punto de entrada principal (Entry Point). Sus responsabilidades son estrictas:
- Invocar `SwingUtilities.invokeLater()` para garantizar que la creación de la Interfaz Gráfica se realice en el EDT (Event Dispatch Thread), previniendo congelamientos y *Race Conditions* nativas de Java Swing.
- Configurar el *LookAndFeel* base (ej. `NimbusLookAndFeel`) para quitar el aspecto obsoleto de Java e inyectar el entorno preparado para nuestro propio motor de temas.
- Inicializar la capa visual con `AdminLoginPage`.

### 2. `ui.pages.AdminLoginPage`
Hereda de `JPanel`. Configura un `GridBagLayout` para asegurar que el `LoginForm` (extraído del módulo `common`) se posicione estéticamente en el centro exacto de la pantalla sin importar cómo el administrador redimensione la ventana. 
Aquí ocurre el acoplamiento funcional: Se enlaza un `ActionListener` al botón `Submit` del formulario para ejecutar la lógica de inicio y validación de sockets.

## 🛠️ Cómo Compilar y Ejecutar Individualmente

Si te encuentras en la carpeta del módulo `server` (no en la raíz) y deseas compilar:

*Deberás referenciar a `common` obligatoriamente porque `server` depende de él.*

```bash
# Ruta relativa desde dentro de la carpeta /server
javac -d ../out -sourcepath src;../common/src src/bootstrap/MainServer.java

# Ejecución
java -cp ../out bootstrap.MainServer
```
