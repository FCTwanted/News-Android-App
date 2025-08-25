package com.dam.p3_alten_felixcorraltejero.data.repository

import com.dam.p3_alten_felixcorraltejero.R
import com.dam.p3_alten_felixcorraltejero.data.model.AuthorBo
import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo
import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

object NewsRepositoryImpl : NewsRepository {
        private val news = listOf(
            NewsBo(
                id = "1",
                title = "Jetpack Compose Basics",
                description = "Empieza a construir interfaces con el nuevo toolkit de UI de Android",
                author = AuthorBo("a1", "Esteban Dido", "img__author_1"),
                content = "Jetpack Compose es el moderno sistema declarativo de UI para Android. A diferencia del sistema tradicional basado en XML, Compose permite definir interfaces directamente desde código Kotlin, haciendo que la construcción, mantenimiento y prueba de la UI sea más intuitiva y flexible.\n" +
                        "En este artículo, aprenderás a crear tus primeros composables, a estructurar una interfaz básica con `Column` y `Row`, y a aplicar estilos utilizando `Modifier`. Además, exploraremos el ciclo de vida de los composables y cómo Jetpack Compose se integra con ViewModel y LiveData.\n",
                readTime = "5 min read",
                interests = listOf(InterestBo("1", "Compose")),
                imageUrl = "img__news__post_1",
                publishDate = "2025-05-01"
            ),
            NewsBo(
                id = "2",
                title = "Kotlin Coroutines",
                description = "Aprende cómo manejar concurrencia con Kotlin",
                author = AuthorBo("a2", "Elsa Pato", "img__author_2"),
                content = "Las corutinas de Kotlin simplifican la programación asíncrona y concurrente. Gracias a su diseño liviano, puedes ejecutar tareas intensivas sin bloquear el hilo principal, ideal para aplicaciones Android.\n" +
                        "En este artículo cubriremos los conceptos básicos como `launch`, `async`, `suspend` y `withContext`. También veremos cómo manejar excepciones, cancelar corutinas correctamente y estructurar tu código usando `CoroutineScope` y `Dispatcher`.",
                readTime = "6 min read",
                interests = listOf(InterestBo("2", "Kotlin")),
                imageUrl = "img__news__post_3",
                publishDate = "2025-05-02"
            ),NewsBo(
                id = "3",
                title = "State en Jetpack Compose",
                description = "Entiende cómo manejar estado en tus composables de forma eficiente",
                author = AuthorBo("a3", "Lola Mento", "img__author_3"),
                content = "El manejo del estado es esencial en Jetpack Compose. La UI se construye a partir del estado, y cualquier cambio en éste desencadena una recomposición.\n" +
                        "Exploraremos el uso de `remember`, `mutableStateOf`, `rememberSaveable` y `derivedStateOf`. Aprenderás cómo mantener la UI reactiva, evitar recomposiciones innecesarias y trabajar con ViewModels y flujos (`Flow`) para actualizar el estado de manera eficiente y limpia.\n",
                readTime = "7 min read",
                interests = listOf(InterestBo("1", "Compose")),
                imageUrl = "img__news__post_5",
                publishDate = "2025-05-03"
            ),
            NewsBo(
                id = "4",
                title = "Flow vs Coroutines",
                description = "Descubre las diferencias clave entre Flow y Coroutines en Kotlin",
                author = AuthorBo("a4", "Ana Lítica", "img__author_4"),
                content = "`Flow` y `Coroutines` son pilares de la programación reactiva en Kotlin. Mientras que las corutinas manejan tareas suspendidas y asíncronas, `Flow` se centra en emitir múltiples valores de manera secuencial y controlada.\n" +
                        "En este artículo analizamos cuándo usar uno u otro, cómo combinarlos, y ejemplos prácticos de `cold flows`, `flowOn`, `collect`, `map`, y `combine`. También discutimos su uso en capas de datos y cómo integrarlos con Jetpack Compose.\n",
                readTime = "5 min read",
                interests = listOf(InterestBo("2", "Kotlin")),
                imageUrl = "img__news__post_4",
                publishDate = "2025-05-04"
            ),
            NewsBo(
                id = "5",
                title = "Room y Compose",
                description = "Integra tu base de datos Room con Jetpack Compose",
                author = AuthorBo("a5", "Paco Tilla", "img__author_5"),
                content = "La integración de Room con Jetpack Compose permite una experiencia de desarrollo más fluida. Room proporciona una capa de abstracción sobre SQLite, y al usar `Flow` o `LiveData`, puedes observar los cambios directamente en tus composables.\n" +
                        "Este artículo te guía por la creación de una base de datos, definición de entidades y DAOs, y cómo observar los datos usando ViewModel para que la UI se actualice automáticamente. También discutimos mejores prácticas y cómo evitar memory leaks o recomposiciones innecesarias.\n",
                readTime = "8 min read",
                interests = listOf(InterestBo("3", "Android")),
                imageUrl = "img__news__post_2",
                publishDate = "2025-05-05"
            )
        )

    private val interests = listOf(
        InterestBo("1", "Compose"),
        InterestBo("2", "Kotlin"),
        InterestBo("3", "Android")
        )

    private var allNews = MutableStateFlow(news)
    private var allInterests = MutableStateFlow(interests)
    private val selectedInterests = MutableStateFlow<Set<String>>(emptySet())

    override suspend fun getNews(): Flow<List<NewsBo>> {
        return allNews
    }

    override suspend fun getNewsById(id: String): NewsBo? {
        return allNews.value.find { it.id == id }
    }

    fun setSelectedInterests(interestIds: List<String>) {
        selectedInterests.value = interestIds.toSet()
    }

    fun getSelectedInterests(): Set<String> {
        return selectedInterests.value
    }

    override suspend fun getInterests(): Flow<List<InterestBo>> {
        val selected = selectedInterests.value
        return allInterests.map { interests ->
            interests.map { interest ->
                interest.copy(isSelected = selected.contains(interest.id))
            }
        }
    }

    fun getNewsImageResource(imageUrl: String): Int {
        return when (imageUrl) {
            "img__news__post_1" -> R.drawable.img__news__post_1
            "img__news__post_2" -> R.drawable.img__news__post_2
            "img__news__post_3" -> R.drawable.img__news__post_3
            "img__news__post_4" -> R.drawable.img__news__post_4
            "img__news__post_5" -> R.drawable.img__news__post_5

            "img__author_1" -> R.drawable.img__author_1
            "img__author_2" -> R.drawable.img__author_2
            "img__author_3" -> R.drawable.img__author_3
            "img__author_4" -> R.drawable.img__author_4
            "img__author_5" -> R.drawable.img__author_5

            else -> R.drawable.img__news__post_1
        }
    }
}