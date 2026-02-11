# Slider RGB

Aplicación Java Swing que implementa un selector de color interactivo utilizando controles deslizantes (Sliders) para ajustar los componentes Rojo, Verde y Azul (RGB).

## Autor
**xiker**

## Descripción
Esta aplicación permite al usuario visualizar cómo la combinación de los componentes primarios de luz (Rojo, Verde, Azul) genera diferentes colores. La interfaz gráfica se actualiza en tiempo real al mover cualquiera de los tres sliders.

El proyecto sigue estrictamente el patrón de arquitectura **MVC (Modelo-Vista-Controlador)** para separar la lógica de negocio, la interfaz de usuario y el control de eventos.

## Características
- **Interfaz Gráfica Swing**: Diseño limpio con sliders configurados (ticks mayores de 85, menores de 17).
- **Arquitectura MVC**:
  - **Modelo (`ModeloRGB`)**: Gestiona los datos del color.
  - **Vista (`VistaRGB`)**: Muestra la interfaz y el color resultante.
  - **Controlador (`ControladorRGB`)**: Sincroniza la vista y el modelo.
- **Javadoc en Español**: Documentación completa en todos los archivos fuente.

## Requisitos
- Java JDK 8 o superior.
- Maven (opcional, para gestión de dependencias y compilación).

## Estructura del Proyecto
El código fuente se encuentra en `src/main/java/org/xiker/`:
- `model/`: Contiene `ModeloRGB.java`.
- `view/`: Contiene `VistaRGB.java`.
- `controller/`: Contiene `ControladorRGB.java`.
- `Main.java`: Clase que orquesta el MVC.
- `Launcher.java`: Punto de entrada alternativo.

## Cómo Ejecutar

### Opción 1: Desde IntelliJ IDEA (Recomendado)
1. Abre el proyecto en IntelliJ.
2. Navega a `src/main/java/org/xiker/Launcher.java`.
3. Haz clic derecho y selecciona "Run 'Launcher.main()'".

### Opción 2: Desde Línea de Comandos
Si ya has compilado el proyecto:
```bash
java -cp target/classes org.xiker.Launcher
```
(Nota: `Launcher` simplemente llama a `Main`, por lo que ambos producen el mismo resultado).
