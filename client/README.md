# Módulo Client 📱

El módulo **Client** actúa como el punto de consumo final. Provee las herramientas (hilos y sockets del lado del cliente) para acoplarse al servidor central e interactuar en la red de forma eficiente.

## 🌐 Flujo Arquitectónico del Cliente

```mermaid
graph TD
    A[MainClient Bootstrap] --> B[ThemeManager Initialization]
    B --> C[Renderizar UI: ClientLoginPage]
    C -->|Submit Username| D{Validar Input Vacío}
    D -- Válido --> E[Socket: Conectar al IP/Puerto del Server]
    D -- Inválido --> F[Mostrar Error]
    
    E --> G[Hilo Lector de Mensajes del Servidor]
    E --> H[Interfaz de Chat / Dashboard]
```

## 🔍 Descripción Microscópica

El diseño de este módulo está fuertemente enfocado en el aislamiento de las operaciones de red (`java.net.Socket`) de las operaciones gráficas (Java Swing).

### `ui.pages.ClientLoginPage`
Representa el punto de validación inicial. Reutiliza el organismo `LoginForm` pero, a diferencia del servidor, este inyecta un solo campo atómico (`Input` simple, no `PasswordInput`) llamado "Username".
- Valida que el String proporcionado no esté vacío (`!user.trim().isEmpty()`).
- Al presionar **Connect**, la UI delega la información al controlador de Sockets para iniciar el apretón de manos (Handshake) TCP/IP con el servidor e inicializar los Flujos de Entrada y Salida (`InputStream`/`OutputStream`).

## 🛠️ Cómo Compilar y Ejecutar Individualmente

Si te encuentras dentro de la carpeta `client` y quieres ejecutarlo desde consola:

*Asegúrate de que tus variables de entorno tengan `javac` configurado y de hacer referencia a `common/src`.*

```bash
# Compilar referenciando al módulo common
javac -d ../out -sourcepath src;../common/src src/ui/pages/ClientLoginPage.java 
# (Reemplazar con src/bootstrap/MainClient.java si se ha creado la clase principal)

# Ejecutar
java -cp ../out ui.pages.ClientLoginPage
```

> **Tips de Testeo (Testing):**
> Dado que la arquitectura está basada en hilos, es completamente válido y recomendado abrir varias consolas (terminales) y ejecutar el comando `java` múltiples veces. Esto generará distintas ventanas de `ClientLoginPage` totalmente independientes corriendo en su propia Máquina Virtual de Java (JVM), permitiéndote probar la concurrencia del Servidor.
