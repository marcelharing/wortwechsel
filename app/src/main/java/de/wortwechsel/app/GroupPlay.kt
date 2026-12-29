package de.wortwechsel.app

sealed interface GroupFlow {
    data class FollowUp(val previousQuestion: Text) : GroupFlow
    data class Role(val choices: List<Text>) : GroupFlow
}

internal enum class GroupCardType(val title: Text, val explanation: Text) {
    TURNS(Text("Reihum", "Take turns", "A turno", "À tour de rôle", "Por turnos"), Text("Alle sagen nacheinander etwas zur Frage.", "Everyone answers the question in turn.", "Tutti rispondono alla domanda uno dopo l’altro.", "Chacun répond à la question à son tour.", "Cada persona responde a la pregunta por turno.")),
    TOGETHER(Text("Gemeinsam", "Together", "Insieme", "Ensemble", "En común"), Text("Die ganze Gruppe bringt sich frei und ohne feste Reihenfolge ein.", "The whole group contributes freely, in no set order.", "Tutto il gruppo contribuisce liberamente, senza un ordine prestabilito.", "Tout le groupe participe librement, sans ordre imposé.", "Todo el grupo participa libremente, sin seguir un orden fijo.")),
    VOLUNTEERS(Text("Freiwillige vor", "Volunteers", "Chi vuole rispondere?", "Qui veut répondre ?", "¿Quién quiere responder?"), Text("Die Frage geht an die Runde. Wer möchte, meldet sich und antwortet.", "The question goes to the group. Anyone who wants to can volunteer to answer.", "La domanda è rivolta al gruppo. Chi vuole può offrirsi e rispondere.", "La question s’adresse au groupe. Les personnes qui le souhaitent se proposent et répondent.", "La pregunta es para el grupo. Quien quiera puede ofrecerse y responder.")),
    VOTE(Text("Abstimmen", "Vote", "Votazione", "Vote", "Votación"), Text("Alle stimmen über die angegebene Frage ab.", "Everyone votes on the given question.", "Tutti votano sulla domanda indicata.", "Tout le monde vote sur la question indiquée.", "Todo el grupo vota sobre la pregunta indicada.")),
    FOLLOW_UP(Text("Gegenfrage", "Follow-up", "Domanda di approfondimento", "Question en retour", "Pregunta de seguimiento"), Text("Eine Person beantwortet eine Frage. Nach dem Weitergeben sieht die nächste Person die ursprüngliche Frage zusammen mit einer passenden Anschlussaufgabe.", "One person answers a question. After the phone is passed on, the next person sees the original question together with a related follow-up prompt.", "Una persona risponde a una domanda. Dopo che il telefono è stato passato, la persona successiva vede la domanda originale insieme a un’attività collegata.", "Une personne répond à une question. Après le passage du téléphone, la personne suivante voit la question initiale accompagnée d’une activité de suivi.", "Una persona responde a una pregunta. Después de pasar el teléfono, la siguiente persona ve la pregunta original junto con una actividad relacionada.")),
    ROLE(Text("Rolle wählen", "Choose a role", "Scegli un ruolo", "Choisir un rôle", "Elegir un papel"), Text("Wähle eine Rolle oder Bedingung, bevor du die Frage kennst. Gib das Handy weiter. Die nächste Person deckt die Frage auf und beantwortet sie entsprechend.", "Choose a role or condition before seeing the question. Pass the phone. The next person reveals the question and answers accordingly.", "Scegli un ruolo o una condizione prima di conoscere la domanda. Passa il telefono. La persona successiva scopre la domanda e risponde di conseguenza.", "Choisis un rôle ou une condition avant de connaître la question. Passe le téléphone. La personne suivante découvre la question et y répond en conséquence.", "Elige un papel o una condición antes de conocer la pregunta. Pasa el teléfono. La siguiente persona descubre la pregunta y responde según lo elegido.")),
    COMPLIMENT(Text("Kompliment", "Compliment", "Complimento", "Compliment", "Cumplido"), Text("Mach einer ausgewählten Person ein Kompliment. Die Karte kann die Auswahl eingrenzen.", "Give someone a compliment. The card may limit whom you can choose.", "Fai un complimento a una persona a tua scelta. La carta può limitare la scelta.", "Fais un compliment à une personne choisie. La carte peut limiter le choix.", "Haz un cumplido a la persona elegida. La carta puede limitar a quién puedes elegir.")),
    PAIR(Text("Zu zweit", "In pairs", "In coppia", "À deux", "De dos en dos"), Text("Zwei Personen tauschen sich über eine Frage oder Aufgabe aus.", "Two people talk about a question or prompt.", "Due persone si confrontano su una domanda o un’attività.", "Deux personnes échangent autour d’une question ou d’une activité.", "Dos personas hablan sobre una pregunta o actividad.")),
    REVERSE(Text("Richtungswechsel", "Reverse", "Cambio di direzione", "Changement de sens", "Cambio de sentido"), Text("Die Runde geht ab jetzt im anderen Uhrzeigersinn weiter.", "From now on, the round continues in the opposite direction.", "Da questo momento il giro prosegue nella direzione opposta.", "La partie se poursuit désormais dans l’autre sens.", "A partir de ahora, la ronda continúa en sentido contrario.")),
    PASS(Text("Weitergeben", "Pass", "Passa il turno", "Passer le téléphone", "Pasar el teléfono"), Text("Ohne Namen suchst du eine Person aus, die die nächste Frage beantwortet. Sind mehrere Namen eingetragen, wählt die App zufällig eine andere Person. Bei nur einem Namen bleibt diese Person dran. Die Runde wird bei der ausgewählten Person fortgesetzt. Du kannst aussetzen.", "Without names, choose someone to answer the next question. If multiple names have been added, the app randomly selects someone else. If there is only one name, that person goes next. The round continues from the selected person. You can sit this turn out.", "Senza nomi, scegli una persona che risponda alla prossima domanda. Se sono stati inseriti più nomi, l’app sceglie casualmente un’altra persona. Se è stato inserito un solo nome, il turno resta a quella persona. Il giro prosegue dalla persona scelta. Puoi saltare il tuo turno.", "Sans prénoms, choisis une personne qui répondra à la question suivante. Si plusieurs prénoms ont été ajoutés, l’application choisit une autre personne au hasard. S’il n’y a qu’un seul prénom, cette personne continue à jouer. La partie reprend avec la personne choisie. Tu peux passer ton tour.", "Si no habéis añadido nombres, elige a una persona para responder a la siguiente pregunta. Si hay varios nombres, la aplicación elige al azar a otra persona. Si solo hay un nombre, le vuelve a tocar a esa persona. La ronda continúa a partir de la persona elegida. Puedes pasar tu turno."));

