# Slider RGB (JavaFX Version)

Aplicación JavaFX que implementa un selector de color interactivo utilizando controles deslizantes (Sliders) para ajustar los componentes Rojo, Verde y Azul (RGB).

## Autor
**xiker**

## Descripción
Esta aplicación permite al usuario visualizar cómo la combinación de los componentes primarios de luz (Rojo, Verde, Azul) genera diferentes colores. La interfaz gráfica se actualiza en tiempo real al mover cualquiera de los tres sliders.

El proyecto sigue estrictamente el patrón de arquitectura **MVC (Modelo-Vista-Controlador)** para separar la lógica de negocio, la interfaz de usuario y el control de eventos.

## Características
- **Interfaz Gráfica JavaFX**: Diseño moderno utilizando FXML.
- **Arquitectura MVC**:
  - **Modelo (`ModeloRGB`)**: Gestiona los datos del color (POJO).
  - **Vista (`VistaRGB.fxml`)**: Define la interfaz de usuario de forma declarativa.
  - **Controlador (`ControladorRGB`)**: Vincula la vista con el modelo y maneja la lógica de actualización.

## Requisitos
- Java JDK 8 (con JavaFX incluido) o superior.
- Maven.

## Estructura del Proyecto
El código fuente se encuentra en `src/main/java/org/xiker/`:
- `model/`: Contiene `ModeloRGB.java`.
- `controller/`: Contiene `ControladorRGB.java`.
- `Main.java`: Clase principal que extiende `Application`.
- `Launcher.java`: Punto de entrada alternativo para ejecutar el Jar.

Los recursos gráficos (FXML) están en `src/main/resources/org/xiker/view`.

## Cómo Ejecutar

### Opción 1: Usando Maven (Recomendado)
Desde la raíz del proyecto, ejecuta:
```bash
mvn javafx:run
```

### Opción 2: Desde IntelliJ IDEA (IMPORTANTE)
**Nota:** Se ha detectado que tu entorno local (JRE 1.8.0_471) no incluye las librerías de desarrollo de JavaFX (`jfxrt.jar` no encontrado en `lib/ext`). 

Para ejecutar este proyecto correctamente:
1. Abre el proyecto en IntelliJ IDEA.
2. Ve a **File > Project Structure > Project**.
3. Asegúrate de seleccionar un **JDK** válido (no solo un JRE) que incluya JavaFX (ej: Oracle JDK 8, Azul Zulu JDK FX, o BellSoft Liberica con JavaFX).
   - Si usas Java 11 o superior, Maven descargará las dependencias automáticamente y funcionará bien.
4. Haz clic derecho en `org.xiker.Main` y selecciona **Run**.

### Opción 3: Desde Línea de Comandos (Solo si tienes Maven configurado)
```bash
mvn clean javafx:run
```
