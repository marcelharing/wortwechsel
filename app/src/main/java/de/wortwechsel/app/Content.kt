package de.wortwechsel.app

enum class Language(val label: String) {
    DE("Deutsch"),
    EN("English"),
    IT("Italiano"),
    FR("Français"),
    ES("Español"),
    NL("Nederlands"),
    PL("Polski"),
    PT("Português"),
    CS("Čeština")
}

data class Text(val de: String, val en: String, val it: String? = null, val fr: String? = null, val es: String? = null, val nl: String? = null, val pl: String? = null, val pt: String? = null, val cs: String? = null) {
    operator fun get(language: Language): String = when (language) {
        Language.EN -> en
        Language.IT -> it ?: de
        Language.FR -> fr ?: de
        Language.ES -> es ?: de
        Language.NL -> nl ?: de
        Language.PL -> pl ?: de
        Language.PT -> pt ?: de
        Language.CS -> cs ?: de
        else -> de
    }
}

internal fun questionKindLabel(kind: Text, language: Language): String =
    if (kind == Text("FRAGE", "QUESTION")) when (language) {
        Language.IT -> "DOMANDA"
        Language.FR -> "QUESTION"
        Language.ES -> "PREGUNTA"
        Language.NL -> "VRAAG"
        Language.PL -> "PYTANIE"
        Language.PT -> "PERGUNTA"
        Language.CS -> "OTÁZKA"
        else -> kind[language]
    } else kind[language]

data class CardContext(val source: Text, val context: Text, val url: String)
data class CardImage(val resource: Int, val title: String, val author: String, val sourceUrl: String, val license: String, val licenseUrl: String)
data class Card(
    val text: Text,
    val kind: Text = Text("FRAGE", "QUESTION"),
    val details: CardContext? = null,
    val groupFlow: GroupFlow? = null,
    val image: CardImage? = null,
    val geo: Boolean = false
)
data class DeckProfile(val thinking: Int, val lightness: Int, val depth: Int) {
    init {
        require(listOf(thinking, lightness, depth).all { it in 1..3 })
    }
}
data class Deck(val title: Text, val description: Text, val cards: List<Card>, val allowsShuffle: Boolean = true, val profile: DeckProfile? = null)

private fun q(de: String, en: String) = Card(Text(de, en))
private fun activity(de: String, en: String, typeDe: String, typeEn: String) =
    Card(Text(de, en), Text(typeDe, typeEn), geo = typeDe == "GEO")

// Original prompts and translations written for this app.
enum class GroupCategory(val deck: Deck) {
    WARM_UP(Deck(
        Text("Aufwärmen", "Warm-up", "Rompere il ghiaccio", "Briser la glace", "Romper el hielo", "Opwarmen", "Na rozgrzewkę", "Quebrar o gelo", "Na rozehřátí"),
        Text("Lockere Fragen zum Ankommen und Kennenlernen.", "Easy questions to settle in and get acquainted.", "Domande leggere per sentirsi a proprio agio e conoscersi.", "Des questions légères pour se mettre à l’aise et faire connaissance.", "Preguntas ligeras para entrar en confianza y conocerse.", "Luchtige vragen om op je gemak te raken en elkaar te leren kennen.", "Lekkie pytania na początek i na lepsze poznanie się.", "Perguntas leves para descontrair e conhecer melhor as outras pessoas.", "Nenucené otázky na začátek a vzájemné seznámení."),
        warmUpCards
    )),
    CAMPFIRE(Deck(
        Text("Lagerfeuer", "Campfire", "Intorno al fuoco", "Autour du feu", "Alrededor de la hoguera", "Kampvuur", "Przy ognisku", "À volta da fogueira", "U táboráku"),
        Text("Persönliche Geschichten, die man gern in der Runde teilt.", "Personal stories you might enjoy sharing with the group.", "Storie personali da condividere volentieri con il gruppo.", "Des histoires personnelles que l’on aime partager en groupe.", "Historias personales para compartir en grupo.", "Persoonlijke verhalen om met de groep te delen.", "Osobiste historie, którymi warto podzielić się z grupą.", "Histórias pessoais para partilhar em grupo.", "Osobní příběhy, o které se můžete podělit ve skupině."),
        campfireCards
    )),
    SPARKS(Deck(
        Text("Funkenflug", "Sparks", "Scintille", "Étincelles", "Chispas", "Vonken", "Iskry", "Faíscas", "Jiskření"),
        Text("Freche Partyfragen mit Humor und ein bisschen Knistern.", "Cheeky party questions with humor and a little flirtation.", "Domande maliziose da festa, con umorismo e un pizzico di flirt.", "Des questions espiègles pour animer la soirée, avec de l’humour et un soupçon de flirt.", "Preguntas atrevidas para animar la fiesta, con humor y un toque de coqueteo.", "Ondeugende feestvragen met humor en een vleugje spanning.", "Zabawne i odważne pytania na imprezę, z odrobiną flirtu.", "Perguntas atrevidas para animar a festa, com humor e um toque de flirt.", "Odvážné otázky na večírek s humorem a trochou flirtování."),
        sparksCards
    )
    );
}