    val kind = Text(title.de.uppercase(), title.en.uppercase())

    fun card(de: String, en: String, flow: GroupFlow? = null) = Card(Text(de, en), kind, groupFlow = flow)
}

private val dutchGroupCardHelp = mapOf(
    GroupCardType.TURNS to ("Om de beurt" to "Iedereen beantwoordt de vraag om de beurt."),
    GroupCardType.TOGETHER to ("Samen" to "De hele groep doet vrij mee, zonder vaste volgorde."),
    GroupCardType.VOLUNTEERS to ("Wie wil antwoorden?" to "De vraag is voor de groep. Wie wil, meldt zich en antwoordt."),
    GroupCardType.VOTE to ("Stemmen" to "Iedereen stemt over de vraag op de kaart."),
    GroupCardType.FOLLOW_UP to ("Vervolgvraag" to "Eén persoon beantwoordt een vraag. Na het doorgeven ziet de volgende persoon de oorspronkelijke vraag met een bijpassende vervolgopdracht."),
    GroupCardType.ROLE to ("Kies een rol" to "Kies een rol of voorwaarde voordat je de vraag kent. Geef de telefoon door. De volgende persoon draait de vraag om en antwoordt volgens die keuze."),
    GroupCardType.COMPLIMENT to ("Compliment" to "Geef een gekozen persoon een compliment. De kaart kan aangeven uit wie je mag kiezen."),
    GroupCardType.PAIR to ("Met z’n tweeën" to "Twee personen praten samen over een vraag of opdracht."),
    GroupCardType.REVERSE to ("Richting veranderen" to "De ronde gaat vanaf nu in de andere richting verder."),
    GroupCardType.PASS to ("Doorgeven" to "Zonder namen kies je iemand die de volgende vraag beantwoordt. Als er meerdere namen zijn ingevuld, kiest de app willekeurig een andere persoon. Bij één naam blijft die persoon aan de beurt. De ronde gaat verder vanaf de gekozen persoon. Je kunt je beurt overslaan.")
)

