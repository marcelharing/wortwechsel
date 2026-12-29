package de.wortwechsel.app

internal enum class BorderlessLanguage(
    val label: String,
    val preferenceKey: String,
    val selectedByDefault: Boolean = false,
    val languageWords: Pair<String, String>
) {
    DE("Deutsch", "inter_de", true, "Fernweh" to "Sehnsucht"),
    EN("English", "inter_en", true, "serendipity" to "bittersweet"),
    IT("Italiano", "inter_it", languageWords = "sprezzatura" to "magari"),
    FR("Français", "inter_fr", languageWords = "dépaysement" to "retrouvailles"),
    ES("Español", "inter_es", languageWords = "sobremesa" to "estrenar"),
    NL("Nederlands", "inter_nl", languageWords = "gezelligheid" to "uitwaaien"),
    PL("Polski", "inter_pl", languageWords = "załatwić" to "tęsknota"),
    PT("Português", "inter_pt", languageWords = "saudade" to "desenrascanço"),
    CS("Čeština", "inter_cs", languageWords = "lítost" to "pohoda");

    fun question(card: Card, index: Int): String {
        val pictureStart = BORDERLESS_BASE_CARD_COUNT + BorderlessAdditional.de.size + BorderlessSpecial.de.size - 3
        if (index in pictureStart until pictureStart + borderlessNewPictures.size) {
            // These cards use the same wording as the existing generic picture question.
            return question(card, 18)
        }
        val specialIndex = when {
            index in 14..16 -> index - 14
            index >= BORDERLESS_BASE_CARD_COUNT + BorderlessAdditional.de.size ->
                index - BORDERLESS_BASE_CARD_COUNT - BorderlessAdditional.de.size + 3
            else -> null
        }
        if (specialIndex != null) {
            return when (this) {
                DE -> BorderlessSpecial.de[specialIndex]
                EN -> BorderlessSpecial.en[specialIndex]
                IT -> BorderlessSpecial.it[specialIndex]
                FR -> BorderlessSpecial.fr[specialIndex]
                ES -> BorderlessSpecial.es[specialIndex]
                NL -> BorderlessSpecial.nl[specialIndex]
                PL -> BorderlessSpecial.pl[specialIndex]
                PT -> BorderlessSpecial.pt[specialIndex]
                CS -> BorderlessSpecial.cs[specialIndex]
            }
        }
        if (index >= BORDERLESS_BASE_CARD_COUNT) {
            val extraIndex = index - BORDERLESS_BASE_CARD_COUNT
            return when (this) {
                DE -> BorderlessAdditional.de[extraIndex]
                EN -> BorderlessAdditional.en[extraIndex]
                IT -> BorderlessAdditional.it[extraIndex]
                FR -> BorderlessAdditional.fr[extraIndex]
                ES -> BorderlessAdditional.es[extraIndex]
                NL -> BorderlessAdditional.nl[extraIndex]
                PL -> BorderlessAdditional.pl[extraIndex]
                PT -> BorderlessAdditional.pt[extraIndex]
                CS -> BorderlessAdditional.cs[extraIndex]
            }
        }
        val translated = when (this) {
            DE -> card.text.de
            EN -> card.text.en
            IT -> borderlessItalian[index]
            FR -> borderlessFrench[index]
            ES -> borderlessSpanish[index]
            NL -> borderlessDutch[index]
            PL -> borderlessPolish[index]
            PT -> borderlessPortuguese[index]
            CS -> borderlessCzech[index]
        }
        if (card.kind.de != "SPRACHKUNDE") return translated
        val word = when (card.text.de.substringBefore(". ")) {
            "Deutsch: Fernweh" -> languageWords.first
            "Deutsch: Sehnsucht" -> languageWords.second
            else -> return translated
        }
        return "$label: $word. ${translated.substringAfter(". ")}"
    }
}

internal const val BORDERLESS_BASE_CARD_COUNT = 50