val interculturalDeck = Deck(
    Text("Grenzenlos", "Across Borders", "Senza confini", "Sans frontières", "Sin fronteras", "Grenzeloos", "Bez granic", "Sem fronteiras", "Bez hranic"),
    Text(
        "In diesem Modus könnt ihr euch mit Menschen austauschen, die eine andere Muttersprache sprechen. Lernt dabei ihren Alltag, ihre Sprache und ihre Herkunft kennen.",
        "In this mode, you can connect with people who speak a different native language. Get to know their everyday lives, language, and background.",
        "In questa modalità potete confrontarvi con persone che parlano una lingua madre diversa dalla vostra. Scoprite la loro vita quotidiana, la loro lingua e le loro origini.",
        "Dans ce mode, vous pouvez échanger avec des personnes dont la langue maternelle est différente de la vôtre. Découvrez leur quotidien, leur langue et leurs origines.",
        "En este modo podéis conversar con personas que hablan otra lengua materna. Descubrid su vida cotidiana, su idioma y sus orígenes.",
        "In deze spelvorm kun je praten met mensen die een andere moedertaal spreken. Ontdek hun dagelijks leven, hun taal en waar ze vandaan komen.",
        "W tym trybie możecie rozmawiać z osobami, których język ojczysty jest inny niż wasz. Poznajcie ich codzienne życie, język i pochodzenie.",
        "Neste modo, podem conversar com pessoas que têm outra língua materna. Descubram o seu dia a dia, a sua língua e as suas origens.",
        "V tomto režimu si můžete povídat s lidmi, jejichž mateřský jazyk se liší od vašeho. Poznejte jejich každodenní život, jazyk a původ."
    ),
    listOf(
        q("Was gehört für dich zu einem guten Frühstück?", "What makes a good breakfast for you?"),
        q("Welche kleine Alltagsregel findest du seltsam?", "What little everyday rule do you find strange?"),
        q("Welches Essen würdest du jemandem gerne zeigen?", "What food would you like to introduce someone to?"),
        q("Welche Gewohnheit hat dich an einem anderen Ort überrascht?", "What habit surprised you in another place?"),
        q("Welches Wort in deiner Sprache magst du besonders?", "What word in your language do you especially like?"),
        q("Welches Klischee über einen Ort, den du kennst, findest du zutreffend – und welches nicht?", "What stereotype about a place you know rings true to you, and what doesn't?"),
        q("Was machst du gerne, wenn du Besuch bekommst?", "What do you like to do when you have guests?"),
        q("Welches kleine Detail erinnert dich an einen Ort, den du magst?", "What small detail reminds you of a place you like?"),
        activity("Übersetze eine Redewendung wörtlich. Die andere Person rät, was sie bedeutet.", "Translate an expression literally. The other person guesses what it means.", "REDEWENDUNG", "EXPRESSION"),
        activity("Erzähle drei Dinge über dich. Eines ist erfunden – die andere Person rät.", "Share three things about yourself. One is made up; the other person guesses.", "DREI AUSSAGEN", "THREE STATEMENTS"),
        activity("Erfindet ein Gericht aus euren beiden Lieblingszutaten. Wie heißt es?", "Invent a dish using both your favorite ingredients. What is it called?", "ZUSAMMEN", "TOGETHER"),
        q("Welche Sache wird an einem Ort, den du kennst, anders gefeiert als anderswo?", "What is celebrated differently in a place you know?"),
        q("Welches Lied verbindest du mit einem besonderen Ort?", "What song do you associate with a special place?"),
        activity("Nenne drei Gerichte, die du magst. Die andere Person rät, welches du selbst kochen kannst.", "Name three dishes you like. The other person guesses which one you can cook.", "RATEN", "GUESS"),
        BorderlessSpecial.cards[0],
        BorderlessSpecial.cards[1],
        BorderlessSpecial.cards[2],
        Card(Text("Wie heißt der Gegenstand in der Hand der Person in eurer jeweiligen Sprache?", "What is the object in the person's hand called in each of your languages?"), Text("SPRACHBILD", "PICTURE WORDS"), image = CardImage(
            R.drawable.sprachbild_fliegenklatsche, "1977-07 Fuengirola SP - Wim en Yolanda Lippens op muggenjacht", "Yolandal",
            "https://commons.wikimedia.org/wiki/File:1977-07_Fuengirola_SP_-_Wim_en_Yolanda_Lippens_op_muggenjacht.jpg", "CC BY 4.0", "https://creativecommons.org/licenses/by/4.0/"
        )),
        Card(Text("Wie heißt das Abgebildete in eurer jeweiligen Sprache?", "What is the object in the picture called in each of your languages?"), Text("SPRACHBILD", "PICTURE WORDS"), image = CardImage(
            R.drawable.sprachbild_puempel, "Plunger (13749016464)", "Tim Reckmann",
            "https://commons.wikimedia.org/wiki/File:Plunger_(13749016464).jpg", "CC BY 2.0", "https://creativecommons.org/licenses/by/2.0/"
        )),
        Card(Text("Wie heißt das Abgebildete in eurer jeweiligen Sprache?", "What is the object in the picture called in each of your languages?"), Text("SPRACHBILD", "PICTURE WORDS"), image = CardImage(
            R.drawable.sprachbild_buerste, "Golden toilet brush — symbol of the protest", "Sergey Korneev",
            "https://commons.wikimedia.org/wiki/File:Golden_toilet_brush_%E2%80%94_symbol_of_the_protest.jpg", "CC BY-SA 4.0", "https://creativecommons.org/licenses/by-sa/4.0/"
        )),
        activity("Deutsch: Fernweh. Erkläre den anderen, was dieses Wort für dich bedeutet. Gibt es ein ähnliches Wort in ihrer Sprache?", "German: Fernweh. Explain to the others what this word means to you. Is there a similar word in their language?", "SPRACHKUNDE", "LANGUAGE"),
        activity("Deutsch: Sehnsucht. Erkläre den anderen, was dieses Wort für dich bedeutet. Gibt es ein ähnliches Wort in ihrer Sprache?", "German: Sehnsucht. Explain to the others what this word means to you. Is there a similar word in their language?", "SPRACHKUNDE", "LANGUAGE"),
        activity("Wie begrüßt ihr Menschen, die ihr gut kennt? Was ist bei euch ähnlich und was verschieden?", "How do you greet people you know well? What is similar and what is different?", "ALLTAGSVERGLEICH", "EVERYDAY COMPARISON"),
        activity("Wie verbringt ihr einen gewöhnlichen freien Tag? Welche Gemeinsamkeiten entdeckt ihr?", "How do you spend a typical day off? What do you have in common?", "ALLTAGSVERGLEICH", "EVERYDAY COMPARISON"),
        activity("Wie läuft es bei euch ab, wenn Freunde oder Familie zu Besuch kommen?", "What happens when friends or family come to visit?", "ALLTAGSVERGLEICH", "EVERYDAY COMPARISON"),
        activity("Welches Getränk aus deinem Alltag würdest du der anderen Person gerne anbieten? Warum gerade dieses?", "What drink from your everyday life would you like to offer the other person? Why that one?", "MITBRINGSEL", "SOMETHING TO SHARE"),
        activity("Welchen kleinen Gegenstand aus deinem Alltag würdest du der anderen Person gerne zeigen? Was erzählt er über dich?", "What small object from your everyday life would you like to show the other person? What does it say about you?", "MITBRINGSEL", "SOMETHING TO SHARE"),
        activity("Was könnte jemanden, der dich zum ersten Mal besucht, an deinem Alltag überraschen?", "What about your everyday life might surprise someone visiting you for the first time?", "PERSPEKTIVWECHSEL", "A DIFFERENT PERSPECTIVE"),
        activity("Welche deiner ganz normalen Gewohnheiten würde dein jüngeres Ich überraschen?", "Which of your everyday habits would surprise your younger self?", "PERSPEKTIVWECHSEL", "A DIFFERENT PERSPECTIVE"),
        activity("Was sollte eine Person wissen, bevor sie zum ersten Mal mit dir einen Tag in deiner Gegend verbringt?", "What should someone know before spending a day with you in your area for the first time?", "PERSPEKTIVWECHSEL", "A DIFFERENT PERSPECTIVE"),
        q("Welcher Geruch erinnert dich an deine Kindheit?", "What smell reminds you of your childhood?"),
        q("Welche kleine Eigenart von dir bringt andere manchmal zum Schmunzeln?", "What little quirk of yours sometimes makes others smile?"),
        q("Welchen Ort in deiner Gegend würdest du jemandem zeigen, der zum ersten Mal dort ist?", "What place in your area would you show someone visiting for the first time?"),
        q("Welche Jahreszeit magst du am liebsten und warum?", "What is your favorite season, and why?"),
        q("Gibt es ein Fest, auf das du dich jedes Jahr freust?", "Is there a celebration you look forward to every year?"),
        q("Welches Geräusch verbindest du mit deinem Zuhause?", "What sound do you associate with home?"),
        q("Worüber kannst du lachen, obwohl du es schon hundertmal gesehen hast?", "What can still make you laugh even though you've seen it a hundred times?"),
        q("Über welches Missverständnis musst du heute noch lachen?", "What misunderstanding still makes you laugh today?"),
        q("Was hat dich an einem Gespräch mit jemandem aus einem anderen Land überrascht?", "What has surprised you in a conversation with someone from another country?"),
        q("Welche Gewohnheit aus deiner Kindheit hast du bis heute behalten?", "What habit from your childhood have you kept to this day?"),
        q("Welches Wort oder welchen Ausdruck in einer anderen Sprache würdest du gerne öfter benutzen?", "What word or expression in another language would you like to use more often?"),
        q("Was machst du, wenn du dich an einem neuen Ort schnell wohlfühlen möchtest?", "What do you do to feel at home quickly in a new place?"),
        q("Welche Geschichte über deine Familie oder deinen Freundeskreis erzählst du gerne?", "What story about your family or friends do you enjoy telling?"),
        q("Wann hast du dich zuletzt an einem fremden Ort überraschend zu Hause gefühlt?", "When did you last feel unexpectedly at home in an unfamiliar place?"),
        q("Welche Kleinigkeit aus deinem Alltag würdest du vermissen, wenn du länger weg wärst?", "What little part of your everyday life would you miss if you were away for a long time?"),
        q("Was möchtest du von einem Ort, den du noch nicht kennst, gerne erfahren?", "What would you like to learn about a place you haven't been to?"),
        activity("Gibt es in euren Sprachen Redewendungen, die dasselbe bedeuten, aber unterschiedliche Bilder verwenden? Vergleicht sie.", "Are there expressions in your languages that mean the same thing but use different imagery? Compare them.", "REDEWENDUNG", "EXPRESSION"),
        activity("Wie zeigt ihr jemandem, dass er bei euch willkommen ist? Vergleicht eure Antworten.", "How do you show someone that they are welcome? Compare your answers.", "ALLTAGSVERGLEICH", "EVERYDAY COMPARISON"),
        activity("Welches Lied aus deinem Alltag würdest du der anderen Person gerne zeigen? Was verbindest du damit?", "What song from your everyday life would you like to share with the other person? What does it mean to you?", "MITBRINGSEL", "SOMETHING TO SHARE"),
        activity("Erfindet zusammen einen Feiertag, den ihr beide gerne feiern würdet. Wie würde er aussehen?", "Invent a holiday together that you would both like to celebrate. What would it be like?", "ZUSAMMEN", "TOGETHER")
    ) + BorderlessAdditional.cards + BorderlessSpecial.cards.drop(3) + borderlessNewPictures
)

fun cardOrder(size: Int, shuffled: Boolean): List<Int> =
    (0 until size).toList().let { if (shuffled) it.shuffled() else it }