private val polishGroupCardHelp = mapOf(
    GroupCardType.TURNS to ("Po kolei" to "Każda osoba po kolei odpowiada na pytanie."),
    GroupCardType.TOGETHER to ("Razem" to "Cała grupa wypowiada się swobodnie, bez ustalonej kolejności."),
    GroupCardType.VOLUNTEERS to ("Kto chce odpowiedzieć?" to "Pytanie jest do całej grupy. Kto chce, zgłasza się i odpowiada."),
    GroupCardType.VOTE to ("Głosowanie" to "Wszyscy głosują w sprawie podanej na karcie."),
    GroupCardType.FOLLOW_UP to ("Pytanie dodatkowe" to "Jedna osoba odpowiada na pytanie. Po przekazaniu telefonu następna osoba widzi pierwotne pytanie i powiązane z nim zadanie."),
    GroupCardType.ROLE to ("Wybierz rolę" to "Wybierz rolę lub warunek, zanim poznasz pytanie. Przekaż telefon dalej. Następna osoba odkrywa pytanie i odpowiada zgodnie z wyborem."),
    GroupCardType.COMPLIMENT to ("Komplement" to "Powiedz komplement wybranej osobie. Karta może określać, kogo można wybrać."),
    GroupCardType.PAIR to ("We dwoje" to "Dwie osoby rozmawiają o pytaniu lub zadaniu."),
    GroupCardType.REVERSE to ("Zmiana kierunku" to "Od tej chwili runda toczy się w przeciwnym kierunku."),
    GroupCardType.PASS to ("Przekaż dalej" to "Jeśli nie wpisano imion, wybierz osobę, która odpowie na następne pytanie. Jeśli wpisano kilka imion, aplikacja losuje inną osobę. Jeśli wpisano tylko jedno imię, ta osoba pozostaje przy kolejce. Runda toczy się dalej od wybranej osoby. Możesz pominąć swoją kolejkę.")
)

private val portugueseGroupCardHelp = mapOf(
    GroupCardType.TURNS to ("À vez" to "Cada pessoa responde à pergunta na sua vez."),
    GroupCardType.TOGETHER to ("Em conjunto" to "Todo o grupo participa livremente, sem uma ordem fixa."),
    GroupCardType.VOLUNTEERS to ("Quem quer responder?" to "A pergunta é para o grupo. Quem quiser pode oferecer-se para responder."),
    GroupCardType.VOTE to ("Votação" to "Todas as pessoas votam na questão indicada."),
    GroupCardType.FOLLOW_UP to ("Pergunta de seguimento" to "Uma pessoa responde a uma pergunta. Depois de passar o telemóvel, a pessoa seguinte vê a pergunta inicial e uma atividade relacionada."),
    GroupCardType.ROLE to ("Escolher um papel" to "Escolhe um papel ou condição antes de conheceres a pergunta. Passa o telemóvel. A pessoa seguinte vira a pergunta e responde de acordo com a escolha."),
    GroupCardType.COMPLIMENT to ("Elogio" to "Faz um elogio à pessoa escolhida. A carta pode limitar a escolha."),
    GroupCardType.PAIR to ("A dois" to "Duas pessoas conversam sobre uma pergunta ou atividade."),
    GroupCardType.REVERSE to ("Mudar de sentido" to "A partir de agora, a ronda continua no sentido contrário."),
    GroupCardType.PASS to ("Passar o telemóvel" to "Sem nomes, escolhe uma pessoa para responder à pergunta seguinte. Se houver vários nomes, a aplicação escolhe outra pessoa ao acaso. Se houver apenas um nome, essa pessoa mantém a vez. A ronda continua a partir da pessoa escolhida. Podes passar a tua vez.")
)

