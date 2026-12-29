package de.wortwechsel.app

import android.content.Context
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.pressBack
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CardFlowTest {
    @get:Rule val compose = createEmptyComposeRule()

    private val preferences = InstrumentationRegistry.getInstrumentation().targetContext
        .getSharedPreferences("preferences", Context.MODE_PRIVATE)
    private var originalLanguage: String? = null
    private var originalCardLanguages = emptyMap<BorderlessLanguage, Boolean>()
    private lateinit var activity: ActivityScenario<MainActivity>

    @Before fun startWithGermanInterfaceAndDefaultCardLanguages() {
        originalLanguage = preferences.getString("language", null)
        originalCardLanguages = BorderlessLanguage.entries.filter { preferences.contains(it.preferenceKey) }
            .associateWith { preferences.getBoolean(it.preferenceKey, it.selectedByDefault) }
        preferences.edit().putString("language", "DE").apply {
            BorderlessLanguage.entries.forEach { remove(it.preferenceKey) }
        }.commit()
        activity = ActivityScenario.launch(MainActivity::class.java)
    }

    @After fun restorePreferences() {
        if (::activity.isInitialized) activity.close()
        preferences.edit().putString("language", originalLanguage).apply {
            BorderlessLanguage.entries.forEach { language ->
                val original = originalCardLanguages[language]
                if (original == null) remove(language.preferenceKey) else putBoolean(language.preferenceKey, original)
            }
        }.commit()
    }

    @Test fun duoCounterAdvancesWithTheCard() {
        tap("Zu Zweit")
        tap("Proust-Fragebogen")
        tap("Der Reihe nach  >>")
        compose.onNodeWithText("FRAGE  ·  1 / ${proustDeck.cards.size}").assertExists()
        compose.onNodeWithText(proustDeck.cards.first().text.de).assertExists()

        tap("Nächste Karte  >>")
        compose.onNodeWithText("FRAGE  ·  2 / ${proustDeck.cards.size}").assertExists()
        compose.onNodeWithText(proustDeck.cards[1].text.de).assertExists()
    }

    @Test fun groupHandoffAndRevealedCardHaveNoCounter() {
        tap("Gruppe")
        tap("Weiter  >>")
        tap("Ohne Namen starten  >>")
        assertNoCounter()

        tap("Nächste Karte  >>")
        compose.onNodeWithText("Gebt das Handy weiter.").assertExists()
        assertNoCounter()

        tap("Karte aufdecken  >>")
        compose.onNodeWithText("Nächste Karte  >>").assertExists()
        assertNoCounter()
    }

    @Test fun borderlessShowsTheSameDrawnCardInOneTwoOrNineLanguagesWithoutACounter() {
        tap("Grenzenlos")
        tap("English")
        tap("Runde starten  >>")
        assertBorderlessCard(listOf(BorderlessLanguage.DE))
        pressBack()

        tap("English")
        tap("Runde starten  >>")
        assertBorderlessCard(listOf(BorderlessLanguage.DE, BorderlessLanguage.EN))
        pressBack()

        BorderlessLanguage.entries.drop(2).forEach { tap(it.label) }
        tap("Runde starten  >>")
        assertBorderlessCard(BorderlessLanguage.entries)
    }

    private fun assertBorderlessCard(languages: List<BorderlessLanguage>) {
        val displayed = screenText()
        val expectedLabels = if (languages.size == 1) emptyList() else languages.map { it.label }
        val displayedLabels = BorderlessLanguage.entries.map { it.label }.filter { it in displayed }
        assertEquals("Unexpected card language labels", expectedLabels, displayedLabels)
        assertTrue("No single deck card matches the displayed translations", interculturalDeck.cards.withIndex().any { (index, card) ->
            val expectedQuestions = languages.map { it.question(card, index) }
            val otherQuestions = BorderlessLanguage.entries.filterNot { it in languages }
                .map { it.question(card, index) }.filterNot { it in expectedQuestions }
            displayed.containsAll(expectedQuestions) && otherQuestions.none { it in displayed }
        })
        assertNoCounter()
    }

    private fun assertNoCounter() {
        assertFalse("A card counter is displayed", screenText().any { Regex("""\d+\s*/\s*\d+$""").containsMatchIn(it) })
    }

    private fun screenText(): Set<String> =
        compose.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsProperties.Text)).fetchSemanticsNodes()
            .flatMap { node -> node.config[SemanticsProperties.Text].map { it.text } }.toSet()

    private fun tap(text: String) {
        val action = compose.onNodeWithText(text)
        if (!action.isDisplayed()) action.performScrollTo()
        action.performClick()
    }
}
