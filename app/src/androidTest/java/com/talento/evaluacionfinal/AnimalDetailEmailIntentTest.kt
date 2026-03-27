package com.talento.evaluacionfinal

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasData
import androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra
import androidx.test.espresso.intent.matcher.IntentMatchers.isInternal
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.navigation.fragment.NavHostFragment
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.db.ZooDatabase
import com.talento.evaluacionfinal.ui.MainActivity
import kotlinx.coroutines.runBlocking
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.`is`
import org.hamcrest.Matchers.not
import org.junit.After
import org.junit.Before
import org.junit.Test

class AnimalDetailEmailIntentTest {

    private val context by lazy { ApplicationProvider.getApplicationContext<android.content.Context>() }
    private val database by lazy { ZooDatabase.getInstance(context) }

    private val sampleAnimal = AnimalEntity(
        id = 999,
        nombre = "Panda rojo",
        especie = "Ailurus fulgens",
        habitat = "Bosques templados",
        dieta = "Omnivoro",
        imagen = "https://example.com/panda-rojo.jpg",
        descripcion = "Mamifero arboricola de pelaje rojizo.",
        estadoDeConservacion = "En peligro",
        esperanzaDeVida = "14 anos",
        pesoPromedio = "6 kg",
        alturaPromedio = "60 cm",
        datosCuriosos = listOf("Tiene cola anillada"),
        comidasFavoritas = listOf("Bambu", "Frutas"),
        predadoresNaturales = listOf("Leopardos de las nieves"),
        hasFullDetail = true
    )

    @Before
    fun setUp() = runBlocking {
        Intents.init()
        database.clearAllTables()
        database.animalDao().insertAnimal(sampleAnimal)
        intending(not(isInternal())).respondWith(
            Instrumentation.ActivityResult(Activity.RESULT_OK, Intent())
        )
    }

    @After
    fun tearDown() = runBlocking {
        database.clearAllTables()
        Intents.release()
    }

    @Test
    fun contactFormLaunchesChooserWithPrefilledSendToIntent() {
        val scenario = ActivityScenario.launch(MainActivity::class.java)

        scenario.onActivity { activity ->
            val navHost = activity.supportFragmentManager
                .findFragmentById(R.id.navHost) as NavHostFragment

            navHost.navController.navigate(
                R.id.animalDetailFragment,
                Bundle().apply {
                    putInt("animalId", sampleAnimal.id)
                }
            )
        }

        onView(withId(R.id.contactButton))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
            .perform(click())

        onView(withId(R.id.nameEditText))
            .perform(scrollTo(), replaceText("Eva Alumna"), closeSoftKeyboard())

        onView(withId(R.id.emailEditText))
            .perform(scrollTo(), replaceText("eva@example.com"), closeSoftKeyboard())

        onView(withId(R.id.messageEditText))
            .perform(scrollTo(), replaceText("Necesito informacion sobre horarios y reservas familiares."), closeSoftKeyboard())

        onView(withId(R.id.sendButton))
            .perform(scrollTo(), click())

        intended(
            allOf(
                hasAction(Intent.ACTION_CHOOSER),
                hasExtra(
                    `is`(Intent.EXTRA_INTENT),
                    allOf(
                        hasAction(Intent.ACTION_SENDTO),
                        hasData(Uri.parse("mailto:")),
                        hasExtra(
                            `is`(Intent.EXTRA_SUBJECT),
                            `is`("Solicitud de visita: ${sampleAnimal.nombre}")
                        ),
                        hasExtra(
                            `is`(Intent.EXTRA_TEXT),
                            `is`(
                                """
                                Hola equipo del zoologico,

                                Quiero solicitar informacion para visitar al animal: ${sampleAnimal.nombre}.
                                Nombre: Eva Alumna
                                Correo: eva@example.com

                                Mensaje:
                                Necesito informacion sobre horarios y reservas familiares.
                                """.trimIndent()
                            )
                        )
                    )
                )
            )
        )

        scenario.close()
    }
}