private val czechGroupCardHelp = mapOf(
    GroupCardType.TURNS to ("Po řadě" to "Každý postupně odpoví na otázku."),
    GroupCardType.TOGETHER to ("Společně" to "Celá skupina se zapojuje volně, bez pevného pořadí."),
    GroupCardType.VOLUNTEERS to ("Kdo chce odpovědět?" to "Otázka je pro celou skupinu. Kdo chce, přihlásí se a odpoví."),
    GroupCardType.VOTE to ("Hlasování" to "Všichni hlasují o otázce na kartě."),
    GroupCardType.FOLLOW_UP to ("Navazující otázka" to "Jedna osoba odpoví na otázku. Po předání telefonu další osoba uvidí původní otázku a související úkol."),
    GroupCardType.ROLE to ("Vybrat roli" to "Vyber roli nebo podmínku dřív, než znáš otázku. Předej telefon dál. Další osoba odkryje otázku a odpoví podle tvé volby."),
    GroupCardType.COMPLIMENT to ("Kompliment" to "Slož vybrané osobě kompliment. Karta může určit, koho smíš vybrat."),
    GroupCardType.PAIR to ("Ve dvou" to "Dvě osoby si povídají o otázce nebo úkolu."),
    GroupCardType.REVERSE to ("Změna směru" to "Od této chvíle hra pokračuje opačným směrem."),
    GroupCardType.PASS to ("Předat dál" to "Bez zadaných jmen vyber osobu, která odpoví na další otázku. Pokud je zadáno více jmen, aplikace náhodně vybere jinou osobu. Je-li zadáno jen jedno jméno, zůstává na řadě tato osoba. Hra pokračuje od vybrané osoby. Svůj tah můžeš vynechat.")
)

internal fun groupCardHelpTitle(type: GroupCardType, language: Language): String =
    when (language) {
        Language.NL -> dutchGroupCardHelp.getValue(type).first
        Language.PL -> polishGroupCardHelp.getValue(type).first
        Language.PT -> portugueseGroupCardHelp.getValue(type).first
        Language.CS -> czechGroupCardHelp.getValue(type).first
        else -> type.title[language]
    }

internal fun groupCardHelpExplanation(type: GroupCardType, language: Language): String =
    when (language) {
        Language.NL -> dutchGroupCardHelp.getValue(type).second
        Language.PL -> polishGroupCardHelp.getValue(type).second
        Language.PT -> portugueseGroupCardHelp.getValue(type).second
        Language.CS -> czechGroupCardHelp.getValue(type).second
        else -> type.explanation[language]
    }

internal fun groupCardKindLabel(kind: Text, language: Language): String {
    val type = GroupCardType.entries.firstOrNull { it.kind == kind }
    if (language == Language.NL && type != null) return groupCardHelpTitle(type, language).uppercase(java.util.Locale.forLanguageTag("nl"))
    if (language == Language.PL && type != null) return groupCardHelpTitle(type, language).uppercase(java.util.Locale.forLanguageTag("pl"))
    if (language == Language.PT && type != null) return groupCardHelpTitle(type, language).uppercase(java.util.Locale.forLanguageTag("pt-PT"))
    if (language == Language.CS && type != null) return groupCardHelpTitle(type, language).uppercase(java.util.Locale.forLanguageTag("cs"))
    return if (language in listOf(Language.IT, Language.FR, Language.ES) && type != null) type.title[language].uppercase(when (language) {
        Language.FR -> java.util.Locale.FRENCH
        Language.ES -> java.util.Locale.forLanguageTag("es")
        else -> java.util.Locale.ITALIAN
    })
    else questionKindLabel(kind, language)
}

private val handoffKinds = setOf(GroupCardType.REVERSE.kind, GroupCardType.PASS.kind)

