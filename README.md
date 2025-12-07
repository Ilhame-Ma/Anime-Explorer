# Anime Explorer

Aplicación Android desarrollada en **Kotlin** para explorar información del universo de *One Piece* y *Attack on Titan*.
Incluye personajes, titanes, episodios y localizaciones usando la API pública de **AttackOnTitanAPI**, así como personajes, tripulaciones y frutas usando la API pública de **One Piece API**.

---

## Características principales

### Attack on Titan (SNK)

* Lista de personajes con imagen y nombre.
* Detalle de personaje (edad, género, rol, episodios, imagen, etc.).
* Titans Explorer mostrando herederos actuales y anteriores.
* Localizaciones y detalles de cada lugar.
* Arquitectura **MVVM** con ViewModel, LiveData y Repository.

### One Piece

* Lista de personajes con imagen y nombre.
* Frutas del diablo con detalle de tipo y poderes.
* Tripulaciones y sus miembros.
* Favoritos: añadir y quitar frutas del diablo de la lista de favoritos.

---

## Tecnologías usadas

* **Kotlin**
* **Android Studio**
* **MVVM**
* **Retrofit**
* **Coroutines**
* **LiveData**
* **ViewBinding**
* **Glide**
* **Firebase Auth** (Google + Email/Password)
* **Firestore** (para usuarios y favoritos)

---

## Instalación y uso

1. Clona el repositorio:

   ```bash
   git clone https://github.com/Yo/Anime-Explorer.git
   ```
2. Ábrelo en **Android Studio**.
3. Ejecuta el proyecto en un dispositivo físico o emulador.

---

## Estructura del proyecto

```
/data
    /model       → Modelos de API
    /net         → Retrofit + ApiClient
    /repository  → Lógica de acceso a datos

/viewmodel      → ViewModels (MVVM)

/ui
    /auth       → Login & Register
    /SNK        → Personajes, titanes y localizaciones
    /OP         → Personajes, tripulaciones y frutas favoritas
```

---

## APIs usadas

* **Attack on Titan API:** [https://api.attackontitanapi.com/](https://api.attackontitanapi.com/)
* **One Piece API:** [https://onepieceapi.com/](https://onepieceapi.com/) (o la que estés usando)

---

## Autor

**Ilhame**
Proyecto creado con fines educativos y de práctica de Android.
