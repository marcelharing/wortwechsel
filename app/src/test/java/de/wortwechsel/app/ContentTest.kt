package de.wortwechsel.app

import org.junit.Assert.*
import org.junit.Test

class ContentTest {
    @Test fun questionFontSizeScalesGentlyWithinBounds() {
        assertEquals(29f, questionFontSize(200f), .001f)
        assertEquals(33.35f, questionFontSize(330f), .001f)
        assertEquals(38f, questionFontSize(600f), .001f)
    }

    @Test fun guiLanguageOffersNineLanguagesAndFallsBackToGermanUntilTranslated() {
        assertEquals(listOf("DE", "EN", "IT", "FR", "ES", "NL", "PL", "PT", "CS"), Language.entries.map { it.name })
        val text = Text("Deutsch", "English")
        assertEquals("Deutsch", text[Language.DE])
        assertEquals("English", text[Language.EN])
        Language.entries.filterNot { it == Language.EN }.forEach { language ->
            assertEquals("Deutsch", text[language])
        }
        val translated = Text("Deutsch", "English", "Italiano")
        assertEquals("Italiano", translated[Language.IT])
        assertEquals("Deutsch", translated[Language.FR])
        val french = Text("Deutsch", "English", "Italiano", "Français")
        assertEquals("Français", french[Language.FR])
        assertEquals("Italiano", french[Language.IT])
        assertEquals("Deutsch", french[Language.ES])
        val spanish = Text("Deutsch", "English", "Italiano", "Français", "Español")
        assertEquals("Español", spanish[Language.ES])
        assertEquals("Deutsch", spanish[Language.NL])
        val dutch = Text("Deutsch", "English", "Italiano", "Français", "Español", "Nederlands")
        assertEquals("Nederlands", dutch[Language.NL])
        assertEquals("Deutsch", dutch[Language.PL])
        val polish = Text("Deutsch", "English", "Italiano", "Français", "Español", "Nederlands", "Polski")
        assertEquals("Polski", polish[Language.PL])
        assertEquals("Deutsch", polish[Language.PT])
        val portuguese = Text("Deutsch", "English", "Italiano", "Français", "Español", "Nederlands", "Polski", "Português")
        assertEquals("Português", portuguese[Language.PT])
        assertEquals("Deutsch", portuguese[Language.CS])
        val czech = Text("Deutsch", "English", "Italiano", "Français", "Español", "Nederlands", "Polski", "Português", "Čeština")
        assertEquals("Čeština", czech[Language.CS])
        assertEquals("Senza confini", interculturalDeck.title[Language.IT])
    }

