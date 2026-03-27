package com.talento.evaluacionfinal

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.talento.evaluacionfinal.ui.MainActivity
import org.junit.Test

class WelcomeNavigationTest {

    @Test
    fun welcomeButtonNavigatesToAnimalList() {
        ActivityScenario.launch(MainActivity::class.java)

        onView(withId(R.id.exploreButton)).perform(click())
        onView(withId(R.id.refreshButton)).check(matches(isDisplayed()))
    }
}