internal fun groupOrder(cards: List<Card>): List<Int> {
    // Shuffle questions and activities as blocks so a follow-up stays with its question.
    val blocks = cards.indices
        .filter { cards[it].groupFlow !is GroupFlow.FollowUp && cards[it].kind !in handoffKinds }
        .map { index ->
            if (cards.getOrNull(index + 1)?.groupFlow is GroupFlow.FollowUp) listOf(index, index + 1)
            else listOf(index)
        }
        .shuffled()
    // A handoff card always leads straight into an ordinary question.
    val handoffs = cards.indices.filter { cards[it].kind in handoffKinds }.shuffled()
    val destinations = blocks.indices.drop(1)
        .filter { cards[blocks[it].first()].kind == Text("FRAGE", "QUESTION") }
        .shuffled()
        .take(handoffs.size)
        .zip(handoffs)
        .toMap()
    return blocks.flatMapIndexed { index, block -> listOfNotNull(destinations[index]) + block }
}

internal fun nextGroupMember(current: Int, direction: Int, count: Int): Int {
    require(count > 0 && current in 0 until count && direction in listOf(-1, 1))
    return (current + direction + count) % count
}

internal data class GroupTurn(val member: Int = 0, val direction: Int = 1) {
    fun advance(participantCount: Int, kind: Text, passTarget: Int?): GroupTurn {
        if (participantCount == 0) return this

        val nextDirection = if (kind == GroupCardType.REVERSE.kind) -direction else direction
        val nextMember = if (kind == GroupCardType.PASS.kind) requireNotNull(passTarget)
            else nextGroupMember(member, nextDirection, participantCount)
        return GroupTurn(nextMember, nextDirection)
    }
}

internal fun groupPartnerOptions(count: Int, current: Int): List<Int> =
    (0 until count).filter { it != current }.shuffled().take(2)

internal fun groupPartnerPrompt(partners: List<String>, language: Language): String =
    when (language) {
        Language.EN -> "Choose ${partners.joinToString(" or ")} as your partner:"
        Language.IT -> "Scegli ${partners.joinToString(" o ")} come partner:"
        Language.FR -> "Choisis ${partners.joinToString(" ou ")} comme partenaire :"
        Language.ES -> "Elige a ${partners.joinToString(" o ")} para formar pareja:"
        Language.NL -> "Kies ${partners.joinToString(" of ")} als partner:"
        Language.PL -> "Wybierz osobę do pary: ${partners.joinToString(" lub ")}"
        Language.PT -> "Escolhe ${partners.joinToString(" ou ")} para fazer par:"
        Language.CS -> "Vyber si do dvojice: ${partners.joinToString(" nebo ")}"
        else -> "Wähle ${partners.joinToString(" oder ")} als Partner:"
    }

// Only cards whose choice is explicitly based on seating use named suggestions.
internal fun groupNamedTask(card: Card): Text? {
    if (card.kind != GroupCardType.PAIR.kind && card.kind != GroupCardType.COMPLIMENT.kind) return null
    val de = card.text.de
    val en = card.text.en
    if (de.startsWith("Wähle jemanden") && listOf("links", "rechts", "gegenüber").any { de.substringBefore('.').contains(it) }) {
        return Text(de.substringAfter(". "), en.substringAfter(". "))
    }
    return when (de) {
        "Mach einer der beiden Personen, die dir gegenübersitzen, ein Kompliment." ->
            Text("Mach dieser Person ein Kompliment.", "Give this person a compliment.")
        "Mach einer Person gegenüber ein Kompliment, das ein bisschen frech, aber herzlich ist." ->
            Text("Mach dieser Person ein Kompliment, das ein bisschen frech, aber herzlich ist.", "Give this person a compliment that's a little cheeky but heartfelt.")
        "Mach der Person zu deiner Rechten oder Linken ein Kompliment für ihre Stimme oder Art zu erzählen." ->
            Text("Mach dieser Person ein Kompliment für ihre Stimme oder Art zu erzählen.", "Compliment this person on their voice or the way they tell stories.")
        else -> null
    }
}
