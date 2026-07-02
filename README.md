# Busqueda de productos app

# Product Search App

Aplicación Android desarrollada como práctica de prueba técnica con límite de tiempo aproximado de 4 horas.

El objetivo fue construir una pantalla de búsqueda de productos consumiendo un servicio remoto, mostrando resultados en lista y manejando estados básicos de la interfaz.

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- MVVM
- Hilt
- Retrofit
- Coil
- Coroutines
- StateFlow

## Funcionalidades

- Búsqueda de productos por texto
- Visualización de productos con imagen, nombre y precios
- Precio original tachado y precio con descuento destacado
- Paginación al llegar al final de la lista
- Ordenamiento con las URLs indicadas en el ejercicio
- Manejo de estados: inicial, carga, vacío y error

## Arquitectura

Decidí separar el proyecto en capas para mantener responsabilidades claras:

- `data`: consumo del servicio, DTOs, mapper e implementación del repositorio
- `domain`: modelo de negocio, contrato del repositorio y caso de uso
- `ui`: pantalla, componentes Compose, estado, eventos y ViewModel
- `di`: configuración de inyección de dependencias con Hilt

Esta estructura permite que la UI no dependa directamente de Retrofit ni de los modelos de respuesta del servicio.

## Notas técnicas

El servicio proporcionado trabaja a partir de un término de búsqueda, por lo que la pantalla inicia vacía y permite consultar productos mediante el buscador.

Para el ordenamiento se respetó el formato de URL indicado en el ejercicio. Si el backend responde con error, la app muestra un mensaje controlado sin cerrar la aplicación.

## Cómo ejecutar el proyecto

1. Clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Ejecutar la app en un emulador o dispositivo físico.