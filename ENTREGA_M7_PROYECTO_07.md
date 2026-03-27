# EVA 7 - Proyecto Integrador M7

## 1) Contexto
Esta entrega corresponde a la etapa integradora del modulo 7. La consigna pide evolucionar una aplicacion Android nativa funcional incorporando ciclo de vida, MVVM, Room, Retrofit, testing, interfaz profesional, uso de intents y estructura de proyecto mas clara.

Para esta version se tomo como base el proyecto 05 de `Zoologico App` y se lo adapto a la pauta M7, manteniendo el dominio de animales de zoologicos y extendiendo el flujo hasta una cuarta pantalla de contacto.

## 2) Objetivo general
Consolidar una aplicacion Android que evidencie integracion de conocimientos de modulos anteriores en un mismo proyecto: arquitectura MVVM, almacenamiento local, consumo REST, navegacion en fragments, testing automatizado y uso de recursos externos por intent.

## 3) Cambios principales sobre la base 05

### Evolucion funcional
- Se mantuvo el flujo bienvenida -> listado -> detalle.
- Se agrego una cuarta pantalla `Contacto`.
- El boton principal del detalle ahora navega al formulario.
- El formulario arma un correo con datos del usuario y el animal seleccionado.

### Evolucion estructural
- `data`: DTO y respuestas.
- `network`: Retrofit y API service.
- `repository`: logica de datos.
- `db`: Room, entidad, DAO y converters.
- `ui`: activity, fragments y adapter.
- `viewmodel`: viewmodels del listado, detalle y contacto.

## 4) Cumplimiento de la pauta M7

### Kotlin y logica base
- Uso de clases, funciones, data classes y ViewBinding: **Cumple**
- Coroutines para tareas asincronas: **Cumple**

### Ciclo de vida y navegacion
- Single Activity con multiples Fragments: **Cumple**
- Navigation Component y paso de parametros con `Bundle`: **Cumple**

### MVVM
- ViewModels separados por pantalla y logica desacoplada: **Cumple**
- Repository central para sincronizacion y persistencia: **Cumple**

### Room
- Entidad `AnimalEntity`, `AnimalDao`, `ZooDatabase`: **Cumple**
- Persistencia offline del catalogo y detalle: **Cumple**

### Retrofit
- `GET /es/animales` para listado: **Cumple**
- `GET /es/animales/{id}` para detalle: **Cumple**

### UI y pantallas
1. Bienvenida: **Cumple**
2. Listado con RecyclerView: **Cumple**
3. Detalle con scroll: **Cumple**
4. Formulario/contacto con inputs: **Cumple**

### Intents
- Intent implicito `ACTION_SENDTO` hacia correo externo desde la pantalla de contacto: **Cumple**

### Testing
- Test unitario/integracion de repository: **Cumple**
- Tests instrumentales de navegacion e intent: **Cumple**

## 5) Evidencia tecnica
- API publica usada: `https://zoo-api.vercel.app/`
- Min SDK: 27
- Target SDK: 33
- Navegacion: Navigation Component
- Persistencia: Room
- Imagenes: Coil
- Testing: JUnit, MockWebServer, Espresso, Espresso Intents
- Layouts con Material Design: presentes
- Scroll en detalle y contacto: presente

## 6) Validacion ejecutada

### Build
- `./gradlew.bat assembleDebug`

### Test unitario
- `./gradlew.bat --no-daemon testDebugUnitTest`

### Test instrumental en dispositivo real
- `./gradlew.bat --no-daemon connectedDebugAndroidTest`
- Dispositivo validado: `ZT322BT2LV` / `moto g(20)` / Android 11

## 7) Cierre
La EVA 7 queda construida como una evolucion real del proyecto 05 y ya no como una entrega aislada M6. Esta version cumple la logica de proyecto integrador pedida por la pauta M7: parte desde una base existente, reorganiza la estructura del codigo, completa el flujo de cuatro pantallas y valida comportamiento real con testing automatizado y dispositivo fisico.
