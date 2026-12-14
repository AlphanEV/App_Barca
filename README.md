# app_barca

Aplicación Android sobre el FC Barcelona: muestra el próximo partido con cuenta regresiva (o el marcador en vivo y el resultado reciente), la plantilla con datos de cada jugador, el calendario de partidos, la tabla de La Liga y galerías de wallpapers tipo historias.

## Qué hace

- **Inicio.**
  - Tarjeta del partido con cuenta regresiva, y marcador y goleadores si hay un partido en vivo o terminado en las últimas 26 horas.
  - Aviso de notificación cinco minutos antes del inicio.
  - Plantilla en tarjetas horizontales: foto, nombre, dorsal y edad, y al tocar una tarjeta se muestran nacionalidad y posición.
  - Pull to refresh para recargar.
- **Wallpapers.** Cuatro categorías (futbolistas, estadio, camisetas y leyendas) que se ven como historias, con barras de progreso, avance automático cada 5 segundos y toque a izquierda o derecha para moverse.
- **Calendario.** Meses en vertical con el escudo del rival en cada día de partido y una casita cuando se juega de local.
- **Tabla.** Posiciones de La Liga con el Barcelona resaltado.
- **Splash** de 2 segundos al abrir la app.

## Tecnologías

Kotlin, vistas XML con ViewBinding, Fragments, ViewPager2 con TabLayout, RecyclerView, Retrofit con Gson, Coil, corrutinas y Material Design.

## Fuentes de datos

- [football-data.org](https://www.football-data.org/): partidos y tabla (requiere un token gratuito).
- Un `plantilla.json` público en GitHub (`AlphanEV/Assets-app-barca-main`) con los jugadores y las URL de sus fotos.

## Cómo ejecutarla

1. Abre la carpeta en Android Studio y deja que sincronice Gradle.
2. Agrega tu token en `local.properties` (Android Studio ya crea ese archivo con `sdk.dir`):

```properties
FOOTBALL_API_KEY=tu_token
```

   El token no se guarda en el código ni en Git. Si falta, la app avisa con un mensaje al abrirse.
3. Ejecuta en un emulador o dispositivo con Android 8.0 (API 26) o superior.

## Recursos gráficos

El escudo, los íconos y los wallpapers incluidos son marcadores sencillos. Para personalizarlos, reemplaza estos archivos conservando el nombre:

- `res/drawable/escudo.xml`, que también se usa en la notificación.
- `res/drawable-nodpi/futbolista1` a `futbolista5`, `estadio1` a `estadio3`, `camiseta1` a `camiseta4` y `leyenda1` a `leyenda7`.

## Notas

- El calendario muestra el mes anterior, el actual y los cinco siguientes.
- Los datos de la API gratuita pueden tardar o limitar las consultas por minuto.
