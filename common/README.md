# Módulo Common 🧩

El módulo **Common** es el corazón arquitectónico de la presentación. Al separar esta lógica de los módulos de negocio (Server/Client), logramos que la Interfaz de Usuario sea reutilizable en un 100%.

## 🏗️ Implementación de Atomic Design

```mermaid
graph BT
    A[Atoms: Input, Label, Title, Button, PasswordInput] --> B[Molecules: FormField]
    B --> C[Organisms: LoginForm, Navbar, TableViews]
    C --> D[Pages: AdminLoginPage, ClientLoginPage]
    
    style A fill:#4CAF50,stroke:#388E3C,stroke-width:2px,color:#fff
    style B fill:#2196F3,stroke:#1976D2,stroke-width:2px,color:#fff
    style C fill:#FF9800,stroke:#F57C00,stroke-width:2px,color:#fff
    style D fill:#9C27B0,stroke:#7B1FA2,stroke-width:2px,color:#fff
```

### Detalles Microscópicos de los Componentes
1. **Atoms**: Extendemos directamente de los componentes nativos de Java Swing (`JLabel`, `JTextField`, `JButton`). 
   - *Ejemplo práctico*: `PasswordInput` sobreescribe `JPasswordField`. Se desactiva el dibujado nativo del Sistema Operativo (`this.setOpaque(true)`) para que nuestros colores sobresalgan sin conflictos visuales.
   - *Fluent API*: Componentes como `Title` devuelven su propia instancia al aplicar modificadores (`return this;`), permitiendo concatenaciones como `Title.h1("Texto").boldItalic()`.

2. **Molecules**: Clases que heredan de `JPanel`. 
   - `FormField` encapsula un `Label` y un `Input` utilizando `BorderLayout`. Actúa como una abstracción que facilita el ensamblaje de formularios, manejando internamente los márgenes y distancias (`EmptyBorder`).

3. **Organisms**: Componen escenarios listos para usar.
   - `LoginForm` itera sobre una lista de `FormField` y los acomoda en un `GridLayout`. Contiene toda la lógica visual de un formulario.

## 🎨 Ciclo de Vida del Motor de Temas

```mermaid
sequenceDiagram
    participant User
    participant ThemeManager
    participant ThemeBinder
    participant Component (Atom)
    
    User->>ThemeManager: setTheme(new DarkTheme())
    ThemeManager->>ThemeManager: Actualiza Theme actual
    ThemeManager->>Component (Atom): onThemeChanged(DarkTheme)
    Component (Atom)->>Component (Atom): Extrae colores y fuente
    Component (Atom)->>Component (Atom): repaint()
```

### ¿Cómo crear y enlazar un nuevo componente visual?
Para que un componente participe en el modo Oscuro/Claro, debe cumplir estrictamente dos pasos:
1. Implementar la interfaz `ThemeObserver` (Sobreescribir el método `onThemeChanged(Theme theme)`).
2. En su constructor, registrarse en el sistema llamando a `ThemeBinder.bind(this, this);`. 
*(El ThemeBinder agregará un listener de jerarquía para liberar el componente de memoria si la ventana se cierra, evitando Memory Leaks).*
