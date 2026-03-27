# EVA 7 | Zoologico App

Aplicacion Android nativa en Kotlin desarrollada como entrega integradora de la EVA 7, tomando como base funcional el proyecto 05 y reorganizando su estructura para cumplir mejor con la pauta M7. La app consume una API REST publica, persiste informacion localmente con Room, navega entre cuatro pantallas y permite generar una solicitud de contacto por correo.

## Repositorio

- GitHub: `https://github.com/eahumadaed/eva-7-zoologico-app`

## Entregables

- APK debug: [`EVA7-debug.apk`](EVA7-debug.apk)
- APK release firmada: [`EVA7-release-signed.apk`](EVA7-release-signed.apk)
- Informe tecnico y evidencias: este `README`

Los APK quedaron publicados en la raiz de `07_Evaluacion Final`, tal como se solicito.

## Resumen funcional

1. La pantalla de bienvenida presenta el proyecto y dirige al catalogo.
2. El catalogo obtiene animales desde `https://zoo-api.vercel.app/es/animales`.
3. La vista de detalle consulta `https://zoo-api.vercel.app/es/animales/{id}` para completar la informacion.
4. Desde el detalle se accede a un formulario de contacto.
5. El formulario arma un correo con `Intent.ACTION_SENDTO` para solicitar informacion o visitas.

## Arquitectura y estructura

La solucion mantiene una arquitectura `MVVM`, separando UI, logica de presentacion, repositorio, red y persistencia. Esta organizacion facilita las pruebas, la mantenibilidad y la lectura del proyecto.

- `ui`: `MainActivity`, fragments, adapter y navegacion visual.
- `viewmodel`: estado de pantalla, eventos y coordinacion con el repositorio.
- `repository`: orquesta sincronizacion remota, cache local y reglas de acceso.
- `network`: interfaz Retrofit e inicializacion del cliente HTTP.
- `data`: DTOs y modelos recibidos desde la API.
- `db`: Room database, DAO, entities y converters.

## Integracion tecnica

### API utilizada

La aplicacion consume la API publica `https://zoo-api.vercel.app/` mediante `Retrofit + Gson`. Se usan dos endpoints:

- `GET /es/animales` para el listado principal.
- `GET /es/animales/{id}` para el detalle completo de cada animal.

### Persistencia con Room

Room almacena el catalogo y los detalles locales en la tabla `animals`, permitiendo observar datos con `LiveData`, mejorar tiempos de carga y mantener informacion disponible entre aperturas de la app.

### Buenas practicas aplicadas

- Separacion clara por capas y paquetes.
- `RecyclerView` con `ListAdapter` y `DiffUtil`.
- Navegacion con `Navigation Component`.
- `ViewBinding` para acceso seguro a vistas.
- `Material Components` para una UI consistente.
- Intent de correo con `mailto:` para integracion segura con apps externas.

## Pruebas realizadas

Se valido el proyecto con pruebas locales e instrumentales:

- `ZooRepositoryTest`: verifica refresco desde API simulada y persistencia en Room.
- `WelcomeNavigationTest`: comprueba navegacion desde bienvenida al listado.
- `AnimalDetailEmailIntentTest`: valida el flujo detalle -> contacto -> correo.

Comandos ejecutados:

```bash
./gradlew.bat assembleDebug
./gradlew.bat --no-daemon assembleRelease
./gradlew.bat --no-daemon testDebugUnitTest
./gradlew.bat --no-daemon connectedDebugAndroidTest
```

Validacion en dispositivo real por ADB:

- `ZT322BT2LV`
- `moto g(20)`
- Android 11

## Capturas de pantalla

### Bienvenida

Pantalla inicial de acceso a la experiencia EVA 7.

![Bienvenida EVA 7](images/welcome_m7.png)

### Catalogo

Listado principal con carga remota, persistencia local y navegacion a detalle.

![Catalogo EVA 7](images/list_m7.png)

### Detalle

Vista extendida del animal con informacion completa y acceso al formulario de contacto.

![Detalle EVA 7](images/detail_m7.png)

### Contacto

Formulario final con nombre, correo, mensaje y salida a la app de email del dispositivo.

![Contacto EVA 7](images/contact_m7.png)
