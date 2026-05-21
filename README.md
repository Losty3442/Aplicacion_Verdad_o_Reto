# Verdad o Reto 🎭

Una aplicación moderna y elegante del clásico juego "Verdad o Reto", diseñada nativamente para Android usando Java. Esta app cuenta con una experiencia de usuario premium, animaciones dinámicas y gestión de datos a través de Supabase.

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Supabase](https://img.shields.io/badge/Supabase-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)

## ✨ Características Principales

*   **Niveles de Intensidad Escalonados:** 4 niveles de juego (*Inocente, Coqueto, Atrevido y Sin Límites*) con arte exclusivo generado por IA para cada nivel.
*   **Escalada Automática (Piloto Automático):** Configura la cantidad de rondas a jugar; el juego se encargará de subir la temperatura e intensidad automáticamente sin que los jugadores tengan que intervenir.
*   **UI/UX Premium:** 
    *   Interfaz moderna con modo oscuro, tipografías elegantes y transiciones fluidas (Fade & Slide).
    *   Pantalla de selección de pantalla dividida interactiva con colores vibrantes.
    *   Animación 3D de giro de cartas (Flip Animation) para revelar los retos.
*   **Gestión en la Nube:** Integración directa con **Supabase** a través de su API REST para obtener las cartas de forma dinámica sin necesidad de actualizar la aplicación.

## 🚀 Requisitos e Instalación

Para clonar y ejecutar este proyecto localmente, necesitarás tener instalado [Android Studio](https://developer.android.com/studio).

1.  Clona este repositorio:
    ```bash
    git clone https://github.com/Losty3442/Aplicacion_Verdad_o_Reto.git
    ```
2.  Abre el proyecto en Android Studio.
3.  Asegúrate de configurar las credenciales de Supabase en el archivo `local.properties` (ubicado en la raíz del proyecto):
    ```properties
    SUPABASE_URL=tu-url-de-supabase
    SUPABASE_ANON_KEY=tu-anon-key
    ```
4.  Sincroniza los archivos de Gradle y dale a **Run**.

## 🛠️ Tecnologías

*   **Lenguaje:** Java 17
*   **Arquitectura:** MVC (Model-View-Controller)
*   **UI:** Vistas nativas de Android (XML, ConstraintLayout, Material Components)
*   **Animaciones:** `ViewPropertyAnimator`, Animadores de Objetos y Vectores Estirables.
*   **Red:** `HttpURLConnection` y tareas asíncronas para el consumo de Supabase.

## 👨‍💻 Autor

App creada por **Fermín**.