    @Test fun frenchDeckTitlesAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(18, decks.size)
        decks.forEach { deck -> assertFalse(deck.title.fr.isNullOrBlank()) }
        assertEquals("Apprendre à mieux se connaître", deeperConnectionDeck.title[Language.FR])
    }

    @Test fun spanishDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.es.isNullOrBlank())
            assertFalse(deck.description.es.isNullOrBlank())
        }
        assertEquals("Sin fronteras", interculturalDeck.title[Language.ES])
    }

    @Test fun dutchDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.nl.isNullOrBlank())
            assertFalse(deck.description.nl.isNullOrBlank())
        }
        assertEquals("Grenzeloos", interculturalDeck.title[Language.NL])
    }

    @Test fun polishDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.pl.isNullOrBlank())
            assertFalse(deck.description.pl.isNullOrBlank())
        }
        assertEquals("Bez granic", interculturalDeck.title[Language.PL])
    }

    @Test fun portugueseDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.pt.isNullOrBlank())
            assertFalse(deck.description.pt.isNullOrBlank())
        }
        assertEquals("Sem fronteiras", interculturalDeck.title[Language.PT])
    }

    @Test fun czechDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.cs.isNullOrBlank())
            assertFalse(deck.description.cs.isNullOrBlank())
        }
        assertEquals("Bez hranic", interculturalDeck.title[Language.CS])
    }

    @Test fun approvedFrenchDeckDescriptionsAreAvailable() {
        val decks = listOf(
            thisOrThatDeck, wouldYouRatherDeck, whatIfDeck, storiesAndGamesDeck, everydayDeck,
            gettingToKnowYouDeck, deeperConnectionDeck, friendshipDeck, proustDeck,
            datingGettingCloserDeck, datingSparkDeck, philosophyDeck, greatQuestionsDeck,
            politicalWorldviewsDeck, debateDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck -> assertFalse(deck.description.fr.isNullOrBlank()) }
        assertEquals("Des choix rapides entre deux possibilités et les histoires qui se cachent derrière.", thisOrThatDeck.description[Language.FR])
        assertEquals("Sans frontières", interculturalDeck.title[Language.FR])
    }

    @Test fun italianDeckTitlesAndDescriptionsAreAvailable() {
        val decks = listOf(
            proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck,
            whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck,
            deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck,
            datingSparkDeck, interculturalDeck
        ) + GroupCategory.entries.map { it.deck }
        assertEquals(19, decks.size)
        decks.forEach { deck ->
            assertFalse(deck.title.it.isNullOrBlank())
            assertFalse(deck.description.it.isNullOrBlank())
        }
    }

    @Test fun italianGroupCardHelpIsAvailableWithoutChangingKindKeys() {
        GroupCardType.entries.forEach { type ->
            assertFalse(type.title.it.isNullOrBlank())
            assertFalse(type.explanation.it.isNullOrBlank())
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
            assertEquals(type.title.it!!.uppercase(java.util.Locale.ITALIAN), groupCardKindLabel(type.kind, Language.IT))
            assertEquals(type.kind.de, groupCardKindLabel(type.kind, Language.DE))
        }
    }

    @Test fun italianBorderlessSpecialKindLabelsDoNotAlterCardKinds() {
        val kinds = interculturalDeck.cards.map { it.kind }.distinct().filter { it.de != "FRAGE" }
        assertEquals(10, kinds.size)
        kinds.forEach { kind ->
            assertTrue(borderlessKindLabel(kind, Language.IT).isNotBlank())
            assertEquals(kind.de, borderlessKindLabel(kind, Language.DE))
            assertEquals(kind.en, borderlessKindLabel(kind, Language.EN))
        }
        assertEquals("PAROLE PER IMMAGINI", borderlessKindLabel(Text("SPRACHBILD", "PICTURE WORDS"), Language.IT))
    }

    @Test fun questionKindLabelIsItalianOnlyForItalianUi() {
        val kind = Text("FRAGE", "QUESTION")
        assertEquals("DOMANDA", questionKindLabel(kind, Language.IT))
        assertEquals("DOMANDA", groupCardKindLabel(kind, Language.IT))
        assertEquals("DOMANDA", borderlessKindLabel(kind, Language.IT))
        assertEquals("FRAGE", questionKindLabel(kind, Language.DE))
        assertEquals("QUESTION", questionKindLabel(kind, Language.EN))
        assertEquals("QUESTION", questionKindLabel(kind, Language.FR))
    }

    @Test fun frenchSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertFalse(type.title.fr.isNullOrBlank())
            assertFalse(type.explanation.fr.isNullOrBlank())
            assertEquals(type.title.fr!!.uppercase(java.util.Locale.FRENCH), groupCardKindLabel(type.kind, Language.FR))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Choisis Alice ou Bob comme partenaire :", groupPartnerPrompt(listOf("Alice", "Bob"), Language.FR))
        assertEquals("Choisis Alice comme partenaire :", groupPartnerPrompt(listOf("Alice"), Language.FR))
        assertEquals("EXPRESSION", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.FR))
    }

    @Test fun spanishSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertFalse(type.title.es.isNullOrBlank())
            assertFalse(type.explanation.es.isNullOrBlank())
            assertEquals(type.title.es!!.uppercase(java.util.Locale.forLanguageTag("es")), groupCardKindLabel(type.kind, Language.ES))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Elige a Ana o Luis para formar pareja:", groupPartnerPrompt(listOf("Ana", "Luis"), Language.ES))
        assertEquals("Elige a Ana para formar pareja:", groupPartnerPrompt(listOf("Ana"), Language.ES))
        assertEquals("PREGUNTA", questionKindLabel(Text("FRAGE", "QUESTION"), Language.ES))
        assertEquals("EXPRESIÓN", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.ES))
        assertEquals("CAMBIO DE PERSPECTIVA", borderlessKindLabel(Text("PERSPEKTIVWECHSEL", "A DIFFERENT PERSPECTIVE"), Language.ES))
    }

    @Test fun dutchSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertTrue(groupCardHelpTitle(type, Language.NL).isNotBlank())
            assertTrue(groupCardHelpExplanation(type, Language.NL).isNotBlank())
            assertEquals(groupCardHelpTitle(type, Language.NL).uppercase(java.util.Locale.forLanguageTag("nl")), groupCardKindLabel(type.kind, Language.NL))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Kies Anna of Bram als partner:", groupPartnerPrompt(listOf("Anna", "Bram"), Language.NL))
        assertEquals("Kies Anna als partner:", groupPartnerPrompt(listOf("Anna"), Language.NL))
        assertEquals("VRAAG", questionKindLabel(Text("FRAGE", "QUESTION"), Language.NL))
        assertEquals("UITDRUKKING", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.NL))
    }

    @Test fun polishSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertTrue(groupCardHelpTitle(type, Language.PL).isNotBlank())
            assertTrue(groupCardHelpExplanation(type, Language.PL).isNotBlank())
            assertEquals(groupCardHelpTitle(type, Language.PL).uppercase(java.util.Locale.forLanguageTag("pl")), groupCardKindLabel(type.kind, Language.PL))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Wybierz osobę do pary: Anna lub Marek", groupPartnerPrompt(listOf("Anna", "Marek"), Language.PL))
        assertEquals("Wybierz osobę do pary: Anna", groupPartnerPrompt(listOf("Anna"), Language.PL))
        assertEquals("PYTANIE", questionKindLabel(Text("FRAGE", "QUESTION"), Language.PL))
        assertEquals("WYRAŻENIE", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.PL))
    }

    @Test fun portugueseSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertTrue(groupCardHelpTitle(type, Language.PT).isNotBlank())
            assertTrue(groupCardHelpExplanation(type, Language.PT).isNotBlank())
            assertEquals(groupCardHelpTitle(type, Language.PT).uppercase(java.util.Locale.forLanguageTag("pt-PT")), groupCardKindLabel(type.kind, Language.PT))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Escolhe Ana ou Luís para fazer par:", groupPartnerPrompt(listOf("Ana", "Luís"), Language.PT))
        assertEquals("Escolhe Ana para fazer par:", groupPartnerPrompt(listOf("Ana"), Language.PT))
        assertEquals("PERGUNTA", questionKindLabel(Text("FRAGE", "QUESTION"), Language.PT))
        assertEquals("EXPRESSÃO", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.PT))
    }

    @Test fun czechSpecialLabelsPreserveInternalKinds() {
        GroupCardType.entries.forEach { type ->
            assertTrue(groupCardHelpTitle(type, Language.CS).isNotBlank())
            assertTrue(groupCardHelpExplanation(type, Language.CS).isNotBlank())
            assertEquals(groupCardHelpTitle(type, Language.CS).uppercase(java.util.Locale.forLanguageTag("cs")), groupCardKindLabel(type.kind, Language.CS))
            assertEquals(Text(type.title.de.uppercase(), type.title.en.uppercase()), type.kind)
        }
        assertEquals("Vyber si do dvojice: Anna nebo Petr", groupPartnerPrompt(listOf("Anna", "Petr"), Language.CS))
        assertEquals("Vyber si do dvojice: Anna", groupPartnerPrompt(listOf("Anna"), Language.CS))
        assertEquals("OTÁZKA", questionKindLabel(Text("FRAGE", "QUESTION"), Language.CS))
        assertEquals("RČENÍ", borderlessKindLabel(Text("REDEWENDUNG", "EXPRESSION"), Language.CS))
    }

    @Test fun borderlessIncludesReviewedQuestionsAndAvailableSpecialCards() {
        assertEquals(206, interculturalDeck.cards.size)
        listOf(borderlessItalian, borderlessFrench, borderlessSpanish, borderlessDutch, borderlessPolish, borderlessPortuguese, borderlessCzech).forEach { translations ->
            assertEquals(BORDERLESS_BASE_CARD_COUNT, translations.size)
            assertTrue(translations.all { it.isNotBlank() })
        }
        listOf(BorderlessAdditional.de, BorderlessAdditional.en, BorderlessAdditional.it, BorderlessAdditional.fr, BorderlessAdditional.es, BorderlessAdditional.nl, BorderlessAdditional.pl, BorderlessAdditional.pt, BorderlessAdditional.cs).forEach { translations ->
            assertEquals(115, translations.size)
            assertTrue(translations.all { it.isNotBlank() })
        }
        listOf(BorderlessAdditional.it, BorderlessAdditional.fr, BorderlessAdditional.es, BorderlessAdditional.nl, BorderlessAdditional.pl, BorderlessAdditional.pt, BorderlessAdditional.cs).forEach { translations ->
            translations.forEachIndexed { index, text ->
                assertNotEquals("Untranslated English question at index $index", BorderlessAdditional.en[index], text)
            }
        }
        assertEquals(115, BorderlessAdditional.de.toSet().size)
        assertTrue(BorderlessAdditional.de.none { extra -> interculturalDeck.cards.take(BORDERLESS_BASE_CARD_COUNT).any { it.text.de == extra } })
        val extraFingerprint = java.security.MessageDigest.getInstance("SHA-256")
            .digest(BorderlessAdditional.de.joinToString("\n").toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it.toInt() and 0xff) }
        assertEquals("Update and review all translations when the additional German questions change.", "11e2d4fab787f311cc11da6dfdcfb4f7f39f950f7a951cfb8327091fb363ede5", extraFingerprint)
        BorderlessAdditional.cards.forEachIndexed { index, card ->
            assertEquals(BorderlessAdditional.de[index], card.text.de)
            assertEquals(BorderlessAdditional.en[index], card.text.en)
        }
        listOf(BorderlessSpecial.de, BorderlessSpecial.en, BorderlessSpecial.it, BorderlessSpecial.fr, BorderlessSpecial.es, BorderlessSpecial.nl, BorderlessSpecial.pl, BorderlessSpecial.pt, BorderlessSpecial.cs).forEach { translations ->
            assertEquals(41, translations.size)
            assertTrue(translations.all { it.isNotBlank() })
        }
        val specialFingerprint = java.security.MessageDigest.getInstance("SHA-256")
            .digest(BorderlessSpecial.de.joinToString("\n").toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it.toInt() and 0xff) }
        assertEquals("Update and review special-card translations when the German text changes.", "90767d469dc4469989c0a5812ca5c92687e002c89317252b2c2d238729af63e6", specialFingerprint)
        BorderlessSpecial.cards.forEachIndexed { index, card ->
            val deckIndex = if (index < 3) index + 14 else BORDERLESS_BASE_CARD_COUNT + 115 + index - 3
            assertEquals(card, interculturalDeck.cards[deckIndex])
            val expected = listOf(BorderlessSpecial.de, BorderlessSpecial.en, BorderlessSpecial.it, BorderlessSpecial.fr, BorderlessSpecial.es, BorderlessSpecial.nl, BorderlessSpecial.pl, BorderlessSpecial.pt, BorderlessSpecial.cs)
            BorderlessLanguage.entries.forEachIndexed { languageIndex, language ->
                assertEquals(expected[languageIndex][index], language.question(card, deckIndex))
            }
        }
        val source = interculturalDeck.cards.take(BORDERLESS_BASE_CARD_COUNT).joinToString("\n") { it.text.de }
        val fingerprint = java.security.MessageDigest.getInstance("SHA-256")
            .digest(source.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it.toInt() and 0xff) }
        assertEquals("Update and review the translations when the card order or German text changes.", "26a51f095bd4c53162cb2df047b5bda00ca63ff115132498f9b3fae021d60dcc", fingerprint)
        BorderlessLanguage.entries.forEach { language ->
            interculturalDeck.cards.forEachIndexed { index, card ->
                assertTrue(language.question(card, index).isNotBlank())
            }
        }
        val cards = interculturalDeck.cards
        assertEquals(7, cards.count { it.kind.de == "GEO" })
        assertEquals(cards.filter { it.kind.de == "GEO" }, cards.filter { it.geo })
        assertEquals(6, cards.count { it.kind.de == "SPRACHBILD" && it.image != null })
        assertEquals(borderlessNewPictures, cards.takeLast(3))
        borderlessNewPictures.forEachIndexed { index, card ->
            BorderlessLanguage.entries.forEach { language ->
                assertEquals(language.question(cards[18], 18), language.question(card, cards.size - 3 + index))
            }
        }
        cards.mapNotNull { it.image }.forEach { image ->
            assertTrue(image.author.isNotBlank() && image.sourceUrl.isNotBlank())
            assertTrue(image.license.isNotBlank() && image.licenseUrl.isNotBlank())
        }
        assertEquals(6, cards.count { it.kind.de == "SPRACHKUNDE" })
        assertEquals(9, cards.count { it.kind.de == "ALLTAGSVERGLEICH" })
        assertEquals(8, cards.count { it.kind.de == "MITBRINGSEL" })
        assertEquals(6, cards.count { it.kind.de == "PERSPEKTIVWECHSEL" })
        assertEquals(6, cards.count { it.kind.de == "REDEWENDUNG" })
    }

    @Test fun languageCardsUseWordsFromEachSelectedLanguage() {
        val cards = interculturalDeck.cards.withIndex().filter { it.value.kind.de == "SPRACHKUNDE" }.take(2)
        assertEquals(2, cards.size)
        BorderlessLanguage.entries.forEach { language ->
            val first = language.question(cards[0].value, cards[0].index)
            val second = language.question(cards[1].value, cards[1].index)
            assertTrue(first.startsWith("${language.label}: ${language.languageWords.first}. "))
            assertTrue(second.startsWith("${language.label}: ${language.languageWords.second}. "))
            assertTrue(language.languageWords.first != language.languageWords.second)
        }
    }

    @Test fun borderlessEnglishKeepsReviewedWording() {
        assertEquals("How would you explain to someone what the word “home” means to you?", BorderlessAdditional.en[43])
        assertEquals("What small thoughtful gesture do you appreciate when you're a guest?", BorderlessAdditional.en[97])
        assertEquals("What small souvenir would you choose for someone who has never visited the place where you live?", BorderlessSpecial.en[33])
        assertTrue(BorderlessSpecial.en[3].contains("literal meaning"))
    }

    @Test fun borderlessItalianKeepsReviewedWording() {
        assertTrue(BorderlessSpecial.it[0].endsWith("Indicala sulla mappa."))
        assertTrue(BorderlessSpecial.it[29].contains("Raccontatevi"))
        assertEquals("Quale piccola attenzione ti fa piacere quando sei ospite?", BorderlessAdditional.it[97])
    }

    @Test fun borderlessFrenchKeepsReviewedWording() {
        assertEquals("Comment expliquerais-tu à quelqu’un ce que l’expression « chez-soi » signifie pour toi ?", BorderlessAdditional.fr[43])
        assertTrue(BorderlessSpecial.fr[0].endsWith("Montre-la sur la carte."))
        assertTrue(BorderlessSpecial.fr[29].contains("Racontez-vous"))
        assertTrue(BorderlessSpecial.fr[5].contains("Comparez vos expressions."))
    }

    @Test fun borderlessSpanishKeepsReviewedWording() {
        assertTrue(BorderlessAdditional.es[43].contains("hogar"))
        assertEquals("¿Qué pequeño gesto de atención te alegra cuando estás de visita?", BorderlessAdditional.es[97])
        assertTrue(BorderlessSpecial.es[0].endsWith("Muéstrala en el mapa."))
        assertTrue(BorderlessSpecial.es[29].contains("Contaos"))
    }

    @Test fun borderlessDutchKeepsReviewedWording() {
        assertTrue(BorderlessAdditional.nl[43].contains("thuis"))
        assertEquals("Welk klein gebaar waardeer je als je ergens te gast bent?", BorderlessAdditional.nl[97])
        assertTrue(BorderlessSpecial.nl[0].endsWith("Wijs die aan op de kaart."))
        assertTrue(BorderlessSpecial.nl[29].contains("Vertel elkaar"))
        assertTrue((BorderlessAdditional.nl + BorderlessSpecial.nl).none { it.contains("geboorteland") || it.contains("thuisland") || it.contains('\u200B') })
    }

    @Test fun borderlessPolishKeepsReviewedWording() {
        assertTrue(BorderlessAdditional.pl[43].contains("„dom”"))
        assertEquals("Jaki drobny gest sprawia ci przyjemność, gdy jesteś w gościach?", BorderlessAdditional.pl[97])
        assertTrue(BorderlessSpecial.pl[4].contains("występuje zwierzę"))
        assertTrue(BorderlessSpecial.pl[29].contains("Opowiedzcie sobie"))
        assertTrue((BorderlessAdditional.pl + BorderlessSpecial.pl + borderlessPolish).none { it.contains('\u200B') || it.contains('\uFEFF') })
    }

    @Test fun borderlessPortugueseKeepsReviewedWording() {
        assertTrue(BorderlessAdditional.pt[43].contains("«casa»"))
        assertEquals("Que pequeno gesto te agrada quando estás de visita?", BorderlessAdditional.pt[97])
        assertTrue(BorderlessSpecial.pt[0].endsWith("Mostra-a no mapa."))
        assertTrue(BorderlessSpecial.pt[29].contains("Contem um ao outro"))
        assertTrue((BorderlessAdditional.pt + BorderlessSpecial.pt).none { it.contains("você", ignoreCase = true) })
    }

    @Test fun borderlessCzechKeepsReviewedWording() {
        assertTrue(BorderlessAdditional.cs[43].contains("„domov“"))
        assertEquals("Jaké drobné gesto tě potěší, když jsi někde na návštěvě?", BorderlessAdditional.cs[97])
        assertTrue(BorderlessSpecial.cs[0].endsWith("Ukaž ho na mapě."))
        assertTrue(BorderlessSpecial.cs[29].contains("Povězte si"))
        assertTrue(BorderlessSpecial.cs[5].contains("Porovnejte své výrazy."))
    }

    @Test fun newLanguageCardsUseTheAgreedWordsForEachLanguage() {
        val words = mapOf(
            BorderlessLanguage.DE to listOf("Feierabend", "Torschlusspanik", "Kummerspeck", "Fingerspitzengefühl"),
            BorderlessLanguage.EN to listOf("awkward", "uncanny", "homesick", "gobsmacked"),
            BorderlessLanguage.IT to listOf("abbiocco", "apericena", "meriggiare", "menefreghismo"),
            BorderlessLanguage.FR to listOf("flâner", "bricolage", "esprit de l’escalier", "terroir"),
            BorderlessLanguage.ES to listOf("madrugar", "trasnochar", "friolero", "duende"),
            BorderlessLanguage.NL to listOf("voorpret", "uitbuiken", "naborrelen", "binnenpretje"),
            BorderlessLanguage.PL to listOf("kombinować", "ogarnąć", "doba", "swojski"),
            BorderlessLanguage.PT to listOf("cafuné", "gambiarra", "caprichar", "xodó"),
            BorderlessLanguage.CS to listOf("prozvonit", "těšit se", "šikovný", "zápecník")
        )
        val firstSpecialIndex = BORDERLESS_BASE_CARD_COUNT + BorderlessAdditional.de.size
        words.forEach { (language, expected) ->
            expected.forEachIndexed { slot, word ->
                val index = firstSpecialIndex + 20 + slot
                val card = interculturalDeck.cards[index]
                assertEquals("SPRACHKUNDE", card.kind.de)
                assertTrue(language.question(card, index).startsWith("${language.label}: $word. "))
            }
        }
        val suspiciousCharacter = Regex("[A-Za-z]\\?[A-Za-z]")
        listOf(
            BorderlessAdditional.de, BorderlessAdditional.en, BorderlessAdditional.it, BorderlessAdditional.fr,
            BorderlessAdditional.es, BorderlessAdditional.nl, BorderlessAdditional.pl, BorderlessAdditional.pt, BorderlessAdditional.cs,
            BorderlessSpecial.de, BorderlessSpecial.en, BorderlessSpecial.it, BorderlessSpecial.fr,
            BorderlessSpecial.es, BorderlessSpecial.nl, BorderlessSpecial.pl, BorderlessSpecial.pt, BorderlessSpecial.cs
        ).flatten().forEach { text -> assertFalse("Broken character in: $text", suspiciousCharacter.containsMatchIn(text)) }
    }

    @Test fun duoDeckProfilesHaveThreeValidRatings() {
        listOf(proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck, whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck, deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck, datingSparkDeck).forEach { deck ->
            val profile = requireNotNull(deck.profile)
            assertTrue(listOf(profile.thinking, profile.lightness, profile.depth).all { it in 1..3 })
        }
    }

    @Test fun allCardsHaveBothLanguages() {
        val decks = listOf(proustDeck, philosophyDeck, greatQuestionsDeck, politicalWorldviewsDeck, debateDeck, whatIfDeck, storiesAndGamesDeck, everydayDeck, friendshipDeck, gettingToKnowYouDeck, deeperConnectionDeck, wouldYouRatherDeck, thisOrThatDeck, datingGettingCloserDeck, datingSparkDeck, interculturalDeck) + GroupCategory.entries.map { it.deck }
        decks.forEach { deck ->
            assertTrue(deck.cards.isNotEmpty())
            deck.cards.forEach { card ->
                assertTrue(card.text.de.isNotBlank())
                assertTrue(card.text.en.isNotBlank())
            }
        }
    }

    @Test fun completedDuoDecksHaveItalianCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck)
            .forEach { deck ->
                deck.cards.forEach { card ->
                    assertTrue("Missing Italian text in ${deck.title.de}: ${card.text.de}", !card.text.it.isNullOrBlank())
                }
            }
        assertTrue(philosophyDeck.cards.all { it.kind.it?.startsWith("DOMANDA: ") == true })
        assertEquals("DOMANDA: Epistemologia", questionKindLabel(philosophyDeck.cards[7].kind, Language.IT))
    }

    @Test fun completedDuoDecksHaveSpanishCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing Spanish text in ${deck.title.de}: ${card.text.de}", !card.text.es.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.es?.startsWith("PREGUNTA: ") == true })
        assertEquals("PREGUNTA: Epistemología", questionKindLabel(philosophyDeck.cards[7].kind, Language.ES))
    }

    @Test fun completedDuoDecksHaveFrenchCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing French text in ${deck.title.de}: ${card.text.de}", !card.text.fr.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.fr?.startsWith("QUESTION : ") == true })
        assertEquals("QUESTION : Épistémologie", questionKindLabel(philosophyDeck.cards[7].kind, Language.FR))
    }

    @Test fun completedDuoDecksHaveDutchCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing Dutch text in ${deck.title.de}: ${card.text.de}", !card.text.nl.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.nl?.startsWith("VRAAG: ") == true })
        assertEquals("VRAAG: Kennistheorie", questionKindLabel(philosophyDeck.cards[7].kind, Language.NL))
    }

    @Test fun completedDuoDecksHavePolishCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing Polish text in ${deck.title.de}: ${card.text.de}", !card.text.pl.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.pl?.startsWith("PYTANIE: ") == true })
        assertEquals("PYTANIE: Epistemologia", questionKindLabel(philosophyDeck.cards[7].kind, Language.PL))
    }

    @Test fun completedDuoDecksHavePortugueseCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing Portuguese text in ${deck.title.de}: ${card.text.de}", !card.text.pt.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.pt?.startsWith("PERGUNTA: ") == true })
        assertEquals("PERGUNTA: Epistemologia", questionKindLabel(philosophyDeck.cards[7].kind, Language.PT))
    }

    @Test fun completedDuoDecksHaveCzechCardTexts() {
        listOf(proustDeck, politicalWorldviewsDeck, gettingToKnowYouDeck, everydayDeck, friendshipDeck, datingGettingCloserDeck, whatIfDeck, datingSparkDeck, wouldYouRatherDeck, deeperConnectionDeck, debateDeck, storiesAndGamesDeck, thisOrThatDeck, greatQuestionsDeck, philosophyDeck).forEach { deck ->
            deck.cards.forEach { card ->
                assertTrue("Missing Czech text in ${deck.title.de}: ${card.text.de}", !card.text.cs.isNullOrBlank())
            }
        }
        assertTrue(philosophyDeck.cards.all { it.kind.cs?.startsWith("OTÁZKA: ") == true })
        assertEquals("OTÁZKA: Epistemologie", questionKindLabel(philosophyDeck.cards[7].kind, Language.CS))
    }

    @Test fun debateDeckHasAgreedQuestions() {
        assertEquals(35, debateDeck.cards.size)
        assertTrue(debateDeck.allowsShuffle)
        assertEquals("Sollte gemeinnützige Arbeit verpflichtend sein?", debateDeck.cards.first().text.de)
        assertEquals("Sollten bemannte Missionen zum Mars staatlich finanziert werden?", debateDeck.cards.last().text.de)
        assertEquals(35, debateDeck.cards.map { it.text.de }.toSet().size)
    }

    @Test fun politicalWorldviewsDeckHasAgreedQuestions() {
        assertEquals(28, politicalWorldviewsDeck.cards.size)
        assertTrue(politicalWorldviewsDeck.allowsShuffle)
        assertEquals("How much freedom can a society reasonably ask its people to handle?", politicalWorldviewsDeck.cards.first().text.en)
        assertEquals("What role should the state play in culture, education, and media without claiming an official monopoly on interpretation?", politicalWorldviewsDeck.cards.last().text.en)
    }

    @Test fun whatIfDeckHasAgreedQuestions() {
        assertEquals(25, whatIfDeck.cards.size)
        assertTrue(whatIfDeck.cards[4].text.de.contains("Bösewichtrolle"))
        assertTrue(whatIfDeck.cards[7].text.de.contains("und welches besonders schlimm?"))
        assertEquals(3, requireNotNull(whatIfDeck.profile).lightness)
    }

    @Test fun storiesAndGamesDeckHasAgreedQuestions() {
        assertEquals(30, storiesAndGamesDeck.cards.size)
        assertTrue(storiesAndGamesDeck.allowsShuffle)
        assertEquals("Welche Art von Geschichten zieht dich immer wieder an?", storiesAndGamesDeck.cards.first().text.de)
        assertEquals("Mit welchem Schriftsteller oder Regisseur würdest du gerne einmal streiten über eine Entscheidung, die er in seinem Werk getroffen hat?", storiesAndGamesDeck.cards[22].text.de)
        assertEquals("Wenn ihr gemeinsam eine Geschichte erfinden würdet: Womit müsste sie anfangen?", storiesAndGamesDeck.cards.last().text.de)
    }

    @Test fun everydayDeckHasAgreedQuestions() {
        assertEquals(25, everydayDeck.cards.size)
        assertEquals(DeckProfile(thinking = 1, lightness = 3, depth = 2), everydayDeck.profile)
    }

    @Test fun retroLiftDecksHaveAgreedQuestions() {
        assertEquals(32, gettingToKnowYouDeck.cards.size)
        assertFalse(gettingToKnowYouDeck.allowsShuffle)
        assertEquals(30, wouldYouRatherDeck.cards.size)
        assertTrue(wouldYouRatherDeck.allowsShuffle)
        assertEquals("Welcher Wochentag hat für dich die beste Stimmung und warum?", gettingToKnowYouDeck.cards.first().text.de)
        assertEquals("Bei welchen Themen hast du in den letzten Jahren deine Meinung komplett geändert?", gettingToKnowYouDeck.cards[29].text.de)
        assertEquals("An welchem Ort oder in welcher Situation fühlst du dich am meisten bei dir selbst?", gettingToKnowYouDeck.cards[30].text.de)
        assertEquals("Welchen Ratschlag würdest du deinem jüngeren Ich heute geben?", gettingToKnowYouDeck.cards.last().text.de)
        assertEquals(32, gettingToKnowYouDeck.cards.map { it.text.de }.toSet().size)
        assertTrue(wouldYouRatherDeck.cards[26].text.de.contains("private Köchin"))
        assertTrue(wouldYouRatherDeck.cards[29].text.de.contains("quakende Enten"))
        assertEquals(70, thisOrThatDeck.cards.size)
        assertTrue(thisOrThatDeck.allowsShuffle)
        assertEquals("Pizza oder Pasta?", thisOrThatDeck.cards[39].text.de)
        assertEquals("Karten oder Würfel?", thisOrThatDeck.cards[49].text.de)
        assertEquals("Sonnenbrille oder Hut?", thisOrThatDeck.cards.last().text.de)
        assertEquals(thisOrThatDeck.cards.size, thisOrThatDeck.cards.map { it.text.de }.toSet().size)
        assertEquals(thisOrThatDeck.cards.size, thisOrThatDeck.cards.map { it.text.en }.toSet().size)
    }

    @Test fun deeperConnectionDeckPreservesAgreedOrder() {
        assertEquals(32, deeperConnectionDeck.cards.size)
        assertFalse(deeperConnectionDeck.allowsShuffle)
        assertEquals("Was beschäftigt dich gerade auf eine gute Weise?", deeperConnectionDeck.cards.first().text.de)
        assertEquals("Welches Land oder Gegend willst du unbedingt noch bereisen?", deeperConnectionDeck.cards[3].text.de)
        assertEquals("Wobei fällt es dir schwer, andere um Hilfe zu bitten?", deeperConnectionDeck.cards[25].text.de)
        assertEquals("Welches konkrete Vorhaben könnten wir in den nächsten Wochen gemeinsam anstoßen?", deeperConnectionDeck.cards.last().text.de)
    }

    @Test fun friendshipDeckPreservesAgreedOrder() {
        assertEquals(25, friendshipDeck.cards.size)
        assertFalse(friendshipDeck.allowsShuffle)
        assertEquals("Wann haben wir uns das letzte Mal gesehen?", friendshipDeck.cards.first().text.de)
        assertEquals("Gab es einen Moment, in dem du dich von mir nicht verstanden gefühlt hast?", friendshipDeck.cards[18].text.de)
        assertEquals("Wenn wir in ein paar Jahren auf unsere Freundschaft zurückblicken: Was hoffst du, bis dahin gemeinsam erlebt zu haben?", friendshipDeck.cards.last().text.de)
    }

    @Test fun datingDeckPreservesAgreedOrder() {
        assertEquals(20, datingGettingCloserDeck.cards.size)
        assertFalse(datingGettingCloserDeck.allowsShuffle)
        assertEquals(1, datingGettingCloserDeck.cards.count { it.text.de == "Was macht jemanden für dich interessant?" })
        assertEquals("Wie verbringst du einen freien Abend am liebsten?", datingGettingCloserDeck.cards.first().text.de)
        assertEquals("Was würdest du gerne noch mit mir unternehmen oder worüber würdest du gerne weiterreden?", datingGettingCloserDeck.cards.last().text.de)
    }

    @Test fun datingSparkDeckPreservesAgreedOrder() {
        assertEquals(20, datingSparkDeck.cards.size)
        assertFalse(datingSparkDeck.allowsShuffle)
        assertEquals("Was ist eine kleine Sache aus deinem Alltag, die dir gerade richtig gut tut?", datingSparkDeck.cards.first().text.de)
        assertEquals("Wenn wir den Abend nicht nach Plan beenden müssten: Was wäre dein nächster Zug?", datingSparkDeck.cards.last().text.de)
    }

    @Test fun greatQuestionsHaveCompleteBilingualContext() {
        assertEquals(33, greatQuestionsDeck.cards.size)
        greatQuestionsDeck.cards.forEach { card ->
            val details = requireNotNull(card.details)
            assertTrue(details.source.de.isNotBlank())
            assertTrue(details.source.en.isNotBlank())
            assertTrue(details.context.de.isNotBlank())
            assertTrue(details.context.en.isNotBlank())
            assertTrue(details.url.startsWith("https://"))
        }
        assertEquals("Können wir uns wirklich in jeden Menschen oder gar Lebewesen hineinversetzen?", greatQuestionsDeck.cards[22].text.de)
        assertEquals("Was in deinem Leben tust du bewusst und was eher aus Gewohnheit?", greatQuestionsDeck.cards[23].text.de)
        assertEquals("Woran merkst du heute, dass dich etwas wirklich anzieht jenseits von dem, was alle anderen bewundern?", greatQuestionsDeck.cards.last().text.de)
    }

    @Test fun greatQuestionsHaveSourcesAndContextsInAllLanguages() {
        greatQuestionsDeck.cards.forEach { card ->
            val details = requireNotNull(card.details)
            listOf(details.source, details.context).forEach { text ->
                listOf(text.de, text.en, text.it, text.fr, text.es, text.nl, text.pl, text.pt, text.cs).forEach {
                    assertFalse("Missing source or context for ${card.text.de}", it.isNullOrBlank())
                }
            }
        }
    }

    @Test fun philosophySelectionHasCompleteUniqueQuestions() {
        assertEquals(111, philosophyDeck.cards.size)
        assertEquals(philosophyDeck.cards.size, philosophyDeck.cards.map { it.text.de }.toSet().size)
        assertTrue(philosophyDeck.cards.all { it.text.de.isNotBlank() && it.text.en.isNotBlank() })
        val categoryCounts = philosophyDeck.cards.groupingBy { it.kind.de }.eachCount()
        assertEquals(listOf(7, 10, 8, 9, 15, 10, 10, 8, 7, 7, 13, 7), categoryCounts.values.toList())
        assertTrue(philosophyDeck.cards.all { it.kind.de.startsWith("FRAGE: ") && it.kind.en.startsWith("QUESTION: ") })
        assertEquals("FRAGE: Erkenntnistheorie", questionKindLabel(philosophyDeck.cards[7].kind, Language.DE))
        assertEquals("QUESTION: Epistemology", questionKindLabel(philosophyDeck.cards[7].kind, Language.EN))
    }

    @Test fun orderContainsEveryCardExactlyOnce() {
        listOf(false, true).forEach { shuffle ->
            assertEquals((0 until 20).toList(), cardOrder(20, shuffle).sorted())
        }
        assertEquals((0 until 20).toList(), cardOrder(20, false))
    }

    @Test fun groupDecksHaveExpectedQuestionsAndSpecialCards() {
        val allMoods = GroupCardType.entries.toSet()
        GroupCategory.entries.forEach { category ->
            val cards = category.deck.cards
            assertEquals(if (category == GroupCategory.SPARKS) 110 else 115, cards.count { it.kind.de == "FRAGE" })
            val questions = cards.filter { it.kind.de == "FRAGE" }.map { it.text.de }
            assertEquals(questions.size, questions.toSet().size)
            val expected = when (category) {
                GroupCategory.WARM_UP -> allMoods - GroupCardType.COMPLIMENT
                GroupCategory.CAMPFIRE -> allMoods - GroupCardType.ROLE
                GroupCategory.SPARKS -> allMoods
            }
            assertEquals(expected, allMoods.filter { type -> cards.any { it.kind == type.kind } }.toSet())
            assertFalse(cards.any { it.kind.de == "GESCHICHTE TEILEN" })
            cards.mapNotNull { it.groupFlow as? GroupFlow.Role }.forEach { role ->
                assertTrue(role.choices.size >= 2)
                assertTrue(role.choices.all { it.de.isNotBlank() && it.en.isNotBlank() })
            }
        }
    }

    @Test fun groupDecksContainRevisedPromptsAndHandoffInstructions() {
        assertEquals("Was kaufst du dauernd im Supermarkt, obwohl es nicht auf deiner Liste steht?", GroupCategory.WARM_UP.deck.cards[1].text.de)
        assertTrue(GroupCategory.CAMPFIRE.deck.cards.any { it.text.de.contains("voll Erstaunen auf die Erde") })
        assertTrue(GroupCategory.SPARKS.deck.cards.any { it.text.de.contains("ein Social-Network-Profil") })
        assertTrue(GroupCategory.SPARKS.deck.cards.any { it.text.de == "Mach einer der beiden Personen, die dir gegenübersitzen, ein Kompliment." })
        val sparksRoles = GroupCategory.SPARKS.deck.cards.mapNotNull { it.groupFlow as? GroupFlow.Role }
        assertEquals(4, sparksRoles.size)
        assertTrue(sparksRoles.all { role -> role.choices.any { it.de.contains("Liebesszene") } })
        assertEquals(2, sparksRoles.count { role -> role.choices.any { it.de.contains("deine Eltern") } })
        GroupCategory.entries.forEach { category ->
            val pass = category.deck.cards.single { it.kind == GroupCardType.PASS.kind }
            assertEquals("Such eine Person aus, die die nächste Frage beantwortet. Die Runde wird bei ihr fortgesetzt. Du kannst aussetzen.", pass.text.de)
        }
    }

    @Test fun warmUpAdditionalFollowUpsUseExistingQuestions() {
        val cards = GroupCategory.WARM_UP.deck.cards
        val followUps = cards.mapNotNull { it.groupFlow as? GroupFlow.FollowUp }
        assertEquals(6, followUps.size)
        followUps.forEach { flow ->
            assertEquals(1, cards.count { it.kind.de == "FRAGE" && it.text == flow.previousQuestion })
        }
        assertEquals(5, cards.count { it.groupFlow is GroupFlow.Role })
    }

    @Test fun groupCardsAndFlowsHaveAllTranslations() {
        fun check(text: Text) {
            listOf(text.en, text.it, text.fr, text.es, text.nl, text.pl, text.pt, text.cs).forEach {
                assertTrue("Missing translation for: ${text.de}", !it.isNullOrBlank())
            }
        }
        GroupCategory.entries.forEach { category ->
            category.deck.cards.forEach { card ->
                check(card.text)
                when (val flow = card.groupFlow) {
                    is GroupFlow.FollowUp -> check(flow.previousQuestion)
                    is GroupFlow.Role -> flow.choices.forEach(::check)
                    null -> Unit
                }
            }
        }
    }

    @Test fun campfireAdditionalFollowUpsUseExistingQuestions() {
        val cards = GroupCategory.CAMPFIRE.deck.cards
        val followUps = cards.mapNotNull { it.groupFlow as? GroupFlow.FollowUp }
        assertEquals(5, followUps.size)
        followUps.forEach { flow ->
            assertEquals(1, cards.count { it.kind.de == "FRAGE" && it.text == flow.previousQuestion })
        }
    }

    @Test fun sparksAdditionalFollowUpsUseExistingQuestions() {
        val cards = GroupCategory.SPARKS.deck.cards
        val followUps = cards.mapNotNull { it.groupFlow as? GroupFlow.FollowUp }
        assertEquals(6, followUps.size)
        followUps.forEach { flow ->
            assertEquals(1, cards.count { it.kind.de == "FRAGE" && it.text == flow.previousQuestion })
        }
    }

    @Test fun groupNamesFollowDirectionAndOfferOtherParticipants() {
        assertEquals(1, nextGroupMember(0, 1, 3))
        assertEquals(2, nextGroupMember(0, -1, 3))
        assertEquals(0, nextGroupMember(0, -1, 1))
        assertTrue(groupPartnerOptions(1, 0).isEmpty())
        assertEquals(listOf(1), groupPartnerOptions(2, 0))
        repeat(20) {
            val options = groupPartnerOptions(4, 1)
            assertEquals(2, options.size)
            assertEquals(2, options.distinct().size)
            assertFalse(options.contains(1))
        }
    }

    @Test fun groupTurnContinuesFromPassTargetInReversedDirection() {
        val question = Text("FRAGE", "QUESTION")
        val reversed = GroupTurn().advance(4, GroupCardType.REVERSE.kind, null)
        assertEquals(GroupTurn(member = 3, direction = -1), reversed)

        val passed = reversed.advance(4, GroupCardType.PASS.kind, passTarget = 1)
        assertEquals(GroupTurn(member = 1, direction = -1), passed)
        assertEquals(GroupTurn(member = 0, direction = -1), passed.advance(4, question, null))
        assertEquals(GroupTurn(member = 3, direction = -1), GroupTurn(0, -1).advance(4, question, null))
    }

    @Test fun groupHandoffsHandleRoundsWithZeroOrOneName() {
        val firstTurn = GroupTurn()
        assertEquals(firstTurn, firstTurn.advance(0, GroupCardType.PASS.kind, null))
        assertEquals(firstTurn, firstTurn.advance(0, GroupCardType.REVERSE.kind, null))
        assertEquals(firstTurn, firstTurn.advance(1, GroupCardType.PASS.kind, passTarget = 0))
        assertEquals(GroupTurn(member = 0, direction = -1), firstTurn.advance(1, GroupCardType.REVERSE.kind, null))
    }

    @Test fun partnerPromptNamesTheChoices() {
        assertEquals("Choose lara or marua as your partner:", groupPartnerPrompt(listOf("lara", "marua"), Language.EN))
        assertEquals("Wähle lara oder marua als Partner:", groupPartnerPrompt(listOf("lara", "marua"), Language.DE))
        assertEquals("Scegli lara o marua come partner:", groupPartnerPrompt(listOf("lara", "marua"), Language.IT))
        assertEquals("Scegli lara come partner:", groupPartnerPrompt(listOf("lara"), Language.IT))
        assertEquals("Choose lara as your partner:", groupPartnerPrompt(listOf("lara"), Language.EN))
    }

    @Test fun namedPartnerPromptsCoverSeatingBasedCards() {
        val expected = mapOf(GroupCategory.WARM_UP to 4, GroupCategory.CAMPFIRE to 6, GroupCategory.SPARKS to 12)
        expected.forEach { (category, count) ->
            val tasks = category.deck.cards.mapNotNull(::groupNamedTask)
            assertEquals(count, tasks.size)
            assertTrue(tasks.all { it.de.isNotBlank() && it.en.isNotBlank() })
        }
        val freeChoice = GroupCategory.CAMPFIRE.deck.cards.first { it.text.de.startsWith("Wähle jemanden, mit dem") }
        assertNull(groupNamedTask(freeChoice))
    }

    @Test fun shuffledGroupRoundsKeepFollowUpsAndHandoffsWithTheirQuestions() {
        GroupCategory.entries.forEach { category ->
            val cards = category.deck.cards
            repeat(20) {
                val order = groupOrder(cards)
                assertEquals(cards.indices.toList(), order.sorted())
                order.map(cards::get).forEachIndexed { index, card ->
                    val flow = card.groupFlow
                    if (flow is GroupFlow.FollowUp) {
                        assertEquals(flow.previousQuestion, cards[order[index - 1]].text)
                    }
                    if (card.kind == GroupCardType.REVERSE.kind || card.kind == GroupCardType.PASS.kind) {
                        assertEquals("FRAGE", cards[order[index + 1]].kind.de)
                    }
                }
            }
        }
    }
}
