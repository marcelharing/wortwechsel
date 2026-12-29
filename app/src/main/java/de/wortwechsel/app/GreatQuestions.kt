package de.wortwechsel.app

private fun classic(
    de: String, en: String, it: String, es: String, fr: String, nl: String, pl: String, pt: String, cs: String,
    sourceDe: String, sourceEn: String,
    contextDe: String, contextEn: String,
    url: String
) = Card(Text(de, en, it, fr = fr, es = es, nl = nl, pl = pl, pt = pt, cs = cs), details = CardContext(greatQuestionSource(sourceDe, sourceEn), greatQuestionContext(contextDe, contextEn), url))

private const val TOLSTOY = "https://www.marxists.org/archive/tolstoy/1903/three-questions.html"
private const val KANT = "https://www.korpora.org/kant/aa09/025"

internal val greatQuestionsDeck = Deck(
    Text("Große Fragen", "Big Questions", "Le grandi domande", "Les grandes questions", "Las grandes preguntas", "Grote vragen", "Wielkie pytania", "Grandes perguntas", "Velké otázky"),
    Text("von Tolstoi bis Camus.", "From Tolstoy to Camus.", "Da Tolstoj a Camus.", "De Tolstoï à Camus.", "De Tolstói a Camus.", "Van Tolstoj tot Camus.", "Od Tołstoja do Camusa.", "De Tolstói a Camus.", "Od Tolstého po Camuse."),
    listOf(
        classic(
            "Wann ist der richtige Zeitpunkt, etwas zu tun?", "When is the right time to do something?", "Quando è il momento giusto per fare qualcosa?", "¿Cuándo es el momento adecuado para hacer algo?", "Quel est le bon moment pour faire quelque chose ?", "Wanneer is het juiste moment om iets te doen?", "Kiedy jest właściwy moment, żeby coś zrobić?", "Qual é o momento certo para fazer alguma coisa?", "Kdy je správný čas něco udělat?",
            "Leo Tolstoi · Drei Fragen · 1885 · sinngemäß übertragen, Fragen des Königs", "Leo Tolstoy · Three Questions · 1885 · paraphrased, the king's questions",
            "Ein König sucht Antworten auf drei grundlegende Fragen, weil er glaubt, damit in Zukunft kein Scheitern mehr erleben zu müssen. Mit der ersten Frage möchte er wissen, wie er immer den richtigen Zeitpunkt erkennt. Die Geschichte stellt diese Sehnsucht nach Sicherheit auf die Probe.",
            "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. With the first, he wants to know how to recognize the right time. The story puts this longing for certainty to the test.", TOLSTOY
        ),
        classic(
            "Auf welchen Menschen soll ich hören?", "Which person should I listen to?", "Quale persona dovrei ascoltare?", "¿A qué persona debería escuchar?", "Quelle personne dois-je écouter ?", "Naar welke persoon moet ik luisteren?", "Której osoby powinienem słuchać?", "Que pessoa devo ouvir?", "Kterého člověka mám poslouchat?",
            "Leo Tolstoi · Drei Fragen · 1885 · sinngemäß übertragen, Fragen des Königs", "Leo Tolstoy · Three Questions · 1885 · paraphrased, the king's questions",
            "Ein König sucht Antworten auf drei grundlegende Fragen, weil er glaubt, damit in Zukunft kein Scheitern mehr erleben zu müssen. Mit seiner zweiten Frage will der König wissen, welche Menschen für ihn wichtig sind und mit welchen er sich umgeben sollte. Die Menschen, die er um Rat bittet, geben ihm unterschiedliche Antworten.",
            "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. With his second question, he wants to know which people matter most and whose company he should seek. Those he asks for advice give different answers.", TOLSTOY
        ),
        classic(
            "Was ist das Wichtigste, das ich tun kann?", "What is the most important thing I can do?", "Qual è la cosa più importante che posso fare?", "¿Qué es lo más importante que puedo hacer?", "Quelle est la chose la plus importante que je puisse faire ?", "Wat is het belangrijkste dat ik kan doen?", "Co najważniejszego mogę zrobić?", "Qual é a coisa mais importante que posso fazer?", "Co je to nejdůležitější, co mohu udělat?",
            "Leo Tolstoi · Drei Fragen · 1885 · sinngemäß übertragen, Fragen des Königs", "Leo Tolstoy · Three Questions · 1885 · paraphrased, the king's questions",
            "Ein König sucht Antworten auf drei grundlegende Fragen, weil er glaubt, damit in Zukunft kein Scheitern mehr erleben zu müssen. Der König sucht nach der wichtigsten Handlung, die er ausführen soll. Bei einem Einsiedler erlebt er, wie eine unerwartete Begegnung ändern kann, was gerade zählt.",
            "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. He wants to know the most important thing to do. Visiting a hermit, he discovers how an unexpected encounter can change what matters in the moment.", TOLSTOY
        ),
        classic(
            "Was kann ich wissen?", "What can I know?", "Che cosa posso sapere?", "¿Qué puedo saber?", "Que puis-je savoir ?", "Wat kan ik weten?", "Co mogę wiedzieć?", "O que posso saber?", "Co mohu vědět?",
            "Immanuel Kant · Logik, Einleitung · 1800 · Originalfrage", "Immanuel Kant · Logik (Logic), Introduction · 1800 · original question, translated",
            "Kant fragt nach den Möglichkeiten und Grenzen unseres Wissens. Im Gespräch kann man mit einer Überzeugung anfangen, bei der man sich ziemlich sicher ist.",
            "Kant asks about the possibilities and limits of knowledge. You might begin by discussing a belief you feel fairly certain about.", KANT
        ),
        classic(
            "Was soll ich tun?", "What should I do?", "Che cosa devo fare?", "¿Qué debo hacer?", "Que dois-je faire ?", "Wat moet ik doen?", "Co powinienem czynić?", "O que devo fazer?", "Co mám dělat?",
            "Immanuel Kant · Logik, Einleitung · 1800 · Originalfrage", "Immanuel Kant · Logik (Logic), Introduction · 1800 · original question, translated",
            "Kant stellt hier die Frage nach dem moralisch richtigen Handeln. Ein konkreter Einstieg wäre eine Situation, in der das Richtige und das Bequeme auseinanderlagen.",
            "Kant asks what is morally right to do. You might begin with a situation where doing the right thing and doing the easy thing pulled in different directions.", KANT
        ),
        classic(
            "Was darf ich hoffen?", "What may I hope?", "Che cosa posso sperare?", "¿Qué puedo esperar?", "Que puis-je espérer ?", "Wat mag ik hopen?", "Na co mogę mieć nadzieję?", "O que posso esperar?", "V co smím doufat?",
            "Immanuel Kant · Logik, Einleitung · 1800 · Originalfrage", "Immanuel Kant · Logik (Logic), Introduction · 1800 · original question, translated",
            "Kant ordnet die Frage der Religion zu. Für das Gespräch lässt sie sich auch persönlich lesen: Worauf hoffe ich, obwohl ich den Ausgang nicht kontrollieren kann?",
            "Kant relates this question to religion. It can also be understood personally: What do I hope for even though I cannot control the outcome?", KANT
        ),
        classic(
            "Würdest du dein Leben noch einmal genauso leben wollen – und danach noch unzählige Male?", "Would you want to live your life exactly as it is again, and then countless more times?", "Vorresti vivere di nuovo la tua vita esattamente nello stesso modo, e poi ancora innumerevoli volte?", "¿Querrías vivir tu vida otra vez exactamente igual y después innumerables veces más?", "Voudrais-tu revivre ta vie exactement de la même façon, puis encore d'innombrables fois ?", "Zou je je leven nog eens precies hetzelfde willen leven, en daarna nog ontelbare keren?", "Czy chciałbyś przeżyć swoje życie jeszcze raz dokładnie tak samo, a potem jeszcze niezliczoną liczbę razy?", "Gostarias de voltar a viver a tua vida exatamente da mesma forma e depois ainda inúmeras vezes?", "Chtěl bys svůj život prožít znovu úplně stejně a potom ještě nesčetněkrát?",
            "Eigene Frage nach Friedrich Nietzsche · Die fröhliche Wissenschaft, § 341 · 1882", "Original question inspired by Friedrich Nietzsche · Die fröhliche Wissenschaft (The Gay Science), § 341 · 1882",
            "Ein Dämon kündigt an, dass alles wiederkehrt: die schönen und die schmerzhaften Momente, bis ins kleinste Detail. Entscheidend ist, wie man auf diese Vorstellung reagiert.",
            "A demon announces that everything will recur: joyful and painful moments, down to the smallest detail. The question is how one responds to this idea.",
            "https://www.nietzschesource.org/texts/eKGWB/FW"
        ),
        classic(
            "Was würdest du auch dann weiter tun, wenn niemand dich dafür lobt?", "What would you keep doing even if no one praised you for it?", "Che cosa continueresti a fare anche se nessuno ti elogiasse per questo?", "¿Qué seguirías haciendo aunque nadie te elogiara por ello?", "Que continuerais-tu à faire même si personne ne te félicitait pour cela ?", "Wat zou je blijven doen, ook als niemand je ervoor zou prijzen?", "Co robiłbyś nadal, nawet gdyby nikt cię za to nie chwalił?", "O que continuarias a fazer mesmo que ninguém te elogiasse por isso?", "Co bys dělal dál, i kdyby tě za to nikdo nechválil?",
            "Eigene Frage nach Rainer Maria Rilke · Briefe an einen jungen Dichter, erster Brief · 1903", "Original question inspired by Rainer Maria Rilke · Briefe an einen jungen Dichter (Letters to a Young Poet), first letter · 1903",
            "Ein junger Dichter bittet Rilke um ein Urteil über seine Verse. Rilke schlägt ihm stattdessen vor, sich selbst zu fragen: „Muß ich schreiben?“",
            "A young poet asks Rilke to judge his verses. Rilke suggests asking himself instead whether he must write.",
            "https://rilke.de/briefe/170203.htm"
        ),
        classic(
            "Wie kann dir die Wissenschaft bei einer Lebensentscheidung helfen und was musst du selbst entscheiden?", "How can science help you with a life decision, and what must you decide for yourself?", "In che modo la scienza può aiutarti a prendere una decisione sulla tua vita e che cosa devi decidere da solo?", "¿Cómo puede ayudarte la ciencia a tomar una decisión vital y qué debes decidir por ti mismo?", "Comment la science peut-elle t'aider à prendre une décision de vie, et que dois-tu décider toi-même ?", "Hoe kan de wetenschap je helpen bij een levensbeslissing en wat moet je zelf beslissen?", "Jak nauka może pomóc ci w podjęciu życiowej decyzji, a o czym musisz zdecydować sam?", "Como te pode a ciência ajudar numa decisão de vida e o que tens de decidir por ti próprio?", "Jak ti může věda pomoci při životním rozhodnutí a o čem musíš rozhodnout sám?",
            "Eigene Frage nach Max Weber · Wissenschaft als Beruf · Vortrag 1917, Veröffentlichung 1919", "Original question inspired by Max Weber · Wissenschaft als Beruf (Science as a Vocation) · lecture 1917, published 1919",
            "Weber greift Tolstois Fragen „Was sollen wir tun? Wie sollen wir leben?“ auf. Er unterscheidet zwischen dem, was Wissenschaft klären kann, und der Wahl, nach welchen Werten man leben will.",
            "Weber returns to Tolstoy's questions about what to do and how to live. He distinguishes what science can clarify from the choice of which values to live by.",
            "https://de.wikisource.org/wiki/Wissenschaft_als_Beruf"
        ),
        classic(
            "Was würdest du anders machen, wenn niemand je davon erfahren könnte?", "What would you do differently if no one could ever find out?", "Che cosa faresti diversamente se nessuno potesse mai venirlo a sapere?", "¿Qué harías de otra manera si nadie pudiera llegar a enterarse?", "Que ferais-tu autrement si personne ne pouvait jamais l'apprendre ?", "Wat zou je anders doen als niemand er ooit achter kon komen?", "Co zrobiłbyś inaczej, gdyby nikt nigdy nie mógł się o tym dowiedzieć?", "O que farias de forma diferente se ninguém pudesse alguma vez descobrir?", "Co bys udělal jinak, kdyby se to nikdo nikdy nemohl dozvědět?",
            "Eigene Frage nach Platon · Politeia, Buch II: Ring des Gyges · ca. 4. Jh. v. Chr.", "Original question inspired by Plato · Republic, Book II: Ring of Gyges · around the 4th century BC",
            "Glaukon erzählt von einem Ring, der unsichtbar macht. Damit fordert er Sokrates heraus: Handeln wir gerecht, weil wir es für richtig halten, oder weil andere uns beobachten?",
            "Glaucon tells the story of a ring that makes its wearer invisible. He challenges Socrates: Do we act justly because we believe it is right, or because others are watching?",
            "https://www.gutenberg.org/cache/epub/150/pg150-images.html"
        ),
        classic(
            "Betrachtest du dich manchmal aus den Augen der anderen oder definierst du dein Selbstbild völlig unabhängig?", "Do you sometimes see yourself through other people's eyes, or do you define your self-image completely independently?", "A volte ti guardi attraverso gli occhi degli altri o definisci l'immagine che hai di te in modo del tutto indipendente?", "¿A veces te ves a través de los ojos de los demás o defines la imagen que tienes de ti de forma totalmente independiente?", "Te vois-tu parfois à travers les yeux des autres ou définis-tu l'image que tu as de toi de façon totalement indépendante ?", "Bekijk je jezelf soms door de ogen van anderen of bepaal je je zelfbeeld volledig onafhankelijk?", "Czy czasem patrzysz na siebie oczami innych, czy określasz obraz samego siebie całkowicie niezależnie?", "Às vezes vês-te pelos olhos dos outros ou defines a imagem que tens de ti de forma totalmente independente?", "Díváš se na sebe někdy očima druhých, nebo si svůj obraz vytváříš zcela nezávisle?",
            "Eigene Frage nach Mary Shelley · Frankenstein, Band II, Kapitel 5 · 1818", "Original question inspired by Mary Shelley · Frankenstein, Volume II, Chapter 5 · 1818",
            "Frankensteins Geschöpf beobachtet eine Familie, ohne dazuzugehören. Es fragt sich, was es eigentlich ist und ob es ein Monster sei. Die Frage greift auf, wie der Blick anderer das Selbstbild prägt.",
            "Frankenstein's creature observes a family without belonging. It wonders what it is and whether it is a monster. The question explores how others' views shape our self-image.",
            "https://knarf.english.upenn.edu/1818v2/f2505.html"
        ),
        classic(
            "Worauf kannst du dich selbst nach einer Enttäuschung immer noch freuen?", "What can you still look forward to after a disappointment?", "Che cosa puoi ancora aspettare con piacere anche dopo una delusione?", "¿Qué puedes seguir esperando con ilusión incluso después de una decepción?", "De quoi peux-tu encore te réjouir à l'avance après une déception ?", "Waar kun je je ook na een teleurstelling nog op verheugen?", "Na co możesz nadal czekać z radością nawet po rozczarowaniu?", "O que podes continuar a aguardar com entusiasmo mesmo depois de uma desilusão?", "Na co se můžeš těšit i po zklamání?",
            "Eigene Frage nach Jane Austen · Pride and Prejudice (Stolz und Vorurteil), Kapitel 27 · 1813", "Original question inspired by Jane Austen · Pride and Prejudice, Chapter 27 · 1813",
            "Elizabeths Tante neckt sie, weil ihr Schwarm George Wickham sich inzwischen für eine andere Frau interessiert. Als die Tante sie zu einer Reise einlädt, ist Elizabeth begeistert und fragt scherzhaft, was junge Männer schon gegen Felsen und Berge seien.",
            "Elizabeth's aunt teases her because her romantic interest, George Wickham, is now pursuing another woman. When her aunt invites her on a trip, Elizabeth is delighted and jokingly asks what young men are compared with rocks and mountains.",
            "https://austen.unl.edu/visualizations/pride_and_prejudice/27"
        ),
        classic(
            "Was tust du für andere?", "What are you doing for others?", "Che cosa fai per gli altri?", "¿Qué haces por los demás?", "Que fais-tu pour les autres ?", "Wat doe je voor anderen?", "Co robisz dla innych?", "O que fazes pelos outros?", "Co děláš pro druhé?",
            "Verkürzt nach Martin Luther King Jr. · Three Dimensions of a Complete Life, in Strength to Love · 1963", "Shortened from Martin Luther King Jr. · Three Dimensions of a Complete Life, in Strength to Love · 1963",
            "King stellt die Frage in einer Predigt über ein erfülltes Leben. Er spricht darüber, über die eigenen Interessen hinauszublicken und Verantwortung für andere Menschen zu übernehmen.",
            "King poses this question in a sermon about a complete life. He speaks about looking beyond one's own interests and accepting responsibility for others.",
            "https://quoteinvestigator.com/2016/01/18/altruism/"
        ),
        classic(
            "Warum gelingt es Gesellschaften manchmal leichter, Waffen bereitzustellen als Bildung?", "Why do societies sometimes find it easier to provide weapons than education?", "Perché a volte per le società è più facile fornire armi che istruzione?", "¿Por qué a veces a las sociedades les resulta más fácil proporcionar armas que educación?", "Pourquoi est-il parfois plus facile pour les sociétés de fournir des armes que de l'éducation ?", "Waarom lukt het samenlevingen soms gemakkelijker om wapens te verstrekken dan onderwijs?", "Dlaczego społeczeństwom czasem łatwiej jest dostarczać broń niż zapewniać edukację?", "Porque é que, por vezes, é mais fácil para as sociedades fornecer armas do que educação?", "Proč je pro společnosti někdy snazší poskytovat zbraně než vzdělání?",
            "Eigene Frage nach Malala Yousafzai · Nobelpreisrede · 10. Dezember 2014", "Original question inspired by Malala Yousafzai · Nobel Lecture · December 10, 2014",
            "In ihrer Rede setzt sich Malala für das Recht aller Kinder auf Bildung ein. Sie fragt, warum es leicht sei, Waffen zu geben, aber schwer, Bücher zu geben.",
            "In her lecture, Malala advocates every child's right to education. She asks why it is easy to give guns but hard to give books.",
            "https://www.nobelprize.org/prizes/peace/2014/yousafzai/lecture/"
        ),
        classic(
            "Was gibt dir das Gefühl, irgendwo dazuzugehören?", "What gives you a sense of belonging?", "Che cosa ti dà la sensazione di appartenere a un luogo o a una comunità?", "¿Qué te hace sentir que perteneces a algún lugar?", "Qu'est-ce qui te donne le sentiment d'appartenir à un lieu ou à un groupe ?", "Wat geeft je het gevoel dat je ergens bij hoort?", "Co daje ci poczucie, że gdzieś przynależysz?", "O que te dá a sensação de pertencer a algum lugar?", "Co ti dává pocit, že někam patříš?",
            "Eigene Frage nach Simone Weil · L’Enracinement (Die Verwurzelung), Teil II · 1949", "Original question inspired by Simone Weil · L’Enracinement (The Need for Roots), Part II · 1949",
            "Simone Weil beschreibt Verwurzelung als ein menschliches Bedürfnis. Sie denkt dabei an die aktive Teilhabe an Gemeinschaften, die eine Vergangenheit bewahren und eine Zukunft gestalten.",
            "Simone Weil describes rootedness as a human need. She connects it to active participation in communities that preserve a past and imagine a future.",
            "https://fr.wikisource.org/wiki/L%E2%80%99Enracinement/Texte_entier"
        ),
        classic(
            "Was würdest du anders tun, wenn du weniger Angst vor dem Urteil anderer hättest?", "What would you do differently if you were less afraid of other people's judgment?", "Che cosa faresti diversamente se avessi meno paura del giudizio degli altri?", "¿Qué harías de otra manera si tuvieras menos miedo al juicio de los demás?", "Que ferais-tu autrement si tu avais moins peur du jugement des autres ?", "Wat zou je anders doen als je minder bang was voor het oordeel van anderen?", "Co robiłbyś inaczej, gdybyś mniej obawiał się oceny innych?", "O que farias de forma diferente se tivesses menos medo do julgamento dos outros?", "Co bys dělal jinak, kdybys měl menší strach z úsudku ostatních?",
            "Eigene Frage nach Rabindranath Tagore · Naivedya/Prarthona (Opfergabe) · 1901", "Original question inspired by Rabindranath Tagore · Naivedya/Prarthona (Offering) · 1901",
            "Tagore entwirft das Bild eines Landes, in dem der Geist frei von Angst und Wissen frei zugänglich ist. Die Frage überträgt diesen gesellschaftlichen Wunsch auf das eigene Leben.",
            "Tagore imagines a country where the mind is free from fear and knowledge is accessible to all. The question brings this social vision into personal life.",
            "https://www.gutenberg.org/cache/epub/7164/pg7164-images.html"
        ),
        classic(
            "Wann fühlst du dich eher zu Hause: wenn du an einem Ort bleibst oder wenn du unterwegs bist?", "When do you feel more at home: staying in one place or being on the move?", "Quando ti senti più a casa: quando resti in un posto o quando sei in viaggio?", "¿Cuándo te sientes más en casa: cuando permaneces en un lugar o cuando estás de viaje?", "Quand te sens-tu le plus chez toi : en restant à un endroit ou en étant en voyage ?", "Wanneer voel je je meer thuis: als je op één plek blijft of als je onderweg bent?", "Kiedy bardziej czujesz się jak w domu: gdy zostajesz w jednym miejscu czy gdy jesteś w drodze?", "Quando te sentes mais em casa: quando ficas num lugar ou quando estás em viagem?", "Kdy se cítíš víc doma: když zůstáváš na jednom místě, nebo když jsi na cestách?",
            "Eigene Frage nach Matsuo Bashō · Oku no Hosomichi, Anfang · veröffentlicht 1702", "Original question inspired by Matsuo Bashō · The Narrow Road to the Deep North, opening · published 1702",
            "Bashō beginnt seinen Reisebericht mit Gedanken über die vergehende Zeit und Menschen, die das Reisen zu ihrem Zuhause machen. Das Werk geht auf eine Reise aus dem Jahr 1689 zurück und erschien nach seinem Tod.",
            "Bashō opens his travel account with thoughts about passing time and people who make their home on the road. It draws on a journey made in 1689 and was published after his death.",
            "https://www.aozora.gr.jp/cards/002240/files/61619_78128.html"
        ),
        classic(
            "Worauf würdest du lange warten, auch wenn du nicht sicher sein kannst, dass es eintrifft?", "What would you wait a long time for, even if you couldn't be sure it would happen?", "Che cosa aspetteresti a lungo, anche senza poter essere sicuro che accada?", "¿Qué esperarías durante mucho tiempo aunque no pudieras estar seguro de que llegara?", "Qu'attendrais-tu longtemps, même sans pouvoir être sûr que cela arrive ?", "Waar zou je lang op wachten, ook als je niet zeker weet of het gebeurt?", "Na co czekałbyś długo, nawet nie mając pewności, że to nastąpi?", "O que estarias disposto a esperar durante muito tempo, mesmo sem teres a certeza de que aconteceria?", "Na co bys čekal dlouho, i když by sis nemohl být jistý, že se to splní?",
            "Eigene Frage nach Natsume Sōseki · Yume Jūya (Zehn Nächte voller Träume), erste Nacht · 1908", "Original question inspired by Natsume Sōseki · Yume Jūya (Ten Nights of Dreams), First Night · 1908",
            "In einem Traum bittet eine sterbende Frau den Erzähler, hundert Jahre an ihrem Grab auf sie zu warten. Er wartet und beginnt zu zweifeln, bis aus der Erde eine Lilie wächst.",
            "In a dream, a dying woman asks the narrator to wait a hundred years beside her grave. He waits and begins to doubt, until a lily grows from the earth.",
            "https://www.aozora.gr.jp/cards/000148/files/799_14972.html"
        ),
        classic(
            "Woran erkennst du, dass du gerade nicht träumst?", "How can you tell that you aren't dreaming right now?", "Come fai a capire che in questo momento non stai sognando?", "¿Cómo sabes que no estás soñando ahora mismo?", "Comment sais-tu que tu n'es pas en train de rêver en ce moment ?", "Waaraan merk je dat je op dit moment niet droomt?", "Po czym poznajesz, że teraz nie śnisz?", "Como percebes que não estás a sonhar neste momento?", "Podle čeho poznáš, že právě teď nesníš?",
            "Eigene Frage nach Zhuangzi · Zhuangzi, Kapitel 2: Die Gleichheit der Dinge · altes China", "Original question inspired by Zhuangzi · Zhuangzi, Chapter 2: The Equality of Things · ancient China",
            "Zhuang Zhou träumt, er sei ein Schmetterling. Nach dem Aufwachen fragt er sich, ob er ein Mensch war, der von einem Schmetterling träumte, oder ein Schmetterling ist, der von einem Menschen träumt.",
            "Zhuang Zhou dreams that he is a butterfly. After waking, he wonders whether he was a man dreaming of a butterfly or is a butterfly dreaming of being a man.",
            "https://zh.wikisource.org/wiki/%E8%8E%8A%E5%AD%90/%E9%BD%8A%E7%89%A9%E8%AB%96"
        ),
        classic(
            "Welche Möglichkeiten verdankst du einer Bildung, die früher nicht jedem offenstand?", "What opportunities do you owe to an education that was not always available to everyone?", "Quali opportunità devi a un'istruzione che un tempo non era accessibile a tutti?", "¿Qué oportunidades debes a una educación que antes no estaba al alcance de todo el mundo?", "Quelles possibilités dois-tu à une éducation qui n'était pas autrefois accessible à tous ?", "Welke mogelijkheden heb je te danken aan onderwijs dat vroeger niet voor iedereen toegankelijk was?", "Jakie możliwości zawdzięczasz edukacji, która dawniej nie była dostępna dla wszystkich?", "Que oportunidades deves a uma educação que antes não estava ao alcance de todos?", "Za jaké možnosti vděčíš vzdělání, které dříve nebylo dostupné všem?",
            "Eigene Frage nach Mary Wollstonecraft · A Vindication of the Rights of Woman (Verteidigung der Rechte der Frau), Kapitel 2 · 1792", "Original question inspired by Mary Wollstonecraft · A Vindication of the Rights of Woman, Chapter 2 · 1792",
            "Wollstonecraft kritisiert, dass Frauen durch Erziehung und gesellschaftliche Erwartungen an der Entfaltung ihrer Fähigkeiten gehindert werden. Sie setzt sich dafür ein, Frauen als vernunftfähige Menschen ernst zu nehmen und ihnen Bildung zu ermöglichen.",
            "Wollstonecraft criticizes the education and social expectations that prevent women from developing their abilities. She argues that women should be recognized as rational beings and given access to education.",
            "https://www.gutenberg.org/cache/epub/3420/pg3420.html"
        ),
        classic(
            "Was muss eine Geschichte haben, damit du dich in ihr verlieren kannst?", "What does a story need for you to lose yourself in it?", "Che cosa deve avere una storia perché tu possa perderti in essa?", "¿Qué necesita una historia para que puedas perderte en ella?", "Que doit avoir une histoire pour que tu puisses t'y perdre ?", "Wat moet een verhaal hebben zodat je je erin kunt verliezen?", "Co musi mieć historia, żebyś mógł się w niej zatracić?", "O que precisa uma história de ter para te perderes nela?", "Co musí mít příběh, aby ses v něm dokázal ztratit?",
            "Eigene Frage nach Lewis Carroll · Alice’s Adventures in Wonderland (Alice im Wunderland), Kapitel 1 · 1865", "Original question inspired by Lewis Carroll · Alice’s Adventures in Wonderland, Chapter 1 · 1865",
            "Alice langweilt sich neben ihrer Schwester und wundert sich, welchen Nutzen ein Buch ohne Bilder oder Gespräche hat. Die Frage greift Alices Erwartungen an Bücher auf und öffnet sie für Geschichten allgemein.",
            "Alice is bored beside her sister and wonders what use a book is without pictures or conversations. The question takes her expectations of books as a starting point for thinking about stories more broadly.",
            "https://www.gutenberg.org/files/11/11-h/11-h.htm"
        ),
        classic(
            "Was bedeutet Freiheit für dich, wenn andere Menschen sie nicht im gleichen Maß erleben?", "What does freedom mean to you when other people do not experience it equally?", "Che cosa significa per te la libertà quando altre persone non la vivono nella stessa misura?", "¿Qué significa para ti la libertad cuando otras personas no la disfrutan en la misma medida?", "Que signifie la liberté pour toi quand d'autres personnes ne la vivent pas dans la même mesure ?", "Wat betekent vrijheid voor jou als andere mensen die niet in dezelfde mate ervaren?", "Co znaczy dla ciebie wolność, gdy inni ludzie nie doświadczają jej w takim samym stopniu?", "O que significa a liberdade para ti quando outras pessoas não a vivem na mesma medida?", "Co pro tebe znamená svoboda, když ji jiní lidé nezažívají ve stejné míře?",
            "Eigene Frage nach Frederick Douglass · What to the Slave Is the Fourth of July? · Rede 1852", "Original question inspired by Frederick Douglass · What to the Slave Is the Fourth of July? · speech 1852",
            "In seiner Rede in Rochester stellte der Abolitionist Douglass die Feier der amerikanischen Unabhängigkeit der fortbestehenden Versklavung schwarzer Menschen gegenüber. Er machte den Widerspruch zwischen dem Versprechen der Freiheit und der damaligen Wirklichkeit deutlich.",
            "In his Rochester speech, Douglass contrasted celebrations of American independence with the continued enslavement of Black people. He exposed the contradiction between the promise of freedom and the reality of his time.",
            "https://www.nps.gov/subjects/undergroundrailroad/community-reading-frederick-douglass-s-what-to-the-slave-is-the-fourth-of-july.htm"
        ),
        classic(
            "Können wir uns wirklich in jeden Menschen oder gar Lebewesen hineinversetzen?", "Can we really put ourselves in the place of every person or even every living being?", "Possiamo davvero metterci nei panni di ogni persona o addirittura di ogni essere vivente?", "¿Podemos ponernos realmente en el lugar de cualquier persona o incluso de cualquier ser vivo?", "Pouvons-nous vraiment nous mettre à la place de chaque personne ou même de chaque être vivant ?", "Kunnen we ons echt in ieder mens of zelfs ieder levend wezen verplaatsen?", "Czy naprawdę potrafimy postawić się w sytuacji każdego człowieka, a nawet każdej żywej istoty?", "Conseguimos realmente colocar-nos no lugar de todas as pessoas ou mesmo de todos os seres vivos?", "Dokážeme se opravdu vcítit do každého člověka nebo dokonce každé živé bytosti?",
            "Eigene Frage nach Thomas Nagel · What Is It Like to Be a Bat? (Wie ist es, eine Fledermaus zu sein?) · 1974", "Original question inspired by Thomas Nagel · What Is It Like to Be a Bat? · 1974",
            "Nagel fragt, wie weit wir das subjektive Erleben eines anderen Lebewesens verstehen können. Als Beispiel dient ihm eine Fledermaus, die ihre Umwelt unter anderem durch Echoortung wahrnimmt.",
            "Nagel asks how far we can understand another creature's subjective experience. His example is a bat, which perceives its surroundings in part through echolocation.",
            "https://plato.stanford.edu/entries/consciousness/"
        ),
        classic(
            "Was in deinem Leben tust du bewusst und was eher aus Gewohnheit?", "What in your life do you do deliberately, and what more out of habit?", "Che cosa fai nella tua vita consapevolmente e che cosa invece più per abitudine?", "¿Qué haces en tu vida de manera consciente y qué haces más bien por costumbre?", "Que fais-tu dans ta vie consciemment et que fais-tu plutôt par habitude ?", "Wat doe je in je leven bewust en wat meer uit gewoonte?", "Co w swoim życiu robisz świadomie, a co raczej z przyzwyczajenia?", "O que fazes na tua vida de forma consciente e o que fazes mais por hábito?", "Co ve svém životě děláš vědomě a co spíš ze zvyku?",
            "Eigene Frage nach Henry David Thoreau · Walden (Walden oder Leben in den Wäldern), Where I Lived, and What I Lived For  · 1854", "Original question inspired by Henry David Thoreau · Walden, Where I Lived, and What I Lived For · 1854",
            "Thoreau beschreibt, warum er für eine Zeit an den Walden Pond zog: Er wollte bewusst leben und sich mit dem Wesentlichen auseinandersetzen. Dabei fragt er auch danach, wie Menschen ihre Zeit verbringen.",
            "Thoreau explains why he went to live for a time by Walden Pond: he wanted to live deliberately and confront the essentials of life. He also reflects on how people spend their time.",
            "https://www.gutenberg.org/files/205/205-h/205-h.htm"
        ),
        classic(
            "Wovon willst du wirklich mehr, wenn du alle Ratschläge und Erwartungen ausblendest?", "What do you actually want more of when you tune out every piece of advice and expectation?", "Di che cosa vuoi davvero di più, se metti da parte tutti i consigli e le aspettative?", "¿De qué quieres realmente más si dejas a un lado todos los consejos y expectativas?", "De quoi veux-tu vraiment davantage si tu mets de côté tous les conseils et toutes les attentes ?", "Waarvan wil je echt meer als je alle adviezen en verwachtingen buiten beschouwing laat?", "Czego naprawdę chcesz więcej, gdy odsuniesz na bok wszystkie rady i oczekiwania?", "De que queres realmente mais quando deixas de lado todos os conselhos e expectativas?", "Čeho opravdu chceš víc, když odhlédneš od všech rad a očekávání?",
            "Eigene Frage nach Nikolai Tschernyschewski · Was tun? · 1863", "Original question inspired by Nikolai Chernyshevsky · What Is to Be Done? · 1863",
            "Im Roman kämpft Vera Pawlowna um ein selbstbestimmtes Leben. Sie möchte unabhängig sein, auch wenn sie noch nicht auf jede Frage nach ihren Wünschen eine Antwort hat.",
            "In the novel, Vera Pavlovna strives for an independent life. She wants to make her own choices, even though she does not yet know the answer to every question about what she wants.",
            "https://standardebooks.org/ebooks/nikolay-chernyshevsky/what-is-to-be-done/nathan-haskell-dole_simon-s-skidelsky/text/single-page"
        ),
        classic(
            "Was brauchst du, damit du deinen eigenen Gedanken und Ideen Raum geben kannst?", "What do you need to give your own thoughts and ideas room to grow?", "Di che cosa hai bisogno per dare spazio ai tuoi pensieri e alle tue idee?", "¿Qué necesitas para dar espacio a tus propios pensamientos e ideas?", "De quoi as-tu besoin pour donner de la place à tes propres pensées et idées ?", "Wat heb je nodig om ruimte te geven aan je eigen gedachten en ideeën?", "Czego potrzebujesz, aby dać przestrzeń własnym myślom i pomysłom?", "De que precisas para dar espaço aos teus próprios pensamentos e ideias?", "Co potřebuješ, abys mohl dát prostor vlastním myšlenkám a nápadům?",
            "Eigene Frage nach Virginia Woolf · A Room of One’s Own (Ein Zimmer für sich allein), Kapitel 4 und 6 · 1929", "Original question inspired by Virginia Woolf · A Room of One’s Own, Chapters 4 and 6 · 1929",
            "Woolf untersucht, welche materiellen und gesellschaftlichen Voraussetzungen Frauen zum Schreiben benötigen. Das eigene Zimmer steht in ihrem Essay nicht bloß für Ruhe, sondern auch für finanzielle Unabhängigkeit und die Möglichkeit, selbstbestimmt zu arbeiten.",
            "Woolf examines the material and social conditions women need in order to write. In her essay, a room of one's own represents not just quiet, but also financial independence and the freedom to work on one's own terms.",
            "https://anthology.lib.virginia.edu/work/Woolf/woolf-room-of-ones-own"
        ),
        classic(
            "Ab wann ist man Rebell und ist Widerstand dafür zwingend notwendig?", "When do you become a rebel, and is resistance strictly necessary for it?", "Quando si diventa ribelli e per esserlo è indispensabile opporre resistenza?", "¿A partir de cuándo se es rebelde y es imprescindible la resistencia para serlo?", "À partir de quand est-on rebelle et la résistance est-elle indispensable pour l'être ?", "Vanaf wanneer ben je een rebel en is verzet daarvoor noodzakelijk?", "Od kiedy można nazwać kogoś buntownikiem i czy opór jest do tego konieczny?", "A partir de quando é alguém rebelde e é a resistência indispensável para o ser?", "Od kdy je člověk rebel a je k tomu odpor nezbytný?",
            "Eigene Frage nach Albert Camus · L’Homme révolté (Der Mensch in der Revolte), Teil I · 1951", "Original question inspired by Albert Camus · L’Homme révolté (The Rebel), Part I · 1951",
            "Camus beginnt seine Untersuchung der Revolte mit einem Menschen, der Nein sagt und damit eine Grenze setzt. Zugleich fragt der Essay nach den Folgen und Gefahren der Revolte, auch wenn sie in Gewalt umschlägt.",
            "Camus begins his inquiry into rebellion with a person who says no and sets a limit. The essay also explores rebellion's consequences and dangers, including its potential to turn violent.",
            "https://aphelis.net/revolt-kropotkin-camus-bataille-arendt-zizek/"
        ),
        classic(
            "Welches Versprechen an andere hältst du fast immer und welches fällt dir schwer?", "Which promise to others do you almost always keep, and which one is difficult for you to keep?", "Quale promessa fatta agli altri mantieni quasi sempre e quale fai fatica a mantenere?", "¿Qué promesa a los demás cumples casi siempre y cuál te cuesta mantener?", "Quelle promesse faite aux autres tiens-tu presque toujours et laquelle as-tu du mal à tenir ?", "Welke belofte aan anderen kom je bijna altijd na en welke vind je moeilijk?", "Jakiej obietnicy danej innym dotrzymujesz niemal zawsze, a jakiej trudno ci dotrzymać?", "Que promessa feita aos outros cumpres quase sempre e qual te custa cumprir?", "Který slib druhým téměř vždy dodržíš a který je pro tebe těžký?",
            "Eigene Frage nach Konfuzius · Gespräche, Buch 15, Abschnitt 24 · antikes China", "Original question inspired by Confucius · Analects, Book 15, Section 24 · ancient China",
            "Ein Schüler fragt nach einem Wort als Leitfaden für ein ganzes Leben, und Konfuzius nennt die Rücksichtnahme (shù): anderen nichts zuzumuten, was man selbst nicht erfahren möchte. Die Frage überträgt diesen Gedanken auf Verbindlichkeit im Alltag, also darauf, welche Zusagen man gegenüber anderen trägt und wo man sich selbst überfordert.",
            "A pupil asks for one word to guide a whole life, and Confucius names consideration (shù): not imposing on others what one does not want for oneself. The question applies this idea to everyday commitments, asking which promises we uphold and where we take on too much.",
            "https://ctext.org/text.pl?if=en&node=1504&show=parallel"
        ),
        classic(
            "Welche Entscheidung aus deiner Vergangenheit ergibt erst heute einen Sinn und welche musst du blind nach vorn treffen?", "Which past choice only makes sense today, and which one do you have to make blindly going forward?", "Quale decisione del tuo passato acquista un senso solo oggi e quale devi prendere andando avanti alla cieca?", "¿Qué decisión de tu pasado solo cobra sentido hoy y qué decisión tienes que tomar a ciegas de cara al futuro?", "Quelle décision de ton passé ne prend son sens qu'aujourd'hui, et quelle décision dois-tu prendre à l'aveugle pour avancer ?", "Welke beslissing uit je verleden krijgt pas vandaag betekenis en welke moet je zonder zekerheid over de toekomst nemen?", "Która decyzja z twojej przeszłości nabiera sensu dopiero dziś, a jaką musisz podjąć w ciemno, idąc naprzód?", "Que decisão do teu passado só hoje faz sentido e que decisão tens de tomar às cegas para seguir em frente?", "Které rozhodnutí z tvé minulosti dává smysl až dnes a které musíš do budoucna učinit naslepo?",
            "Eigene Frage nach Søren Kierkegaard · Journal JJ:167 · 1843", "Original question inspired by Søren Kierkegaard · Journal JJ:167 · 1843",
            "Kierkegaard notiert, dass sich das Leben rückwärts verstehen lässt, aber vorwärts gelebt werden muss. Er denkt auch darüber nach, dass man nie vollständig aus dem laufenden Leben heraustreten kann, um es rückblickend zu betrachten.",
            "Kierkegaard notes that life is understood backward but must be lived forward. He also reflects on how one can never completely step outside ongoing life to look back on it.",
            "https://tekster.kb.dk/text/sks-jj-txt-root#n167"
        ),
        classic(
            "Auf welchen Moment wartest du gerade, um endlich so zu leben, wie du es eigentlich willst?", "What moment are you waiting for right now to finally live the way you want?", "Quale momento stai aspettando per cominciare finalmente a vivere come vuoi davvero?", "¿Qué momento estás esperando ahora para empezar por fin a vivir como realmente quieres?", "Quel moment attends-tu en ce moment pour enfin vivre comme tu le souhaites vraiment ?", "Op welk moment wacht je nu om eindelijk te leven zoals je eigenlijk wilt?", "Na jaki moment teraz czekasz, żeby wreszcie żyć tak, jak naprawdę chcesz?", "Por que momento estás agora à espera para finalmente viveres como realmente queres?", "Na který okamžik teď čekáš, abys konečně žil tak, jak opravdu chceš?",
            "Eigene Frage nach Seneca · Über die Kürze des Lebens, Kapitel 9 · um 49–55 n. Chr.", "Original question inspired by Seneca · On the Shortness of Life, Chapter 9 · around AD 49–55",
            "Seneca kritisiert Menschen, die ihr Leben ständig für eine spätere Zeit vorbereiten. Er warnt, dass das Warten auf eine ungewisse Zukunft die Gegenwart verdrängen kann.",
            "Seneca criticizes people who spend their lives preparing to live later. He warns that waiting for an uncertain future can cause the present to slip away.",
            "https://www.thelatinlibrary.com/sen/sen.brevita.shtml"
        ),
        classic(
            "Wie viel Ruhe hättest du diese Woche gewonnen, wenn du nicht nach dem Leben der anderen geschielt hättest?", "How much calm would you have gained this week if you had not kept an eye on other people's lives?", "Quanta tranquillità avresti guadagnato questa settimana se non avessi guardato continuamente alla vita degli altri?", "¿Cuánta tranquilidad habrías ganado esta semana si no hubieras estado pendiente de la vida de los demás?", "Combien de tranquillité aurais-tu gagnée cette semaine si tu n'avais pas tant regardé la vie des autres ?", "Hoeveel rust had je deze week gewonnen als je niet steeds naar het leven van anderen had gekeken?", "Ile spokoju zyskałbyś w tym tygodniu, gdybyś nie zerkał na życie innych?", "Quanta tranquilidade terias ganho esta semana se não estivesses sempre a olhar para a vida dos outros?", "Kolik klidu bys tento týden získal, kdybys nepokukoval po životě ostatních?",
            "Eigene Frage nach Mark Aurel · Selbstbetrachtungen, Buch 4, Abschnitt 18 · 2. Jahrhundert", "Original question inspired by Marcus Aurelius · Meditations, Book 4, Section 18 · 2nd century",
            "Mark Aurel hält in seinen Selbstbetrachtungen fest, dass man Ruhe gewinnen kann, wenn man weniger auf die Worte und Handlungen anderer schaut und sich auf das eigene Handeln konzentriert. Unsere Frage überträgt diesen Gedanken auf Vergleiche im Alltag.",
            "In his Meditations, Marcus Aurelius reflects on the peace gained by attending less to others' words and actions and focusing on one's own conduct. This question applies the idea to everyday comparisons.",
            "https://wist.info/marcus-aureleus/32162/"
        ),
        classic(
            "Was frisst gerade deine Tage auf, ohne dass es am Ende wirklich zu dir gehört?", "What is eating up your days right now without truly belonging to you?", "Che cosa sta divorando le tue giornate senza far parte davvero di te?", "¿Qué está consumiendo tus días ahora mismo sin que realmente forme parte de ti?", "Qu'est-ce qui dévore tes journées en ce moment sans vraiment faire partie de toi ?", "Wat slokt je dagen momenteel op zonder dat het uiteindelijk echt bij je hoort?", "Co obecnie pochłania twoje dni, choć ostatecznie tak naprawdę do ciebie nie należy?", "O que está a consumir os teus dias neste momento sem que, no fim, faça realmente parte de ti?", "Co teď pohlcuje tvé dny, aniž by to k tobě nakonec skutečně patřilo?",
            "Eigene Frage nach Jorge Luis Borges · Nueva refutación del tiempo, in Otras inquisiciones · 1952", "Original question inspired by Jorge Luis Borges · A New Refutation of Time, in Other Inquisitions · 1952",
            "Borges untersucht in seinem Essay Zeit und persönliches Erleben. Am Ende verbindet er Zeit und das eigene Ich in mehreren Bildern; die Frage macht daraus einen eigenständigen Gedanken über den Umgang mit den eigenen Tagen.",
            "In his essay, Borges examines time and personal experience. Near the end he connects time and the self through several images; the question develops this into an independent reflection on how we spend our days.",
            "https://www.cervantesvirtual.com/obra-visor/cervantes-y-borges-0/html/01555f84-82b2-11df-acc7-002185ce6064_1.html"
        ),
        classic(
            "Woran merkst du heute, dass dich etwas wirklich anzieht jenseits von dem, was alle anderen bewundern?", "How can you tell today that something truly draws you in beyond what everyone else admires?", "Come capisci oggi che qualcosa ti attrae davvero, al di là di ciò che tutti gli altri ammirano?", "¿Cómo notas hoy que algo te atrae de verdad, más allá de lo que todos los demás admiran?", "Comment remarques-tu aujourd'hui que quelque chose t'attire vraiment, au-delà de ce que tout le monde admire ?", "Waaraan merk je vandaag dat iets je echt aantrekt, los van wat iedereen bewondert?", "Po czym poznajesz dziś, że coś naprawdę cię pociąga, niezależnie od tego, co podziwiają wszyscy inni?", "Como percebes hoje que algo te atrai verdadeiramente, para além do que todos os outros admiram?", "Podle čeho dnes poznáš, že tě něco opravdu přitahuje, nezávisle na tom, co obdivují všichni ostatní?",
            "Eigene Frage nach Sappho · Fragment 16 · um 600 v. Chr.", "Original question inspired by Sappho · Fragment 16 · around 600 BC",
            "Sappho stellt verbreiteten Vorstellungen von Schönheit das gegenüber, was ein Mensch liebt. Sie erinnert sich an die abwesende Anaktoria, deren Gang und Gesicht ihr mehr bedeuten als militärischer Prunk.",
            "Sappho contrasts popular ideas of beauty with what a person loves. She remembers the absent Anactoria, whose walk and face mean more to her than military splendor.",
            "https://www.uh.edu/~cldue/texts/sappho.html"
        )
    ),
    profile = DeckProfile(thinking = 3, lightness = 1, depth = 3)
)
