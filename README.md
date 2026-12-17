# MINIM2 Android - Vídeos de soporte (EJ5)

Implementado:

- Botón Vídeos en la pantalla principal
- Nueva actividad `VideosActivity` que muestra todos los vídeos en un RecyclerView
- Petición GET /media con Retrofit
- Botón Veure que abre el enlace del vídeo
- Mensaje de error si falla la petición

Funciona:

- La lista se carga desde el backend
- Si un vídeo no tiene descripción sale "Sense descripció"
- El vídeo se abre y se puede volver a la app
- Si el backend está parado sale "Error de connexió"

Pendiente:

- Ver el vídeo dentro de la app, ahora se abre fuera

Cómo ejecutarlo:

- Arrancar el backend y después la app en el emulador

Proyecto del grupo (versión de la que parto, iteración 2): https://github.com/Ensucho7/EETAC-Escape-Android/tree/v2.0-iteracio2

Cambios del mínimo: https://github.com/MAXCLOSA/MINIM2_ANDROID/compare/8f7a1e0...main

Backend: https://github.com/MAXCLOSA/MINIM2_BACKEND

Evidencias:

![Home](captures/5_android_home.png)

![Vídeos](captures/6_android_videos.png)

![Veure](captures/7_android_veure.png)

![Error](captures/8_android_error.png)