// These translations follow the order of interculturalDeck.cards.
internal val borderlessItalian = listOf(
    "Che cosa non può mancare in una buona colazione per te?",
    "Quale piccola regola della vita quotidiana trovi strana?",
    "Quale cibo ti piacerebbe far conoscere a qualcuno?",
    "Quale abitudine ti ha sorpreso in un altro luogo?",
    "Quale parola della tua lingua ti piace particolarmente?",
    "Quale luogo comune su un posto che conosci trovi vero e quale no?",
    "Che cosa ti piace fare quando ricevi ospiti?",
    "Quale piccolo dettaglio ti ricorda un luogo che ti piace?",
    "Traduci letteralmente un modo di dire. L'altra persona indovina che cosa significa.",
    "Racconta tre cose su di te. Una è inventata: l'altra persona indovina quale.",
    "Inventate un piatto con i vostri due ingredienti preferiti. Come si chiama?",
    "Che cosa si festeggia in modo diverso in un luogo che conosci rispetto ad altri posti?",
    "Quale canzone associ a un luogo speciale?",
    "Nomina tre piatti che ti piacciono. L'altra persona indovina quale sai cucinare.",
    "Quale regione o provincia del tuo paese è sottovalutata secondo te? Indicala sulla mappa del mondo e spiega perché.",
    "Secondo te, in quale direzione si trovano le maggiori differenze culturali all'interno del tuo paese? Mostra le regioni sulla mappa del mondo e spiega che cosa le distingue.",
    "Quali due regioni del tuo paese mostreresti a qualcuno per illustrarne la diversità? Indicale sulla mappa del mondo e racconta che cosa le rende speciali.",
    "Come si chiama, nelle vostre lingue, l'oggetto che la persona tiene in mano?",
    "Come si chiama l'oggetto raffigurato nelle vostre lingue?",
    "Come si chiama l'oggetto raffigurato nelle vostre lingue?",
    "Tedesco: Fernweh. Spiega agli altri che cosa significa per te questa parola. Ne esiste una simile nella loro lingua?",
    "Tedesco: Sehnsucht. Spiega agli altri che cosa significa per te questa parola. Ne esiste una simile nella loro lingua?",
    "Come salutate le persone che conoscete bene? Che cosa è simile e che cosa è diverso?",
    "Come trascorrete un normale giorno libero? Che cosa avete in comune?",
    "Come si svolgono le cose quando amici o familiari vengono a trovarvi?",
    "Quale bevanda della tua vita quotidiana offriresti volentieri all'altra persona? Perché proprio quella?",
    "Quale piccolo oggetto della tua vita quotidiana ti piacerebbe mostrare all'altra persona? Che cosa racconta di te?",
    "Che cosa potrebbe sorprendere della tua vita quotidiana una persona che ti viene a trovare per la prima volta?",
    "Quale delle tue normali abitudini sorprenderebbe il te stesso di qualche anno fa?",
    "Che cosa dovrebbe sapere una persona prima di trascorrere per la prima volta una giornata con te nella tua zona?",
    "Quale profumo ti ricorda la tua infanzia?",
    "Quale tua piccola stranezza a volte fa sorridere gli altri?",
    "Quale luogo della tua zona mostreresti a chi la visita per la prima volta?",
    "Qual è la tua stagione preferita e perché?",
    "C'è una festa che aspetti con gioia ogni anno?",
    "Quale suono associ alla tua casa?",
    "Che cosa ti fa ridere anche se l'hai già visto cento volte?",
    "Quale malinteso ti fa ancora ridere oggi?",
    "Che cosa ti ha sorpreso in una conversazione con una persona di un altro paese?",
    "Quale abitudine della tua infanzia hai conservato fino a oggi?",
    "Quale parola o espressione di un'altra lingua vorresti usare più spesso?",
    "Che cosa fai per sentirti presto a tuo agio in un posto nuovo?",
    "Quale storia della tua famiglia o dei tuoi amici ti piace raccontare?",
    "Quando è stata l'ultima volta che ti sei sentito sorprendentemente a casa in un luogo sconosciuto?",
    "Quale piccola cosa della tua vita quotidiana ti mancherebbe se stessi via a lungo?",
    "Che cosa vorresti sapere di un luogo che non conosci ancora?",
    "Nelle vostre lingue esistono modi di dire che significano la stessa cosa ma usano immagini diverse? Confrontateli.",
    "Come fate capire a qualcuno che è il benvenuto? Confrontate le vostre risposte.",
    "Quale canzone della tua vita quotidiana vorresti far ascoltare all'altra persona? Che cosa rappresenta per te?",
    "Inventate insieme una festa che vi piacerebbe celebrare. Come sarebbe?"
)
