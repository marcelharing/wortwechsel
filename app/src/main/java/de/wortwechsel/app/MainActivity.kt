package de.wortwechsel.app

import android.os.Bundle
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.edit
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WortwechselApp() }
    }
}

private enum class Screen { HOME, DUO, DUO_OPTIONS, GROUP, GROUP_NAMES, GROUP_HELP, INTER, INTER_HELP, PLAY, LIST, SETTINGS }
private enum class Mode { DUO, GROUP, INTER }
private enum class DuoDeck { PROUST, PHILOSOPHY, GREAT_QUESTIONS, POLITICAL_WORLDVIEWS, DEBATE, WHAT_IF, STORIES_AND_GAMES, EVERYDAY, FRIENDSHIP, GETTING_TO_KNOW_YOU, DEEPER_CONNECTION, WOULD_YOU_RATHER, THIS_OR_THAT, DATING_GETTING_CLOSER, DATING_SPARK }
private const val GITHUB_URL = "https://github.com/marcelharing/wortwechsel"

private data class Palette(val base: Color, val ink: Color)
private val colorPairs = listOf(
    Color(0xFFFFFDBD) to Color(0xFF2B0A23),
    Color(0xFFB8FFC9) to Color(0xFF210204),
    Color(0xFFC5E685) to Color(0xFF01021A),
    Color(0xFF360A0A) to Color(0xFF9CF2F0),
    Color(0xFF470F39) to Color(0xFFE8E592),
    Color(0xFF090A33) to Color(0xFF82E0B3)
)
private val palettes = colorPairs.flatMap { (first, second) ->
    listOf(Palette(first, second), Palette(second, first))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WortwechselApp() {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val preferences = remember { context.getSharedPreferences("preferences", 0) }
    var language by remember {
        mutableStateOf(
            preferences.getString("language", Language.DE.name)
                ?.let { stored -> Language.entries.firstOrNull { it.name == stored } }
                ?: Language.DE
        )
    }
    var paletteIndex by remember { mutableIntStateOf(preferences.getInt("palette", 0).coerceIn(palettes.indices)) }
    val borderlessLanguages = remember {
        mutableStateMapOf<BorderlessLanguage, Boolean>().apply {
            BorderlessLanguage.entries.forEach { option ->
                this[option] = preferences.getBoolean(option.preferenceKey, option.selectedByDefault)
            }
            if (values.none { it }) this[BorderlessLanguage.DE] = true
        }
    }
    var screen by remember { mutableStateOf(Screen.HOME) }
    var mode by remember { mutableStateOf(Mode.DUO) }
    var groupCategory by remember { mutableStateOf(GroupCategory.WARM_UP) }
    var groupNames by remember { mutableStateOf(emptyList<String>()) }
    var nameInput by remember { mutableStateOf("") }
    var groupHandoff by remember { mutableStateOf(false) }
    var chosenRole by remember { mutableStateOf<Text?>(null) }
    var groupTurn by remember { mutableStateOf(GroupTurn()) }
    var duoDeck by remember { mutableStateOf(DuoDeck.PROUST) }
    var shuffled by remember { mutableStateOf(true) }
    var order by remember { mutableStateOf(emptyList<Int>()) }
    var position by remember { mutableIntStateOf(0) }
    var fromList by remember { mutableStateOf(false) }
    var showFontLicenses by remember { mutableStateOf(false) }
    var showMitLicense by remember { mutableStateOf(false) }
    var showSoftwareLicenses by remember { mutableStateOf(false) }
    val duoListScroll = rememberScrollState()
    val allQuestionsScroll = key(duoDeck) { rememberScrollState() }

    val palette = palettes[paletteIndex]
    val window = (context as ComponentActivity).window
    SideEffect {
        @Suppress("DEPRECATION")
        window.statusBarColor = palette.base.toArgb()
        @Suppress("DEPRECATION")
        window.navigationBarColor = palette.base.toArgb()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }
        val darkSystemBars = palette.base.luminance() > 0.5f
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = darkSystemBars
            isAppearanceLightNavigationBars = darkSystemBars
        }
    }
    fun deckFor(mode: Mode) = when (mode) {
        Mode.DUO -> when (duoDeck) {
            DuoDeck.PROUST -> proustDeck
            DuoDeck.PHILOSOPHY -> philosophyDeck
            DuoDeck.GREAT_QUESTIONS -> greatQuestionsDeck
            DuoDeck.POLITICAL_WORLDVIEWS -> politicalWorldviewsDeck
            DuoDeck.DEBATE -> debateDeck
            DuoDeck.WHAT_IF -> whatIfDeck
            DuoDeck.STORIES_AND_GAMES -> storiesAndGamesDeck
            DuoDeck.EVERYDAY -> everydayDeck
            DuoDeck.FRIENDSHIP -> friendshipDeck
            DuoDeck.GETTING_TO_KNOW_YOU -> gettingToKnowYouDeck
            DuoDeck.DEEPER_CONNECTION -> deeperConnectionDeck
            DuoDeck.WOULD_YOU_RATHER -> wouldYouRatherDeck
            DuoDeck.THIS_OR_THAT -> thisOrThatDeck
            DuoDeck.DATING_GETTING_CLOSER -> datingGettingCloserDeck
            DuoDeck.DATING_SPARK -> datingSparkDeck
        }
        Mode.GROUP -> groupCategory.deck
        Mode.INTER -> interculturalDeck
    }
    val deck = deckFor(mode)
    fun t(de: String, en: String, it: String = de, fr: String = de, es: String = de, nl: String = de, pl: String = de, pt: String = de, cs: String = de) = Text(de, en, it, fr, es, nl, pl, pt, cs)[language]
    fun back() {
        screen = when (screen) {
            Screen.HOME -> Screen.HOME
            Screen.PLAY -> if (fromList) Screen.LIST else when (mode) {
                Mode.DUO -> Screen.DUO_OPTIONS
                Mode.GROUP -> Screen.GROUP_NAMES
                Mode.INTER -> Screen.INTER
            }
            Screen.LIST -> Screen.DUO_OPTIONS
            Screen.DUO_OPTIONS -> Screen.DUO
            Screen.GROUP_NAMES -> Screen.GROUP
            Screen.GROUP_HELP -> Screen.GROUP
            Screen.INTER_HELP -> Screen.INTER
            else -> Screen.HOME
        }
    }
    fun start(newMode: Mode, random: Boolean, startIndex: Int? = null) {
        mode = newMode
        val selected = deckFor(newMode)
        shuffled = random && selected.allowsShuffle
        order = when {
            startIndex != null -> listOf(startIndex)
            newMode == Mode.GROUP -> groupOrder(selected.cards)
            else -> cardOrder(selected.cards.size, shuffled)
        }
        position = 0
        groupHandoff = false
        chosenRole = null
        groupTurn = GroupTurn()
        fromList = startIndex != null
        screen = Screen.PLAY
    }
    BackHandler(enabled = screen != Screen.HOME) { back() }

    val colors = lightColorScheme(
        primary = palette.ink, onPrimary = palette.base, background = palette.base,
        surface = palette.base, onSurface = palette.ink, onBackground = palette.ink,
        surfaceVariant = palette.ink.copy(alpha = 0.09f), onSurfaceVariant = palette.ink,
        outline = palette.ink
    )
    MaterialTheme(colorScheme = colors, typography = editorialTypography) {
        Scaffold(
            containerColor = palette.base,
            topBar = {
                if (screen != Screen.HOME) {
                    TopAppBar(
                        title = { Text(when (screen) {
                            Screen.DUO -> t("Zu Zweit", "For Two", "In due", "À deux", "Para dos", "Met z’n tweeën", "We dwoje", "A dois", "Ve dvou")
                            Screen.DUO_OPTIONS -> deck.title[language]
                            Screen.GROUP, Screen.GROUP_NAMES -> t("Gruppe", "Group", "In gruppo", "En groupe", "En grupo", "In een groep", "W grupie", "Em grupo", "Ve skupině")
                            Screen.GROUP_HELP, Screen.INTER_HELP -> t("Spielanleitung", "How to play", "Come si gioca", "Règles du jeu", "Cómo jugar", "Spelregels", "Zasady gry", "Como jogar", "Pravidla hry")
                            Screen.INTER -> t("Grenzenlos", "Across Borders", "Senza confini", "Sans frontières", "Sin fronteras", "Grenzeloos", "Bez granic", "Sem fronteiras", "Bez hranic")
                            Screen.PLAY, Screen.LIST -> deck.title[language]
                            Screen.SETTINGS -> t("Einstellungen", "Settings", "Impostazioni", "Paramètres", "Ajustes", "Instellingen", "Ustawienia", "Definições", "Nastavení")
                            else -> ""
                        }, style = MaterialTheme.typography.titleMedium) },
                        navigationIcon = {
                            TextButton(onClick = { back() }) { Text(t("<< Zurück", "<< Back", "<< Indietro", "<< Retour", "<< Atrás", "<< Terug", "<< Wróć", "<< Voltar", "<< Zpět")) }
                        },
                        // Scaffold paints palette.base immediately; TopAppBar would otherwise animate its container color.
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                    )
                }
            }
        ) { padding ->
            when (screen) {
                Screen.HOME -> Box(Modifier.padding(padding).fillMaxSize()) {
                    BoxWithConstraints(Modifier.fillMaxSize()) {
                        val viewportHeight = maxHeight
                        Column(
                            Modifier.fillMaxSize().wrapContentWidth(Alignment.CenterHorizontally)
                                .widthIn(max = 520.dp).fillMaxHeight()
                                .editorialScroll().heightIn(min = viewportHeight)
                                .padding(horizontal = 28.dp)
                        ) {
                            Spacer(Modifier.height(8.dp))
                            Opener(language)
                            Spacer(Modifier.weight(1f).heightIn(min = 32.dp))
                            Text(
                                t("WÄHLE DEINEN MODUS", "CHOOSE YOUR MODE", "SCEGLI LA MODALITÀ", "CHOISIS TON MODE", "ELIGE TU MODO", "KIES JE SPELVORM", "WYBIERZ TRYB GRY", "ESCOLHE O MODO", "VYBER SI REŽIM"),
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.ink
                            )
                            Spacer(Modifier.height(16.dp))
                            ModeLink(t("Zu Zweit", "For Two", "In due", "À deux", "Para dos", "Met z’n tweeën", "We dwoje", "A dois", "Ve dvou")) { mode = Mode.DUO; screen = Screen.DUO }
                            ModeLink(t("Gruppe", "Group", "In gruppo", "En groupe", "En grupo", "In een groep", "W grupie", "Em grupo", "Ve skupině")) { mode = Mode.GROUP; screen = Screen.GROUP }
                            ModeLink(t("Grenzenlos", "Across Borders", "Senza confini", "Sans frontières", "Sin fronteras", "Grenzeloos", "Bez granic", "Sem fronteiras", "Bez hranic")) { mode = Mode.INTER; screen = Screen.INTER }
                            Spacer(Modifier.height(24.dp))
                        }
                    }
                    TextButton(
                        onClick = { screen = Screen.SETTINGS },
                        modifier = Modifier.align(Alignment.TopEnd).padding(top = 4.dp, end = 8.dp)
                    ) {
                        Text(t("Einstellungen", "Settings", "Impostazioni", "Paramètres", "Ajustes", "Instellingen", "Ustawienia", "Definições", "Nastavení"))
                    }
                }
                Screen.GROUP -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(t("Welche Stimmung passt?", "What mood suits the group?", "Che atmosfera scegliete?", "Quelle ambiance vous tente ?", "¿Qué ambiente os apetece?", "Welke sfeer past bij jullie?", "Jaki nastrój wam pasuje?", "Que ambiente vos apetece?", "Na jakou náladu máte chuť?"), style = MaterialTheme.typography.headlineMedium)
                    GroupMoodPicker(groupCategory, language) { groupCategory = it }
                    TextAction(t("Weiter", "Continue", "Continua", "Continuer", "Continuar", "Verder", "Dalej", "Continuar", "Pokračovat"), onClick = { screen = Screen.GROUP_NAMES })
                    Text(t("Ihr könnt jede Karte überspringen.", "You can skip any card.", "Potete saltare qualsiasi carta.", "Vous pouvez passer n’importe quelle carte.", "Podéis saltar cualquier carta.", "Jullie kunnen elke kaart overslaan.", "Możecie pominąć każdą kartę.", "Podem passar qualquer carta.", "Každou kartu můžete přeskočit."), style = MaterialTheme.typography.bodySmall)
                    HorizontalDivider(color = palette.ink)
                    TextAction(t("Spielanleitung", "How to play", "Come si gioca", "Règles du jeu", "Cómo jugar", "Spelregels", "Zasady gry", "Como jogar", "Pravidla hry"), onClick = { screen = Screen.GROUP_HELP }, marker = ">>")
                }
                Screen.GROUP_HELP -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(t("Spielanleitung", "How to play", "Come si gioca", "Règles du jeu", "Cómo jugar", "Spelregels", "Zasady gry", "Como jogar", "Pravidla hry"), style = MaterialTheme.typography.headlineMedium)
                    Text(
                        t(
                            "Wählt eine Stimmung und tragt auf Wunsch eure Namen in Sitzreihenfolge ein. Gebt das Handy nach jeder Karte weiter: Wer es bekommt, deckt die nächste Karte auf und antwortet, sofern die Karte nichts anderes vorgibt. Mit Namen zeigt die App an, wer als Nächstes dran ist; ihr könnt jede Karte überspringen.",
                            "Choose a mood and add your names in seating order if you like. Pass the phone after each card: the next person reveals the card and answers unless it says otherwise. With names, the app shows who's next; you can skip any card.",
                            "Scegliete un’atmosfera e, se volete, inserite i vostri nomi nell’ordine in cui siete seduti. Passate il telefono dopo ogni carta: chi lo riceve scopre la carta successiva e risponde, a meno che la carta non indichi diversamente. Se avete inserito i nomi, l’app indica a chi tocca; potete saltare qualsiasi carta.",
                            "Choisissez une ambiance et, si vous le souhaitez, ajoutez vos prénoms dans l’ordre où vous êtes assis. Après chaque carte, passez le téléphone : la personne qui le reçoit retourne la carte suivante et répond, sauf indication contraire sur la carte. Si vous avez ajouté vos prénoms, l’application indique qui joue ensuite ; vous pouvez passer n’importe quelle carte.",
                            "Elegid un ambiente y, si queréis, añadid vuestros nombres en el orden en que estáis sentados. Después de cada carta, pasad el teléfono: quien lo reciba descubre la siguiente carta y responde, salvo que la carta indique otra cosa. Si habéis añadido nombres, la aplicación indica a quién le toca; podéis saltar cualquier carta.",
                            "Kies een sfeer en voeg eventueel jullie namen toe in de volgorde waarin jullie zitten. Geef de telefoon na elke kaart door: wie hem krijgt, draait de volgende kaart om en antwoordt, tenzij de kaart iets anders aangeeft. Als jullie namen hebben toegevoegd, laat de app zien wie aan de beurt is. Jullie kunnen elke kaart overslaan.",
                            "Wybierzcie nastrój i, jeśli chcecie, wpiszcie imiona w kolejności, w jakiej siedzicie. Po każdej karcie przekażcie telefon dalej. Osoba, która go otrzyma, odkrywa następną kartę i odpowiada, chyba że karta mówi inaczej. Jeśli wpiszecie imiona, aplikacja pokaże, czyja jest kolej. Możecie pominąć każdą kartę.",
                            "Escolham um ambiente e, se quiserem, acrescentem os vossos nomes pela ordem em que estão sentados. Depois de cada carta, passem o telemóvel: quem o receber vira a carta seguinte e responde, salvo indicação diferente na carta. Se acrescentarem nomes, a aplicação mostra de quem é a vez. Podem passar qualquer carta.",
                            "Vyberte si náladu a podle přání zadejte jména v pořadí, v jakém sedíte. Po každé kartě předejte telefon dál: kdo ho dostane, odkryje další kartu a odpoví, pokud karta neurčuje jinak. Pokud zadáte jména, aplikace ukáže, kdo je na řadě. Každou kartu můžete přeskočit."
                        ),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    HorizontalDivider(color = palette.ink)
                    GroupCardHelp(language)
                }
                Screen.INTER_HELP -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(t("Spielanleitung", "How to play", "Come si gioca", "Règles du jeu", "Cómo jugar", "Spelregels", "Zasady gry", "Como jogar", "Pravidla hry"), style = MaterialTheme.typography.headlineMedium)
                    Text(
                        t(
                            "Wählt aus, in welchen Sprachen die Karten angezeigt werden sollen. Zieht eine Karte und sprecht über die Frage oder löst die Aufgabe zusammen. Ihr könnt jede Karte überspringen.",
                            "Choose which languages to display on the cards. Draw a card and talk about the question or complete the activity together. You can skip any card.",
                            "Scegliete in quali lingue visualizzare le carte. Pescate una carta e parlate della domanda oppure svolgete insieme l’attività. Potete saltare qualsiasi carta.",
                            "Choisissez les langues dans lesquelles afficher les cartes. Tirez une carte et discutez de la question ou réalisez l’activité ensemble. Vous pouvez passer n’importe quelle carte.",
                            "Elegid los idiomas en los que queréis ver las cartas. Sacad una carta y hablad sobre la pregunta o haced la actividad juntos. Podéis saltar cualquier carta.",
                            "Kies in welke talen jullie de kaarten willen zien. Pak een kaart en praat over de vraag of doe de opdracht samen. Jullie kunnen elke kaart overslaan.",
                            "Wybierzcie języki, w których mają być wyświetlane karty. Wyciągnijcie kartę i porozmawiajcie o pytaniu albo wykonajcie zadanie razem. Możecie pominąć każdą kartę.",
                            "Escolham as línguas em que querem ver as cartas. Tirem uma carta e conversem sobre a pergunta ou façam a atividade juntos. Podem passar qualquer carta.",
                            "Vyberte jazyky, ve kterých chcete karty zobrazit. Vytáhněte kartu a povídejte si o otázce nebo společně splňte úkol. Každou kartu můžete přeskočit."
                        ),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    HorizontalDivider(color = palette.ink)
                    InterCardHelp(language)
                }
                Screen.GROUP_NAMES -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(t("Wer ist dabei?", "Who's joining?", "Chi partecipa?", "Qui participe ?", "¿Quién participa?", "Wie doen er mee?", "Kto gra?", "Quem joga?", "Kdo hraje?"), style = MaterialTheme.typography.headlineMedium)
                    Text(
                        t(
                            "Hier könnt ihr Namen in Sitzreihenfolge hinzufügen. In diesem Fall sagt euch die App, wer als Nächstes drankommt und wen ihr bei Spezialkarten wählen könnt. Ihr könnt diesen Schritt auch überspringen.",
                            "You can add names here in seating order. The app will then tell you who's next and whom you can choose for special cards. You can also skip this step.",
                            "Qui potete aggiungere i nomi nell’ordine in cui siete seduti. In questo caso, l’app vi dirà a chi tocca e chi potete scegliere per le carte speciali. Potete anche saltare questo passaggio.",
                            "Vous pouvez ajouter les prénoms dans l’ordre où vous êtes assis. L’application vous indiquera alors qui joue ensuite et qui vous pouvez choisir pour les cartes spéciales. Vous pouvez aussi passer cette étape.",
                            "Podéis añadir los nombres en el orden en que estáis sentados. La aplicación os indicará a quién le toca y a quién podéis elegir en las cartas especiales. También podéis saltar este paso.",
                            "Hier kunnen jullie namen toevoegen in de volgorde waarin jullie zitten. De app laat dan zien wie aan de beurt is en wie je bij speciale kaarten kunt kiezen. Jullie kunnen deze stap ook overslaan.",
                            "Możecie dodać imiona w kolejności, w jakiej siedzicie. Aplikacja podpowie wtedy, czyja jest kolej i kogo można wybrać przy kartach specjalnych. Możecie też pominąć ten krok.",
                            "Podem acrescentar nomes pela ordem em que estão sentados. A aplicação indica depois de quem é a vez e quem podem escolher nas cartas especiais. Também podem saltar este passo.",
                            "Můžete přidat jména v pořadí, v jakém sedíte. Aplikace pak ukáže, kdo je na řadě a koho lze vybrat u speciálních karet. Tento krok můžete také přeskočit."
                        ),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text(t("Name", "Name", "Nome", "Prénom", "Nombre", "Naam", "Imię", "Nome", "Jméno")) },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                val name = nameInput.trim()
                                if (name.isNotEmpty()) {
                                    groupNames = groupNames + name
                                    nameInput = ""
                                }
                            },
                            enabled = nameInput.isNotBlank(),
                            modifier = Modifier.semantics { contentDescription = t("Name hinzufügen", "Add name", "Aggiungi nome", "Ajouter un prénom", "Añadir nombre", "Naam toevoegen", "Dodaj imię", "Adicionar nome", "Přidat jméno") }
                        ) {
                            Canvas(Modifier.size(24.dp)) {
                                val color = palette.ink.copy(alpha = if (nameInput.isNotBlank()) 1f else 0.38f)
                                val stroke = 2.5.dp.toPx()
                                drawLine(color, Offset(size.width / 2, 0f), Offset(size.width / 2, size.height), stroke, StrokeCap.Round)
                                drawLine(color, Offset(0f, size.height / 2), Offset(size.width, size.height / 2), stroke, StrokeCap.Round)
                            }
                        }
                    }
                    groupNames.forEachIndexed { index, name ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                            TextButton(onClick = { groupNames = groupNames.filterIndexed { i, _ -> i != index } }) {
                                Text(t("Entfernen", "Remove", "Rimuovi", "Supprimer", "Eliminar", "Verwijderen", "Usuń", "Remover", "Odebrat"))
                            }
                        }
                    }
                    TextAction(t("Runde starten", "Start a round", "Inizia un turno", "Commencer la partie", "Empezar la partida", "Spel starten", "Rozpocznij grę", "Começar a jogar", "Začít hru"), onClick = {
                        val name = nameInput.trim()
                        if (name.isNotEmpty()) groupNames = groupNames + name
                        nameInput = ""
                        start(Mode.GROUP, true)
                    })
                    TextAction(t("Ohne Namen starten", "Start without names", "Inizia senza nomi", "Commencer sans prénoms", "Empezar sin nombres", "Starten zonder namen", "Graj bez imion", "Começar sem nomes", "Začít bez jmen"), onClick = {
                        groupNames = emptyList()
                        nameInput = ""
                        start(Mode.GROUP, true)
                    })
                }
                Screen.DUO -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll(duoListScroll).padding(horizontal = 28.dp)
                ) {
                    Spacer(Modifier.height(20.dp))
                    Text(t("Worüber möchtet ihr sprechen?", "What would you like to talk about?", "Di cosa volete parlare?", "De quoi voulez-vous parler ?", "¿De qué queréis hablar?", "Waar willen jullie over praten?", "O czym chcecie porozmawiać?", "Sobre o que querem conversar?", "O čem si chcete povídat?"), style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(32.dp))
                    listOf(
                        Text("Leicht und spielerisch", "Light and Playful", "Leggero e giocoso", "Léger et ludique", "Ligero y divertido", "Luchtig en speels", "Lekko i zabawnie", "Leve e divertido", "Lehce a hravě") to listOf(
                            DuoDeck.THIS_OR_THAT to thisOrThatDeck,
                            DuoDeck.WOULD_YOU_RATHER to wouldYouRatherDeck,
                            DuoDeck.WHAT_IF to whatIfDeck,
                            DuoDeck.STORIES_AND_GAMES to storiesAndGamesDeck,
                            DuoDeck.EVERYDAY to everydayDeck
                        ),
                        Text("Kennenlernen und Freundschaft", "Getting to Know Each Other and Friendship", "Conoscersi e amicizia", "Faire connaissance et amitié", "Conocerse y amistad", "Kennismaking en vriendschap", "Poznawanie się i przyjaźń", "Conhecer-se e amizade", "Seznamování a přátelství") to listOf(
                            DuoDeck.GETTING_TO_KNOW_YOU to gettingToKnowYouDeck,
                            DuoDeck.DEEPER_CONNECTION to deeperConnectionDeck,
                            DuoDeck.FRIENDSHIP to friendshipDeck,
                            DuoDeck.PROUST to proustDeck
                        ),
                        Text("Dating", "Dating", "Appuntamenti", "Rencontres amoureuses", "Citas", "Daten", "Randki", "Encontros", "Rande") to listOf(
                            DuoDeck.DATING_GETTING_CLOSER to datingGettingCloserDeck,
                            DuoDeck.DATING_SPARK to datingSparkDeck
                        ),
                        Text("Denken und Diskutieren", "Thinking and Discussion", "Riflessione e dibattito", "Réflexion et débat", "Reflexión y debate", "Denken en discussiëren", "Refleksja i dyskusja", "Reflexão e debate", "Přemýšlení a diskuse") to listOf(
                            DuoDeck.PHILOSOPHY to philosophyDeck,
                            DuoDeck.GREAT_QUESTIONS to greatQuestionsDeck,
                            DuoDeck.POLITICAL_WORLDVIEWS to politicalWorldviewsDeck,
                            DuoDeck.DEBATE to debateDeck
                        )
                    ).forEachIndexed { index, (heading, options) ->
                        if (index > 0) Spacer(Modifier.height(24.dp))
                        HorizontalDivider(color = palette.ink)
                        Spacer(Modifier.height(8.dp))
                        Text(heading[language], style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        options.forEach { (choice, option) ->
                            DeckLink(option, language) {
                                duoDeck = choice
                                screen = Screen.DUO_OPTIONS
                            }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
                Screen.DUO_OPTIONS, Screen.INTER -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Spacer(Modifier.height(10.dp))
                    Text(deck.title[language], style = MaterialTheme.typography.headlineMedium)
                    Text(deck.description[language], style = MaterialTheme.typography.bodyLarge)
                    Text(t("${deck.cards.size} Karten", "${deck.cards.size} cards", "${deck.cards.size} carte", "${deck.cards.size} cartes", "${deck.cards.size} cartas", "${deck.cards.size} kaarten", "Liczba kart: ${deck.cards.size}", "${deck.cards.size} cartas", "Počet karet: ${deck.cards.size}"), color = palette.ink, style = MaterialTheme.typography.labelLarge)
                    if (screen == Screen.DUO_OPTIONS) {
                        deck.profile?.let { DeckProfileView(it, language) }
                    }
                    HorizontalDivider(color = palette.ink)
                    if (screen == Screen.INTER) {
                        Text(t("Sprachen auf den Karten", "Languages on cards", "Lingue sulle carte", "Langues des cartes", "Idiomas de las cartas", "Talen op de kaarten", "Języki na kartach", "Línguas nas cartas", "Jazyky na kartách"), style = MaterialTheme.typography.titleMedium)
                        Text(t("Mindestens eine Sprache auswählen.", "Select at least one language.", "Selezionate almeno una lingua.", "Choisissez au moins une langue.", "Elegid al menos un idioma.", "Kies minstens één taal.", "Wybierzcie co najmniej jeden język.", "Escolham pelo menos uma língua.", "Vyberte alespoň jeden jazyk."), style = MaterialTheme.typography.bodySmall)
                        BorderlessLanguage.entries.forEach { option ->
                            val selected = borderlessLanguages[option] == true
                            LanguageToggle(option.label, selected) {
                                if (selected && borderlessLanguages.values.count { it } == 1) return@LanguageToggle
                                borderlessLanguages[option] = !selected
                                preferences.edit { putBoolean(option.preferenceKey, !selected) }
                            }
                        }
                    }
                    if (screen == Screen.DUO_OPTIONS) {
                        Text(
                            t("Wie möchtet ihr beginnen?", "How would you like to begin?", "Come volete iniziare?", "Comment voulez-vous commencer ?", "¿Cómo queréis empezar?", "Hoe willen jullie beginnen?", "Jak chcecie zacząć?", "Como querem começar?", "Jak chcete začít?"),
                            style = MaterialTheme.typography.headlineMedium
                        )
                        TextAction(t("Der Reihe nach", "In order", "In ordine", "Dans l’ordre", "En orden", "Op volgorde", "Po kolei", "Por ordem", "Popořadě"), onClick = { start(Mode.DUO, false) })
                        if (deck.allowsShuffle) {
                            TextAction(t("Zufällig", "Shuffle", "In ordine casuale", "Au hasard", "Al azar", "Willekeurig", "Losowo", "Ao acaso", "Náhodně"), onClick = { start(Mode.DUO, true) })
                        }
                        TextAction(t("Alle Fragen ansehen", "See all questions", "Vedi tutte le domande", "Voir toutes les questions", "Ver todas las preguntas", "Alle vragen bekijken", "Zobacz wszystkie pytania", "Ver todas as perguntas", "Zobrazit všechny otázky"), onClick = { screen = Screen.LIST })
                        if (duoDeck == DuoDeck.DEBATE) {
                            HorizontalDivider(color = palette.ink)
                            DebateCredits(language) { uriHandler.openUri("https://huggingface.co/datasets/ibm-research/debate_speeches") }
                        } else if (duoDeck in setOf(DuoDeck.GETTING_TO_KNOW_YOU, DuoDeck.WOULD_YOU_RATHER, DuoDeck.THIS_OR_THAT)) {
                            HorizontalDivider(color = palette.ink)
                            RetroLiftCredits(
                                language,
                                onSource = { uriHandler.openUri("https://fun-retro.com/icebreaker-questions/download/") },
                                onLicense = { uriHandler.openUri("https://creativecommons.org/licenses/by/4.0/") }
                            )
                        }
                    } else {
                        TextAction(t("Runde starten", "Start a round", "Inizia un turno", "Commencer la partie", "Empezar la partida", "Spel starten", "Rozpocznij grę", "Começar a jogar", "Začít hru"), onClick = { start(mode, true) })
                        Text(t("Ihr könnt jede Karte überspringen.", "You can skip any card.", "Potete saltare qualsiasi carta.", "Vous pouvez passer n’importe quelle carte.", "Podéis saltar cualquier carta.", "Jullie kunnen elke kaart overslaan.", "Możecie pominąć każdą kartę.", "Podem passar qualquer carta.", "Každou kartu můžete přeskočit."), style = MaterialTheme.typography.bodySmall)
                        HorizontalDivider(color = palette.ink)
                        TextAction(t("Spielanleitung", "How to play", "Come si gioca", "Règles du jeu", "Cómo jugar", "Spelregels", "Zasady gry", "Como jogar", "Pravidla hry"), onClick = { screen = Screen.INTER_HELP }, marker = ">>")
                    }
                }
                Screen.PLAY -> {
                    val finished = position >= order.size
                    Column(
                        Modifier.padding(padding).fillMaxSize().wrapContentWidth(Alignment.CenterHorizontally)
                            .widthIn(max = 520.dp).fillMaxHeight()
                            .padding(horizontal = 32.dp, vertical = 16.dp)
                    ) {
                        if (finished) {
                            CardArea(Modifier.weight(1f)) {
                                Text(t("Fürs Erste habt ihr alle Karten gesehen.", "You've seen all the cards for now.", "Per ora avete visto tutte le carte.", "Vous avez vu toutes les cartes pour le moment.", "Por ahora habéis visto todas las cartas.", "Jullie hebben voorlopig alle kaarten gezien.", "Na razie widzieliście już wszystkie karty.", "Por agora, já viram todas as cartas.", "Prozatím jste viděli všechny karty."), style = MaterialTheme.typography.headlineMedium)
                                Spacer(Modifier.height(12.dp))
                                Text(t("Lasst das Gespräch ruhig weiterlaufen.", "Feel free to keep the conversation going.", "Potete continuare a conversare.", "Vous pouvez continuer à discuter.", "Podéis seguir conversando.", "Praat gerust verder.", "Możecie rozmawiać dalej.", "Podem continuar a conversar.", "Klidně si povídejte dál."))
                            }
                            CardAction(
                                if (shuffled) t("Neu mischen", "Shuffle again", "Mescola di nuovo", "Mélanger à nouveau", "Volver a mezclar", "Opnieuw schudden", "Potasuj ponownie", "Baralhar novamente", "Znovu zamíchat") else t("Von vorne beginnen", "Start again", "Ricomincia dall’inizio", "Recommencer", "Empezar de nuevo", "Opnieuw beginnen", "Zacznij od początku", "Começar de novo", "Začít znovu"),
                                onClick = { start(mode, shuffled) }
                            )
                        } else if (mode == Mode.GROUP) {
                            val card = deck.cards[order[position]]
                            val passTarget = remember(position, groupNames, groupTurn.member) {
                                if (groupNames.isNotEmpty() && card.kind == GroupCardType.PASS.kind)
                                    groupPartnerOptions(groupNames.size, groupTurn.member).firstOrNull() ?: groupTurn.member
                                else null
                            }
                            fun advance(skip: Boolean) {
                                groupTurn = groupTurn.advance(groupNames.size, card.kind, passTarget)
                                position++
                                val next = order.getOrNull(position)
                                if (skip && next != null && deck.cards[next].groupFlow is GroupFlow.FollowUp) {
                                    position++
                                }
                                chosenRole = null
                                groupHandoff = position < order.size
                            }
                            GroupCardView(
                                card, language, groupNames, groupTurn.member, groupTurn.direction, passTarget, position, groupHandoff, chosenRole,
                                onReveal = { groupHandoff = false },
                                onRole = {
                                    chosenRole = it
                                    if (groupNames.isNotEmpty()) {
                                        val next = nextGroupMember(groupTurn.member, groupTurn.direction, groupNames.size)
                                        groupTurn = groupTurn.copy(member = next)
                                    }
                                    groupHandoff = true
                                },
                                onNext = { advance(skip = false) },
                                onSkip = { advance(skip = true) }
                            )
                        } else {
                            val card = deck.cards[order[position]]
                            val kindLabel = if (mode == Mode.INTER) borderlessKindLabel(card.kind, language) else questionKindLabel(card.kind, language)
                            Text(
                                if (mode == Mode.INTER) kindLabel else "$kindLabel  ·  ${position + 1} / ${order.size}",
                                color = palette.ink,
                                style = MaterialTheme.typography.labelLarge
                            )
                            key(position) {
                                var showContext by remember(card) { mutableStateOf(false) }
                                var showImageCredit by remember(card) { mutableStateOf(false) }
                                var showGeoMap by remember(card) { mutableStateOf(false) }
                                val geoMapState = remember(card) { GeoMapState() }
                                if (showGeoMap) {
                                    GeoMapDialog(geoMapState, language, palette.base, palette.ink) {
                                        showGeoMap = false
                                    }
                                }
                                CardArea(Modifier.weight(1f)) {
                                    if (mode == Mode.INTER) {
                                        val selectedLanguages = BorderlessLanguage.entries.filter { borderlessLanguages[it] == true }
                                        selectedLanguages.forEachIndexed { index, option ->
                                            if (index > 0) Spacer(Modifier.height(24.dp))
                                            if (selectedLanguages.size > 1) {
                                                Text(option.label, style = MaterialTheme.typography.labelMedium)
                                                Spacer(Modifier.height(4.dp))
                                            }
                                            QuestionText(option.question(card, order[position]))
                                        }
                                    } else QuestionText(card.text[language])
                                    if (mode == Mode.INTER && card.geo) {
                                        Spacer(Modifier.height(20.dp))
                                        TextAction(t("Weltkarte öffnen", "Open world map", "Apri la mappa del mondo", "Ouvrir la carte du monde", "Abrir el mapa del mundo", "Wereldkaart openen", "Otwórz mapę świata", "Abrir mapa do mundo", "Otevřít mapu světa"), onClick = { showGeoMap = true })
                                    }
                                    card.image?.let { image ->
                                        Spacer(Modifier.height(20.dp))
                                        Image(
                                            painter = painterResource(image.resource),
                                            contentDescription = t("Bild zur Sprachaufgabe", "Picture for the language activity", "Immagine per l’attività linguistica", "Image pour l’activité linguistique", "Imagen para la actividad de lengua", "Afbeelding bij de taalopdracht", "Obrazek do zadania językowego", "Imagem para a atividade de língua", "Obrázek k jazykovému úkolu"),
                                            modifier = Modifier.fillMaxWidth().heightIn(max = 280.dp)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            if (showImageCredit) t("Bildnachweis ausblenden", "Hide image credits", "Nascondi i crediti dell’immagine", "Masquer les crédits de l’image", "Ocultar créditos de la imagen", "Afbeeldingsbron verbergen", "Ukryj informacje o zdjęciu", "Ocultar créditos da imagem", "Skrýt údaje o obrázku") else t("Bildnachweis", "Image credits", "Crediti dell’immagine", "Crédits de l’image", "Créditos de la imagen", "Afbeeldingsbron", "Informacje o zdjęciu", "Créditos da imagem", "Údaje o obrázku"),
                                            modifier = Modifier.clickable { showImageCredit = !showImageCredit },
                                            fontSize = 10.sp,
                                            lineHeight = 14.sp,
                                            color = palette.ink.copy(alpha = 0.65f)
                                        )
                                        if (showImageCredit) {
                                            Text("${image.title} · ${image.author} · ${image.license}", fontSize = 10.sp, lineHeight = 14.sp)
                                            Text(t("Bearbeitet: verkleinert.", "Modified: resized.", "Modificata: dimensioni ridotte.", "Modification : image redimensionnée.", "Modificación: tamaño reducido.", "Bewerking: verkleind.", "Zmiana: zmniejszono rozmiar.", "Alteração: tamanho reduzido.", "Úprava: zmenšeno."), fontSize = 10.sp, lineHeight = 14.sp)
                                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                                Text(t("Bildquelle", "Image source", "Fonte dell’immagine", "Source de l’image", "Fuente de la imagen", "Bron van de afbeelding", "Źródło zdjęcia", "Fonte da imagem", "Zdroj obrázku"), modifier = Modifier.clickable { uriHandler.openUri(image.sourceUrl) }, fontSize = 10.sp, textDecoration = TextDecoration.Underline)
                                                Text(t("Lizenz", "License", "Licenza", "Licence", "Licencia", "Licentie", "Licencja", "Licença", "Licence"), modifier = Modifier.clickable { uriHandler.openUri(image.licenseUrl) }, fontSize = 10.sp, textDecoration = TextDecoration.Underline)
                                            }
                                        }
                                    }
                                    card.details?.let { details ->
                                        Spacer(Modifier.height(24.dp))
                                        TextAction(
                                            if (showContext) t("Kontext ausblenden", "Hide context", "Nascondi il contesto", "Masquer le contexte", "Ocultar contexto", "Context verbergen", "Ukryj kontekst", "Ocultar contexto", "Skrýt souvislosti") else t("Kontext anzeigen", "Show context", "Mostra il contesto", "Afficher le contexte", "Mostrar contexto", "Context tonen", "Pokaż kontekst", "Mostrar contexto", "Zobrazit souvislosti"),
                                            onClick = { showContext = !showContext },
                                            marker = if (showContext) "−" else "+"
                                        )
                                        if (showContext) {
                                            Spacer(Modifier.height(8.dp))
                                            Text(details.source[language], style = MaterialTheme.typography.labelLarge)
                                            Spacer(Modifier.height(12.dp))
                                            Text(details.context[language], style = MaterialTheme.typography.bodyLarge)
                                        }
                                    }
                                }
                            }
                            if (fromList) {
                                CardAction(t("<< Zurück zur Liste", "<< Back to list", "<< Torna alla lista", "<< Retour à la liste", "<< Volver a la lista", "<< Terug naar de lijst", "<< Wróć do listy", "<< Voltar à lista", "<< Zpět na seznam"), onClick = { screen = Screen.LIST }, marker = "")
                            } else {
                                CardAction(t("Nächste Karte", "Next card", "Carta successiva", "Carte suivante", "Siguiente carta", "Volgende kaart", "Następna karta", "Carta seguinte", "Další karta"), onClick = { position++ }, marker = ">>")
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                    }
                }
                Screen.LIST -> Column(Modifier.padding(padding).fillMaxSize().editorialScroll(allQuestionsScroll).padding(24.dp)) {
                    Text(t("Alle Fragen", "All questions", "Tutte le domande", "Toutes les questions", "Todas las preguntas", "Alle vragen", "Wszystkie pytania", "Todas as perguntas", "Všechny otázky"), style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(16.dp))
                    deck.cards.forEachIndexed { index, card ->
                        Row(Modifier.fillMaxWidth().clickable(role = Role.Button) { start(Mode.DUO, false, index) }.padding(vertical = 18.dp)) {
                            Text("${index + 1}".padStart(2, '0'), color = palette.ink, modifier = Modifier.width(44.dp))
                            Text(card.text[language], modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                            Text("  >>", color = palette.ink)
                        }
                        HorizontalDivider(color = palette.ink)
                    }
                }
                Screen.SETTINGS -> Column(
                    Modifier.padding(padding).fillMaxSize().editorialScroll()
                        .padding(horizontal = 24.dp, vertical = 24.dp)
                ) {
                    var languageMenuExpanded by remember { mutableStateOf(false) }
                    Text(t("Sprache", "Language", "Lingua", "Langue", "Idioma", "Taal", "Język", "Língua", "Jazyk"), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    Box {
                        SettingsAction(language.label, marker = "⌄") {
                            languageMenuExpanded = true
                        }
                        DropdownMenu(
                            expanded = languageMenuExpanded,
                            onDismissRequest = { languageMenuExpanded = false },
                            containerColor = palette.base,
                            tonalElevation = 0.dp
                        ) {
                            Language.entries.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option.label) },
                                    onClick = {
                                        language = option
                                        preferences.edit { putString("language", option.name) }
                                        languageMenuExpanded = false
                                    },
                                    trailingIcon = { if (language == option) Text("✓") },
                                    colors = MenuDefaults.itemColors(
                                        textColor = palette.ink,
                                        leadingIconColor = palette.ink,
                                        trailingIconColor = palette.ink
                                    )
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(28.dp))
                    Text(t("Farbe", "Color", "Colore", "Couleur", "Color", "Kleur", "Kolor", "Cor", "Barva"), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    SettingsAction(t("Farbkombination ändern", "Change color combination", "Cambia combinazione di colori", "Changer les couleurs", "Cambiar los colores", "Kleuren veranderen", "Zmień kolory", "Alterar cores", "Změnit barvy"), marker = ">>") {
                        paletteIndex = palettes.indices.filter { it != paletteIndex }.random()
                        preferences.edit { putInt("palette", paletteIndex) }
                    }
                    Spacer(Modifier.height(8.dp))
                    HorizontalDivider(color = palette.ink)
                    Spacer(Modifier.height(20.dp))
                    Text(t("Über die App", "About the App", "Informazioni sull’app", "À propos de l’application", "Sobre la aplicación", "Over de app", "O aplikacji", "Sobre a aplicação", "O aplikaci"), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(16.dp))
                    Text(
                        t(
                            "Die Konversationsapp Wortwechsel inspiriert euch durch zahlreiche clevere Fragen zu heiteren, tiefgründigen oder geistreichen Gesprächen zu Zweit, in der Gruppe oder über mehrere Sprachen hinweg. Sie ist frei verfügbar unter der MIT-Lizenz und wurde von xxx entwickelt.",
                            "The conversation app Wortwechsel inspires you with numerous clever questions for cheerful, profound, or witty conversations as a pair, in a group, or across multiple languages. It is freely available under the MIT License and was developed by xxx.",
                            "L’app di conversazione Wortwechsel vi propone numerose domande intelligenti per ispirare conversazioni allegre, profonde o spiritose: in due, in gruppo o attraverso più lingue. È disponibile gratuitamente sotto licenza MIT ed è stata sviluppata da xxx.",
                            "L’application de conversation Wortwechsel vous propose de nombreuses questions pour inspirer des échanges joyeux, profonds ou pleins d’esprit, à deux, en groupe ou dans plusieurs langues. Elle est disponible gratuitement sous licence MIT et a été développée par xxx.",
                            "La aplicación de conversación Wortwechsel os propone numerosas preguntas para inspirar conversaciones alegres, profundas o ingeniosas, entre dos personas, en grupo o en varios idiomas. Está disponible gratuitamente bajo la licencia MIT y ha sido desarrollada por xxx.",
                            "Gespreksapp Wortwechsel inspireert jullie met talloze vragen tot vrolijke, diepgaande of gevatte gesprekken: met z’n tweeën, in een groep of in verschillende talen. De app is gratis beschikbaar onder de MIT-licentie en is ontwikkeld door xxx.",
                            "Aplikacja Wortwechsel proponuje wiele pomysłowych pytań, które inspirują do pogodnych, głębokich lub błyskotliwych rozmów we dwoje, w grupie lub w różnych językach. Jest dostępna bezpłatnie na licencji MIT i została stworzona przez xxx.",
                            "A aplicação de conversas Wortwechsel propõe-vos muitas perguntas para inspirar conversas alegres, profundas ou espirituosas, a dois, em grupo ou em várias línguas. Está disponível gratuitamente sob a licença MIT e foi desenvolvida por xxx.",
                            "Konverzační aplikace Wortwechsel nabízí řadu nápaditých otázek pro veselé, hluboké nebo duchaplné rozhovory ve dvou, ve skupině i napříč jazyky. Je zdarma dostupná pod licencí MIT a vyvinul ji xxx."
                        ),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(
                        Modifier.fillMaxWidth().clickable(role = Role.Button) { uriHandler.openUri(GITHUB_URL) }
                            .heightIn(min = 48.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(if (palette.base.luminance() > 0.5f) R.drawable.ic_github_black else R.drawable.ic_github_white),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            t("Projekt auf GitHub ansehen", "View project on GitHub", "Vedi il progetto su GitHub", "Voir le projet sur GitHub", "Ver el proyecto en GitHub", "Project bekijken op GitHub", "Zobacz projekt na GitHubie", "Ver o projeto no GitHub", "Zobrazit projekt na GitHubu"),
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(">>", style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(Modifier.height(28.dp))
                    Text(t("Über die Fragen", "About the Questions", "Informazioni sulle domande", "À propos des questions", "Sobre las preguntas", "Over de vragen", "O pytaniach", "Sobre as perguntas", "O otázkách"), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(16.dp))
                    val questionLicenseText = buildAnnotatedString {
                        append(
                            t(
                                "Soweit bei den Fragen nicht anders angegeben, wurden die Fragen mithilfe generativer KI erstellt und eigens händisch geprüft und kuratiert. Sie sind unter der Lizenz ",
                                "Unless otherwise stated on the questions, they were created with the help of generative AI and manually reviewed and curated. They may be reused under the ",
                                "Salvo diversa indicazione, le domande sono state create con l’aiuto dell’IA generativa e sono state esaminate e selezionate manualmente. Possono essere riutilizzate secondo la licenza ",
                                "Sauf indication contraire, les questions ont été créées avec l’aide de l’IA générative, puis vérifiées et sélectionnées manuellement. Elles peuvent être réutilisées sous licence ",
                                "Salvo que se indique lo contrario, las preguntas se han creado con ayuda de IA generativa y se han revisado y seleccionado manualmente. Se pueden reutilizar bajo la licencia ",
                                "Tenzij anders aangegeven, zijn de vragen met behulp van generatieve AI gemaakt en handmatig gecontroleerd en geselecteerd. Ze mogen worden hergebruikt onder de licentie ",
                                "O ile nie zaznaczono inaczej, pytania powstały z pomocą generatywnej AI i zostały ręcznie sprawdzone oraz wybrane. Można je ponownie wykorzystać na licencji ",
                                "Salvo indicação em contrário, as perguntas foram criadas com a ajuda de IA generativa e revistas e selecionadas manualmente. Podem ser reutilizadas ao abrigo da licença ",
                                "Není-li u otázek uvedeno jinak, vznikly s pomocí generativní AI a byly ručně zkontrolovány a vybrány. Lze je znovu použít pod licencí "
                            )
                        )
                        withLink(
                            LinkAnnotation.Url(
                                url = "https://creativecommons.org/licenses/by-sa/4.0/",
                                styles = TextLinkStyles(
                                    style = SpanStyle(color = palette.ink, textDecoration = TextDecoration.Underline)
                                )
                            )
                        ) { append("CC BY-SA 4.0") }
                        append(t(" wiederverwendbar.", " license.", ".", ".", ".", ".", ".", ".", "."))
                    }
                    Text(questionLicenseText, style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(20.dp))
                    HorizontalDivider(color = palette.ink)
                    Spacer(Modifier.height(20.dp))
                    Text(t("Lizenzen", "Licenses", "Licenze", "Licences", "Licencias", "Licenties", "Licencje", "Licenças", "Licence"), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    SettingsAction(
                        if (showFontLicenses) t("Schriftlizenzen ausblenden", "Hide font licenses", "Nascondi le licenze dei caratteri", "Masquer les licences des polices", "Ocultar licencias de fuentes", "Lettertypelicenties verbergen", "Ukryj licencje czcionek", "Ocultar licenças de tipos de letra", "Skrýt licence písem") else t("Schriftlizenzen anzeigen", "Show font licenses", "Mostra le licenze dei caratteri", "Afficher les licences des polices", "Mostrar licencias de fuentes", "Lettertypelicenties tonen", "Pokaż licencje czcionek", "Mostrar licenças de tipos de letra", "Zobrazit licence písem"),
                        marker = if (showFontLicenses) "−" else "+"
                    ) { showFontLicenses = !showFontLicenses }
                    if (showFontLicenses) {
                        Spacer(Modifier.height(8.dp))
                        val licenses = remember {
                            listOf("Gloock" to R.raw.gloock_ofl, "Inter" to R.raw.inter_ofl).map { (name, resource) ->
                                name to context.resources.openRawResource(resource).bufferedReader().use { it.readText() }
                            }
                        }
                        licenses.forEachIndexed { index, (name, license) ->
                            if (index > 0) Spacer(Modifier.height(20.dp))
                            Text(name, style = MaterialTheme.typography.labelLarge)
                            Spacer(Modifier.height(6.dp))
                            Text(license, style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(Modifier.height(8.dp))
                    }
                    SettingsAction(
                        if (showSoftwareLicenses) t("Softwarelizenzen ausblenden", "Hide software licenses", "Nascondi le licenze software", "Masquer les licences des logiciels", "Ocultar licencias de software", "Softwarelicenties verbergen", "Ukryj licencje oprogramowania", "Ocultar licenças de software", "Skrýt licence softwaru") else t("Softwarelizenzen anzeigen", "Show software licenses", "Mostra le licenze software", "Afficher les licences des logiciels", "Mostrar licencias de software", "Softwarelicenties tonen", "Pokaż licencje oprogramowania", "Mostrar licenças de software", "Zobrazit licence softwaru"),
                        marker = if (showSoftwareLicenses) "−" else "+"
                    ) { showSoftwareLicenses = !showSoftwareLicenses }
                    if (showSoftwareLicenses) {
                        Spacer(Modifier.height(8.dp))
                        Text("Mapsforge", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.height(6.dp))
                        val mapsforgeLicense = buildAnnotatedString {
                            append(t("Kartenbibliothek: ", "Map library: ", "Libreria di mappe: ", "Bibliothèque de cartes : ", "Biblioteca de mapas: ", "Kaartbibliotheek: ", "Biblioteka map: ", "Biblioteca de mapas: ", "Mapová knihovna: "))
                            withLink(
                                LinkAnnotation.Url(
                                    url = "https://github.com/mapsforge/mapsforge#license",
                                    styles = TextLinkStyles(
                                        style = SpanStyle(color = palette.ink, textDecoration = TextDecoration.Underline)
                                    )
                                )
                            ) { append("LGPL 3.0 · Linking Waiver") }
                        }
                        Text(mapsforgeLicense, style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(8.dp))
                    }
                    SettingsAction(
                        if (showMitLicense) t("MIT-Lizenz ausblenden", "Hide MIT License", "Nascondi la licenza MIT", "Masquer la licence MIT", "Ocultar licencia MIT", "MIT-licentie verbergen", "Ukryj licencję MIT", "Ocultar licença MIT", "Skrýt licenci MIT") else t("MIT-Lizenz anzeigen", "Show MIT License", "Mostra la licenza MIT", "Afficher la licence MIT", "Mostrar licencia MIT", "MIT-licentie tonen", "Pokaż licencję MIT", "Mostrar licença MIT", "Zobrazit licenci MIT"),
                        marker = if (showMitLicense) "−" else "+"
                    ) { showMitLicense = !showMitLicense }
                    if (showMitLicense) {
                        Spacer(Modifier.height(8.dp))
                        val mitLicense = remember {
                            context.resources.openRawResource(R.raw.mit_license).bufferedReader().use { it.readText() }
                        }
                        Text(mitLicense, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsAction(label: String, marker: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick).heightIn(min = 48.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.width(12.dp))
        Text(marker, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun DebateCredits(language: Language, onSource: () -> Unit) {
    val resources = LocalResources.current
    val configuration = LocalConfiguration.current
    var showLicense by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            Text("IBM Research, „Debate speeches dataset“. Thesen ausgewählt, übersetzt und als Fragen angepasst.",
                "IBM Research, “Debate speeches dataset”. Topics selected, translated and adapted into questions.",
                "IBM Research, “Debate speeches dataset”. Tesi selezionate, tradotte e adattate sotto forma di domande.",
                "IBM Research, « Debate speeches dataset ». Thèses sélectionnées, traduites et adaptées sous forme de questions.",
                "IBM Research, «Debate speeches dataset». Tesis seleccionadas, traducidas y adaptadas como preguntas.",
                "IBM Research, ‘Debate speeches dataset’. Stellingen geselecteerd, vertaald en aangepast tot vragen.",
                "IBM Research, „Debate speeches dataset”. Tezy wybrane, przetłumaczone i dostosowane do formy pytań.",
                "IBM Research, «Debate speeches dataset». Teses selecionadas, traduzidas e adaptadas sob a forma de perguntas.",
                "IBM Research, „Debate speeches dataset“. Teze vybrány, přeloženy a upraveny do podoby otázek.")[language],
            style = MaterialTheme.typography.bodySmall
        )
        val sourceLink = buildAnnotatedString {
            withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append(Text("Originalquelle", "Original source", "Fonte originale", "Source originale", "Fuente original", "Oorspronkelijke bron", "Źródło oryginalne", "Fonte original", "Původní zdroj")[language]) }
        }
        Text(sourceLink, modifier = Modifier.clickable(role = Role.Button, onClick = onSource), style = MaterialTheme.typography.bodySmall)
        val licenseLink = buildAnnotatedString {
            withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("CDLA-Permissive-2.0") }
        }
        Text(licenseLink, modifier = Modifier.clickable(role = Role.Button) { showLicense = !showLicense }, style = MaterialTheme.typography.bodySmall)
        if (showLicense) {
            val license = remember(resources, configuration) {
                resources.openRawResource(R.raw.cdla_permissive_2_0).bufferedReader().use { it.readText() }
            }
            Text(license, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun ColumnScope.GroupCardView(
    card: Card,
    language: Language,
    names: List<String>,
    member: Int,
    direction: Int,
    passTarget: Int?,
    position: Int,
    handoff: Boolean,
    role: Text?,
    onReveal: () -> Unit,
    onRole: (Text) -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    fun t(de: String, en: String, it: String = de, fr: String = de, es: String = de, nl: String = de, pl: String = de, pt: String = de, cs: String = de) = Text(de, en, it, fr, es, nl, pl, pt, cs)[language]
    val currentName = names.getOrNull(member)
    if (handoff) {
        CardArea(Modifier.weight(1f)) {
            QuestionText(
                if (currentName == null) t("Gebt das Handy weiter.", "Pass the phone on.", "Passate il telefono.", "Passez le téléphone.", "Pasad el teléfono.", "Geef de telefoon door.", "Podajcie telefon dalej.", "Passem o telemóvel.", "Předejte telefon dál.")
                else t("Gebt das Handy an $currentName weiter.", "Pass the phone to $currentName.", "Passate il telefono a $currentName.", "Passez le téléphone à $currentName.", "Pasad el teléfono a $currentName.", "Geef de telefoon aan $currentName.", "Przekażcie telefon. Następna osoba: $currentName.", "Passem o telemóvel a $currentName.", "Předejte telefon. Další na řadě: $currentName.")
            )
        }
        CardAction(t("Karte aufdecken", "Reveal card", "Scopri la carta", "Retourner la carte", "Descubrir carta", "Kaart omdraaien", "Odkryj kartę", "Virar carta", "Odkryt kartu"), onClick = onReveal, marker = ">>")
        return
    }

    Text(groupCardKindLabel(card.kind, language), style = MaterialTheme.typography.labelLarge)
    if (currentName != null) Text(t("$currentName ist dran", "It's $currentName's turn", "Tocca a $currentName", "C’est au tour de $currentName", "Le toca a $currentName", "$currentName is aan de beurt", "Teraz gra: $currentName", "É a vez de $currentName", "Na řadě: $currentName"), style = MaterialTheme.typography.bodySmall)
    val flow = card.groupFlow
    val choosingRole = flow is GroupFlow.Role && role == null
    val namedTask = if (currentName != null) groupNamedTask(card) else null
    val partners = remember(position, names, member) {
        if (namedTask != null) groupPartnerOptions(names.size, member).map { names[it] } else emptyList()
    }
    key(position) {
        CardArea(Modifier.weight(1f)) {
            if (choosingRole && flow is GroupFlow.Role) {
                QuestionText(t("Wie soll die nächste Person antworten?", "How should the next person answer?", "Come deve rispondere la prossima persona?", "Comment la personne suivante doit-elle répondre ?", "¿Cómo debe responder la siguiente persona?", "Hoe moet de volgende persoon antwoorden?", "Jak ma odpowiedzieć następna osoba?", "Como deve responder a próxima pessoa?", "Jak má odpovědět další osoba?"))
                Spacer(Modifier.height(16.dp))
                flow.choices.forEach { choice ->
                    TextAction(choice[language], onClick = { onRole(choice) })
                }
            } else {
                if (flow is GroupFlow.FollowUp) {
                    Text(t("Vorherige Frage", "Previous question", "Domanda precedente", "Question précédente", "Pregunta anterior", "Vorige vraag", "Poprzednie pytanie", "Pergunta anterior", "Předchozí otázka"), style = MaterialTheme.typography.labelLarge)
                    Text(flow.previousQuestion[language], style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(16.dp))
                }
                val displayedText = when {
                    currentName != null && card.kind == GroupCardType.REVERSE.kind -> {
                        val next = names[nextGroupMember(member, -direction, names.size)]
                        t("Die Richtung wird gewechselt. Als Nächstes ist $next dran. Du kannst aussetzen.", "The direction changes. $next is next. You can sit this turn out.", "Si cambia direzione. Ora tocca a $next. Puoi saltare il tuo turno.", "On change de sens. C’est maintenant au tour de $next. Tu peux passer ton tour.", "Se cambia de dirección. Ahora le toca a $next. Puedes pasar tu turno.", "De richting verandert. Hierna is $next aan de beurt. Je kunt je beurt overslaan.", "Kierunek gry się zmienia. Następna osoba: $next. Możesz pominąć swoją kolejkę.", "O sentido muda. A seguir é a vez de $next. Podes passar a tua vez.", "Směr hry se mění. Další na řadě: $next. Svůj tah můžeš vynechat.")
                    }
                    currentName != null && passTarget != null && card.kind == GroupCardType.PASS.kind -> {
                        val next = names[passTarget]
                        t("Gib das Handy an $next weiter. Die Runde wird bei dieser Person fortgesetzt. Du kannst aussetzen.", "Pass the phone to $next. The round continues from that person. You can sit this turn out.", "Passa il telefono a $next. Il giro prosegue da questa persona. Puoi saltare il tuo turno.", "Passe le téléphone à $next. La partie reprend avec cette personne. Tu peux passer ton tour.", "Pasa el teléfono a $next. La ronda continúa a partir de esa persona. Puedes pasar tu turno.", "Geef de telefoon aan $next. De ronde gaat verder vanaf die persoon. Je kunt je beurt overslaan.", "Przekaż telefon. Następna osoba: $next. Gra toczy się dalej od tej osoby. Możesz pominąć swoją kolejkę.", "Passa o telemóvel a $next. A ronda continua a partir dessa pessoa. Podes passar a tua vez.", "Předej telefon. Další na řadě: $next. Odtud hra pokračuje dál. Svůj tah můžeš vynechat.")
                    }
                    namedTask != null -> namedTask[language]
                    else -> card.text[language]
                }
                if (namedTask != null && partners.isNotEmpty()) {
                    Text(groupPartnerPrompt(partners, language), style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(12.dp))
                } else if (namedTask != null) {
                    Text(t("Es ist keine weitere Person eingetragen.", "No other person has been added.", "Non è stata aggiunta nessun’altra persona.", "Aucune autre personne n’a été ajoutée.", "No se ha añadido ninguna otra persona.", "Er is geen andere persoon toegevoegd.", "Nie dodano żadnej innej osoby.", "Não foi acrescentada mais nenhuma pessoa.", "Není přidána žádná další osoba."), style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(12.dp))
                }
                QuestionText(displayedText)
                if (role != null) {
                    Spacer(Modifier.height(16.dp))
                    Text(role[language], style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
    CardAction(Text("Nächste Karte", "Next card", "Carta successiva", "Carte suivante", "Siguiente carta", "Volgende kaart", "Następna karta", "Carta seguinte", "Další karta")[language], onClick = if (choosingRole) onSkip else onNext, marker = ">>")
}

@Composable
private fun InterCardHelp(language: Language) {
    fun t(de: String, en: String, it: String = de, fr: String = de) = Text(de, en, it, fr)[language]
    val entries = if (language == Language.CS) listOf(
        Triple("Rčení", "Přeložte nebo porovnejte rčení ze svých jazyků. Karta vám řekne, co dělat.", false),
        Triple("Tři tvrzení", "Řekni o sobě tři věci. Jedna je vymyšlená a druhá osoba hádá která.", false),
        Triple("Společně", "Splňte úkol společně.", false),
        Triple("Hádání", "Polož druhé osobě hádanku. Pokusí se najít správnou odpověď.", false),
        Triple("Geo", "Otevřete mapu světa. Jedna osoba na ní ukáže požadované místo. Potom si o otázce popovídejte.", false),
        Triple("Slova na obrázku", "Pomocí obrázku vysvětlete, jak se to, co znázorňuje, řekne ve vašich jazycích.", false),
        Triple("Objevování slov", "Povídejte si o slovech ze svých jazyků a vysvětlete, co pro vás znamenají.", false),
        Triple("Srovnání každodennosti", "Povězte si, jak něco probíhá ve vašem každodenním životě. Co je podobné a co odlišné?", false),
        Triple("Něco ke sdílení", "Vyberte něco ze svého každodenního života, co byste druhé osobě rádi ukázali nebo darovali, a vysvětlete proč.", false),
        Triple("Změna perspektivy", "Podívejte se na svůj každodenní život z jiné perspektivy, například očima hosta nebo svého mladšího já.", false)
    ) else if (language == Language.PT) listOf(
        Triple("Expressão", "Traduzam ou comparem expressões das vossas línguas. A carta indica o que fazer.", false),
        Triple("Três afirmações", "Conta três coisas sobre ti. Uma é inventada; a outra pessoa adivinha qual.", false),
        Triple("Em conjunto", "Façam a atividade juntos.", false),
        Triple("Adivinhar", "Faz uma pergunta à outra pessoa e deixa-a tentar adivinhar a resposta.", false),
        Triple("Geo", "Abram o mapa do mundo. Uma pessoa indica o lugar pedido. Depois conversem sobre a pergunta.", false),
        Triple("Palavras em imagens", "Usem uma imagem para explicar como se chama o que está representado em cada uma das vossas línguas.", false),
        Triple("Descobrir palavras", "Conversem sobre palavras das vossas línguas e expliquem o que significam para vocês.", false),
        Triple("Comparar o dia a dia", "Contem como algo acontece no vosso dia a dia. O que é semelhante e o que é diferente?", false),
        Triple("Algo para partilhar", "Escolham algo do vosso dia a dia que gostassem de mostrar ou oferecer à outra pessoa e expliquem porquê.", false),
        Triple("Mudar de perspetiva", "Olhem para o vosso dia a dia de outra perspetiva, por exemplo, com os olhos de uma visita ou de quando eram mais novos.", false)
    ) else if (language == Language.PL) listOf(
        Triple("Wyrażenie", "Przetłumaczcie lub porównajcie wyrażenia z waszych języków. Karta mówi, co zrobić.", false),
        Triple("Trzy stwierdzenia", "Opowiedz o sobie trzy rzeczy. Jedna jest zmyślona, a druga osoba zgaduje która.", false),
        Triple("Razem", "Wykonajcie zadanie wspólnie.", false),
        Triple("Zgadywanie", "Zadaj drugiej osobie zagadkę. Spróbuje znaleźć odpowiedź.", false),
        Triple("Geo", "Otwórzcie mapę świata. Jedna osoba wskazuje na niej podane miejsce. Następnie porozmawiajcie o pytaniu.", false),
        Triple("Słowa na obrazkach", "Korzystając z obrazka, wyjaśnijcie, jak to, co przedstawia, nazywa się w waszych językach.", false),
        Triple("Odkrywanie słów", "Porozmawiajcie o słowach z waszych języków i wyjaśnijcie, co dla was znaczą.", false),
        Triple("Porównanie codzienności", "Opowiedzcie, jak coś wygląda w waszym codziennym życiu. Co jest podobne, a co się różni?", false),
        Triple("Coś, czym można się podzielić", "Wybierzcie coś ze swojego codziennego życia, co chcecie pokazać lub podarować drugiej osobie, i wyjaśnijcie dlaczego.", false),
        Triple("Zmiana perspektywy", "Spójrzcie na swoją codzienność z innej perspektywy, na przykład oczami gościa albo siebie z młodszych lat.", false)
    ) else if (language == Language.NL) listOf(
        Triple("Uitdrukking", "Vertaal of vergelijk uitdrukkingen uit jullie talen. Op de kaart staat wat jullie doen.", false),
        Triple("Drie beweringen", "Vertel drie dingen over jezelf. Eén is verzonnen; de ander raadt welke.", false),
        Triple("Samen", "Doe de opdracht samen.", false),
        Triple("Raden", "Stel de ander een raadselvraag. Die probeert het antwoord te vinden.", false),
        Triple("Geo", "Open de wereldkaart. Eén persoon wijst de gevraagde plek aan. Praat daarna over de vraag.", false),
        Triple("Woorden in beeld", "Gebruik een afbeelding om uit te leggen hoe wat erop staat in jullie talen heet.", false),
        Triple("Woorden ontdekken", "Praat over woorden uit jullie talen en leg uit wat ze voor jullie betekenen.", false),
        Triple("Dagelijks leven vergelijken", "Vertel allebei hoe iets in jullie dagelijks leven gaat. Wat is hetzelfde en wat verschilt?", false),
        Triple("Iets om te delen", "Kies iets uit je dagelijks leven dat je de ander wilt laten zien of cadeau wilt doen. Vertel waarom.", false),
        Triple("Ander perspectief", "Kijk vanuit een ander perspectief naar jullie dagelijks leven, bijvoorbeeld door de ogen van een gast of van jezelf als kind.", false)
    ) else if (language == Language.ES) listOf(
        Triple("Expresión", "Traducid o comparad expresiones de vuestros idiomas. La carta os indica qué hacer.", false),
        Triple("Tres afirmaciones", "Cuenta tres cosas sobre ti. Una es inventada: la otra persona adivina cuál.", false),
        Triple("En común", "Haced la actividad juntos.", false),
        Triple("Adivina", "Haz una pregunta a la otra persona para que intente adivinar la respuesta.", false),
        Triple("Geo", "Abrid el mapa del mundo. Una persona señala el lugar indicado. Después hablad sobre la pregunta.", false),
        Triple("Palabras en imágenes", "Usad una imagen para explicar cómo se llama lo que aparece en cada uno de vuestros idiomas.", false),
        Triple("Descubrir palabras", "Hablad de palabras de vuestros idiomas y explicad qué significan para vosotros.", false),
        Triple("Comparar el día a día", "Contad cómo es algo en vuestra vida cotidiana. ¿Qué se parece y qué es diferente?", false),
        Triple("Algo para compartir", "Elegid algo de vuestra vida cotidiana que os gustaría enseñar o regalar a la otra persona y explicad por qué.", false),
        Triple("Cambio de perspectiva", "Mirad vuestra vida cotidiana desde otra perspectiva, por ejemplo, con los ojos de un invitado o de cuando erais más jóvenes.", false)
    ) else listOf(
        Triple(t("Redewendung", "Expression", "Modo di dire", "Expression"), t("Übersetzt oder vergleicht Redewendungen aus euren Sprachen. Die Karte sagt euch, was zu tun ist.", "Translate or compare expressions from your languages. The card tells you what to do.", "Traducete o confrontate modi di dire delle vostre lingue. La carta vi dice cosa fare.", "Traduisez ou comparez des expressions de vos langues. La carte vous indique quoi faire."), false),
        Triple(t("Drei Aussagen", "Three statements", "Tre affermazioni", "Trois affirmations"), t("Erzähle drei Dinge über dich. Eines davon ist erfunden – die andere Person rät, welches es ist.", "Share three things about yourself. One is made up; the other person guesses which one.", "Racconta tre cose su di te. Una è inventata: l’altra persona indovina quale.", "Dis trois choses sur toi. L’une est inventée : l’autre personne devine laquelle."), false),
        Triple(t("Zusammen", "Together", "Insieme", "Ensemble"), t("Löst die Aufgabe gemeinsam.", "Complete the activity together.", "Svolgete l’attività insieme.", "Réalisez l’activité ensemble."), false),
        Triple(t("Raten", "Guess", "Indovina", "Devinette"), t("Stelle der anderen Person eine Rätselfrage. Sie versucht, die richtige Antwort zu finden.", "Ask the other person a question and let them guess the answer.", "Poni all’altra persona una domanda a indovinello. Cercherà di trovare la risposta giusta.", "Pose une devinette à l’autre personne. Elle essaie de trouver la réponse."), false),
        Triple(t("Geo", "Geo", "Geo", "Géo"), t("Öffnet die Weltkarte. Eine Person zeigt darauf, wonach gefragt wird. Sprecht anschließend über die Frage.", "Open the world map. One person points out the requested place. Then talk about the question.", "Aprite la mappa del mondo. Una persona indica il luogo richiesto. Poi parlate della domanda.", "Ouvrez la carte du monde. Une personne y montre le lieu demandé. Discutez ensuite de la question."), false),
        Triple(t("Sprachbild", "Picture words", "Parole per immagini", "Les mots en image"), t("Erklärt anhand eines Bildes, wie das Abgebildete in eurer jeweiligen Sprache heißt.", "Use a picture to explain what the thing shown is called in each of your languages.", "Usate un’immagine per spiegare come si chiama ciò che è raffigurato in ciascuna delle vostre lingue.", "À l’aide d’une image, expliquez comment ce qui est représenté se dit dans chacune de vos langues."), false),
        Triple(t("Sprachkunde", "Language", "Alla scoperta delle parole", "À la découverte des mots"), t("Sprecht über Wörter aus euren Sprachen und erklärt, was sie für euch bedeuten.", "Talk about words from your languages and explain what they mean to you.", "Parlate di parole delle vostre lingue e spiegate che cosa significano per voi.", "Parlez de mots de vos langues et expliquez ce qu’ils signifient pour vous."), false),
        Triple(t("Alltagsvergleich", "Everyday comparison", "Confronto quotidiano", "Comparer le quotidien"), t("Erzählt beide, wie etwas in eurem Alltag abläuft. Was ist ähnlich, was verschieden?", "Each of you describes how something works in your everyday life. What is similar, and what is different?", "Raccontate entrambi come si svolge qualcosa nella vostra vita quotidiana. Che cosa è simile e che cosa è diverso?", "Expliquez chacun comment les choses se passent dans votre quotidien. Qu’est-ce qui se ressemble et qu’est-ce qui change ?"), false),
        Triple(t("Mitbringsel", "Something to share", "Qualcosa da condividere", "À partager"), t("Wählt etwas aus eurem Alltag, das ihr der anderen Person gerne zeigen oder schenken würdet, und erzählt, warum.", "Choose something from your everyday life that you would like to show or give to the other person, and explain why.", "Scegliete qualcosa della vostra vita quotidiana che vorreste mostrare o regalare all’altra persona e spiegate perché.", "Choisissez quelque chose de votre quotidien que vous aimeriez montrer ou offrir à l’autre personne et expliquez pourquoi."), false),
        Triple(t("Perspektivwechsel", "A different perspective", "Cambio di prospettiva", "Changement de perspective"), t("Betrachtet euren Alltag aus einer anderen Perspektive, zum Beispiel mit den Augen eines Gastes oder eures jüngeren Ichs.", "Look at your everyday lives from another perspective, for example through the eyes of a guest or your younger self.", "Guardate la vostra vita quotidiana da un’altra prospettiva, per esempio attraverso gli occhi di un ospite o di voi stessi da più giovani.", "Regardez votre quotidien sous un autre angle, par exemple avec les yeux d’un invité ou de la personne que vous étiez plus jeune."), false)
    )
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(Text("Spezialkarten", "Special cards", "Carte speciali", "Cartes spéciales", "Cartas especiales", "Speciale kaarten", "Karty specjalne", "Cartas especiais", "Speciální karty")[language], style = MaterialTheme.typography.titleLarge)
        entries.forEach { (title, description, planned) ->
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(description, style = MaterialTheme.typography.bodyMedium)
                if (planned) Text(Text("Geplant", "Planned", "Previsto", "Prévu", "Previsto", "Gepland", "W planach", "Previsto", "V plánu")[language], style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun GroupCardHelp(language: Language) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(Text("Spezialkarten", "Special cards", "Carte speciali", "Cartes spéciales", "Cartas especiales", "Speciale kaarten", "Karty specjalne", "Cartas especiais", "Speciální karty")[language], style = MaterialTheme.typography.titleLarge)
        GroupCardType.entries.forEach { type ->
            val moods = GroupCategory.entries
                .filter { category -> category.deck.cards.any { it.kind == type.kind } }
                .joinToString(" · ") { it.deck.title[language] }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(groupCardHelpTitle(type, language), style = MaterialTheme.typography.titleMedium)
                Text(groupCardHelpExplanation(type, language), style = MaterialTheme.typography.bodyMedium)
                Text(moods, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun RetroLiftCredits(language: Language, onSource: () -> Unit, onLicense: () -> Unit) {
    Row(verticalAlignment = Alignment.Top) {
        CreativeCommonsMark()
        Spacer(Modifier.width(6.dp))
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                Text("Icebreaker questions von RetroLift (fun-retro.com), AIYUN. Ausgewählt, übersetzt und teilweise angepasst.",
                    "Icebreaker questions by RetroLift (fun-retro.com), AIYUN. Selected, translated and partly adapted.",
                    "Icebreaker questions di RetroLift (fun-retro.com), AIYUN. Contenuti selezionati, tradotti e parzialmente adattati.",
                    "Icebreaker questions de RetroLift (fun-retro.com), AIYUN. Questions sélectionnées, traduites et en partie adaptées.",
                    "Icebreaker questions de RetroLift (fun-retro.com), AIYUN. Preguntas seleccionadas, traducidas y parcialmente adaptadas.",
                    "Icebreaker questions van RetroLift (fun-retro.com), AIYUN. Vragen geselecteerd, vertaald en deels aangepast.",
                    "Icebreaker questions od RetroLift (fun-retro.com), AIYUN. Pytania wybrane, przetłumaczone i częściowo dostosowane.",
                    "Icebreaker questions de RetroLift (fun-retro.com), AIYUN. Perguntas selecionadas, traduzidas e parcialmente adaptadas.",
                    "Icebreaker questions od RetroLift (fun-retro.com), AIYUN. Otázky vybrány, přeloženy a částečně upraveny.")[language],
                style = MaterialTheme.typography.bodySmall
            )
            val sourceLink = buildAnnotatedString {
                withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
                    append(Text("Originalquelle", "Original source", "Fonte originale", "Source originale", "Fuente original", "Oorspronkelijke bron", "Źródło oryginalne", "Fonte original", "Původní zdroj")[language])
                }
            }
            Text(sourceLink, modifier = Modifier.clickable(role = Role.Button, onClick = onSource), style = MaterialTheme.typography.bodySmall)
            val licenseLink = buildAnnotatedString {
                withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("CC BY 4.0") }
            }
            Text(licenseLink, modifier = Modifier.clickable(role = Role.Button, onClick = onLicense), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun CreativeCommonsMark() {
    val ink = MaterialTheme.colorScheme.onSurface
    val background = MaterialTheme.colorScheme.surface
    val colors = ColorMatrix(floatArrayOf(
        background.red - ink.red, 0f, 0f, 0f, ink.red * 255f,
        background.green - ink.green, 0f, 0f, 0f, ink.green * 255f,
        background.blue - ink.blue, 0f, 0f, 0f, ink.blue * 255f,
        0f, 0f, 0f, 1f, 0f
    ))
    Image(
        painter = painterResource(R.drawable.cc_mark),
        contentDescription = null,
        modifier = Modifier.size(20.dp),
        colorFilter = ColorFilter.colorMatrix(colors)
    )
}

@Composable
private fun CardArea(
    modifier: Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(
            Modifier.weight(1f).editorialScroll()
                .padding(top = 26.dp, end = 12.dp, bottom = 24.dp),
            content = content
        )
    }
}

@Composable
private fun LanguageToggle(label: String, checked: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { onClick() })
        Text(label)
    }
}

