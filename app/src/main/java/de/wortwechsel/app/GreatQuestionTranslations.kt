package de.wortwechsel.app

// The English original is the lookup key so untranslated cards keep their existing fallback.
internal fun greatQuestionSource(de: String, en: String): Text = when (en) {
    "Leo Tolstoy · Three Questions · 1885 · paraphrased, the king's questions" -> Text(
        de, en,
        "Lev Tolstoj · Le tre domande · 1885 · adattamento delle domande del re",
        "Léon Tolstoï · Les Trois Questions · 1885 · questions du roi reformulées",
        "León Tolstói · Las tres preguntas · 1885 · adaptación de las preguntas del rey",
        "Leo Tolstoj · De drie vragen · 1885 · vragen van de koning, vrij weergegeven",
        "Lew Tołstoj · Trzy pytania · 1885 · pytania króla oddane własnymi słowami",
        "Lev Tolstói · As três perguntas · 1885 · adaptação das perguntas do rei",
        "Lev Tolstoj · Tři otázky · 1885 · volně převyprávěné otázky krále"
    )
    "Immanuel Kant · Logik (Logic), Introduction · 1800 · original question, translated" -> Text(
        de, en,
        "Immanuel Kant · Logik (Logica), introduzione · 1800 · domanda originale tradotta",
        "Immanuel Kant · Logik (Logique), introduction · 1800 · question originale traduite",
        "Immanuel Kant · Logik (Lógica), introducción · 1800 · pregunta original traducida",
        "Immanuel Kant · Logik (Logica), inleiding · 1800 · oorspronkelijke vraag, vertaald",
        "Immanuel Kant · Logik (Logika), wstęp · 1800 · tłumaczenie oryginalnego pytania",
        "Immanuel Kant · Logik (Lógica), introdução · 1800 · pergunta original traduzida",
        "Immanuel Kant · Logik (Logika), úvod · 1800 · překlad původní otázky"
    )
    "Original question inspired by Friedrich Nietzsche · Die fröhliche Wissenschaft (The Gay Science), § 341 · 1882" -> Text(
        de, en,
        "Domanda originale ispirata a Friedrich Nietzsche · Die fröhliche Wissenschaft (La gaia scienza), § 341 · 1882",
        "Question originale inspirée de Friedrich Nietzsche · Die fröhliche Wissenschaft (Le Gai Savoir), § 341 · 1882",
        "Pregunta propia inspirada en Friedrich Nietzsche · Die fröhliche Wissenschaft (La gaya ciencia), § 341 · 1882",
        "Eigen vraag geïnspireerd door Friedrich Nietzsche · Die fröhliche Wissenschaft (De vrolijke wetenschap), § 341 · 1882",
        "Pytanie własne inspirowane Friedrichem Nietzschem · Die fröhliche Wissenschaft (Wiedza radosna), § 341 · 1882",
        "Pergunta original inspirada em Friedrich Nietzsche · Die fröhliche Wissenschaft (A gaia ciência), § 341 · 1882",
        "Vlastní otázka inspirovaná Friedrichem Nietzschem · Die fröhliche Wissenschaft (Radostná věda), § 341 · 1882"
    )
    "Original question inspired by Rainer Maria Rilke · Briefe an einen jungen Dichter (Letters to a Young Poet), first letter · 1903" -> Text(
        de, en,
        "Domanda originale ispirata a Rainer Maria Rilke · Briefe an einen jungen Dichter (Lettere a un giovane poeta), prima lettera · 1903",
        "Question originale inspirée de Rainer Maria Rilke · Briefe an einen jungen Dichter (Lettres à un jeune poète), première lettre · 1903",
        "Pregunta propia inspirada en Rainer Maria Rilke · Briefe an einen jungen Dichter (Cartas a un joven poeta), primera carta · 1903",
        "Eigen vraag geïnspireerd door Rainer Maria Rilke · Briefe an einen jungen Dichter (Brieven aan een jonge dichter), eerste brief · 1903",
        "Pytanie własne inspirowane Rainerem Marią Rilkem · Briefe an einen jungen Dichter (Listy do młodego poety), pierwszy list · 1903",
        "Pergunta original inspirada em Rainer Maria Rilke · Briefe an einen jungen Dichter (Cartas a um jovem poeta), primeira carta · 1903",
        "Vlastní otázka inspirovaná Rainerem Marií Rilkem · Briefe an einen jungen Dichter (Dopisy mladému básníkovi), první dopis · 1903"
    )
    "Original question inspired by Max Weber · Wissenschaft als Beruf (Science as a Vocation) · lecture 1917, published 1919" -> Text(
        de, en,
        "Domanda originale ispirata a Max Weber · Wissenschaft als Beruf (La scienza come professione) · conferenza del 1917, pubblicata nel 1919",
        "Question originale inspirée de Max Weber · Wissenschaft als Beruf (La Science comme vocation) · conférence de 1917, publiée en 1919",
        "Pregunta propia inspirada en Max Weber · Wissenschaft als Beruf (La ciencia como vocación) · conferencia de 1917, publicada en 1919",
        "Eigen vraag geïnspireerd door Max Weber · Wissenschaft als Beruf (Wetenschap als roeping) · lezing uit 1917, gepubliceerd in 1919",
        "Pytanie własne inspirowane Maksem Weberem · Wissenschaft als Beruf (Nauka jako zawód i powołanie) · wykład z 1917, publikacja w 1919",
        "Pergunta original inspirada em Max Weber · Wissenschaft als Beruf (A ciência como vocação) · conferência de 1917, publicada em 1919",
        "Vlastní otázka inspirovaná Maxem Weberem · Wissenschaft als Beruf (Věda jako povolání) · přednáška z roku 1917, vydána roku 1919"
    )
    "Original question inspired by Plato · Republic, Book II: Ring of Gyges · around the 4th century BC" -> Text(
        de, en,
        "Domanda originale ispirata a Platone · Repubblica, libro II: l'anello di Gige · circa IV secolo a.C.",
        "Question originale inspirée de Platon · La République, livre II : l'anneau de Gygès · vers le IVe siècle av. J.-C.",
        "Pregunta propia inspirada en Platón · La República, libro II: el anillo de Giges · hacia el siglo IV a. C.",
        "Eigen vraag geïnspireerd door Plato · De staat, boek II: de ring van Gyges · circa 4e eeuw v.Chr.",
        "Pytanie własne inspirowane Platonem · Państwo, księga II: pierścień Gygesa · około IV w. p.n.e.",
        "Pergunta original inspirada em Platão · A República, livro II: o anel de Giges · cerca do século IV a.C.",
        "Vlastní otázka inspirovaná Platónem · Ústava, kniha II: Gýgův prsten · přibližně 4. století př. n. l."
    )
    "Original question inspired by Mary Shelley · Frankenstein, Volume II, Chapter 5 · 1818" -> Text(
        de, en,
        "Domanda originale ispirata a Mary Shelley · Frankenstein, volume II, capitolo 5 · 1818",
        "Question originale inspirée de Mary Shelley · Frankenstein, volume II, chapitre 5 · 1818",
        "Pregunta propia inspirada en Mary Shelley · Frankenstein, volumen II, capítulo 5 · 1818",
        "Eigen vraag geïnspireerd door Mary Shelley · Frankenstein, deel II, hoofdstuk 5 · 1818",
        "Pytanie własne inspirowane Mary Shelley · Frankenstein, tom II, rozdział 5 · 1818",
        "Pergunta original inspirada em Mary Shelley · Frankenstein, volume II, capítulo 5 · 1818",
        "Vlastní otázka inspirovaná Mary Shelleyovou · Frankenstein, svazek II, kapitola 5 · 1818"
    )
    "Original question inspired by Jane Austen · Pride and Prejudice, Chapter 27 · 1813" -> Text(
        de, en,
        "Domanda originale ispirata a Jane Austen · Pride and Prejudice (Orgoglio e pregiudizio), capitolo 27 · 1813",
        "Question originale inspirée de Jane Austen · Pride and Prejudice (Orgueil et Préjugés), chapitre 27 · 1813",
        "Pregunta propia inspirada en Jane Austen · Pride and Prejudice (Orgullo y prejuicio), capítulo 27 · 1813",
        "Eigen vraag geïnspireerd door Jane Austen · Pride and Prejudice (Trots en vooroordeel), hoofdstuk 27 · 1813",
        "Pytanie własne inspirowane Jane Austen · Pride and Prejudice (Duma i uprzedzenie), rozdział 27 · 1813",
        "Pergunta original inspirada em Jane Austen · Pride and Prejudice (Orgulho e Preconceito), capítulo 27 · 1813",
        "Vlastní otázka inspirovaná Jane Austenovou · Pride and Prejudice (Pýcha a předsudek), kapitola 27 · 1813"
    )
    "Shortened from Martin Luther King Jr. · Three Dimensions of a Complete Life, in Strength to Love · 1963" -> Text(
        de, en,
        "Versione abbreviata da Martin Luther King Jr. · Three Dimensions of a Complete Life, in Strength to Love · 1963",
        "Version abrégée d'après Martin Luther King Jr. · Three Dimensions of a Complete Life, dans Strength to Love · 1963",
        "Versión abreviada de Martin Luther King Jr. · Three Dimensions of a Complete Life, en Strength to Love · 1963",
        "Verkorte versie naar Martin Luther King Jr. · Three Dimensions of a Complete Life, in Strength to Love · 1963",
        "Wersja skrócona na podstawie Martina Luthera Kinga Jr. · Three Dimensions of a Complete Life, w: Strength to Love · 1963",
        "Versão abreviada de Martin Luther King Jr. · Three Dimensions of a Complete Life, em Strength to Love · 1963",
        "Zkráceno podle Martina Luthera Kinga Jr. · Three Dimensions of a Complete Life, v knize Strength to Love · 1963"
    )
    "Original question inspired by Malala Yousafzai · Nobel Lecture · December 10, 2014" -> Text(
        de, en,
        "Domanda originale ispirata a Malala Yousafzai · Discorso per il Nobel · 10 dicembre 2014",
        "Question originale inspirée de Malala Yousafzai · Discours du prix Nobel · 10 décembre 2014",
        "Pregunta propia inspirada en Malala Yousafzai · Discurso del Nobel · 10 de diciembre de 2014",
        "Eigen vraag geïnspireerd door Malala Yousafzai · Nobelrede · 10 december 2014",
        "Pytanie własne inspirowane Malalą Yousafzai · wykład noblowski · 10 grudnia 2014",
        "Pergunta original inspirada em Malala Yousafzai · Discurso do Prémio Nobel · 10 de dezembro de 2014",
        "Vlastní otázka inspirovaná Malalou Júsufzajovou · projev při předání Nobelovy ceny · 10. prosince 2014"
    )
    else -> additionalGreatQuestionSource(de, en) ?: Text(de, en)
}

internal fun greatQuestionContext(de: String, en: String): Text = when (en) {
    "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. With the first, he wants to know how to recognize the right time. The story puts this longing for certainty to the test." -> Text(
        de, en,
        "Un re cerca risposta a tre domande fondamentali, convinto che gli impediranno di fallire in futuro. Con la prima vuole sapere come riconoscere sempre il momento giusto. La storia mette alla prova questo desiderio di certezza.",
        "Un roi cherche des réponses à trois questions fondamentales, convaincu qu'elles lui éviteront tout échec à l'avenir. Avec la première, il veut savoir comment reconnaître le bon moment. Le récit met à l'épreuve ce désir de certitude.",
        "Un rey busca respuestas a tres preguntas fundamentales, convencido de que así evitará fracasar en el futuro. Con la primera quiere saber cómo reconocer siempre el momento adecuado. El relato pone a prueba ese anhelo de certeza.",
        "Een koning zoekt antwoorden op drie fundamentele vragen, omdat hij denkt daarmee nooit meer te zullen falen. Met de eerste wil hij weten hoe hij steeds het juiste moment kan herkennen. Het verhaal stelt dat verlangen naar zekerheid op de proef.",
        "Król szuka odpowiedzi na trzy podstawowe pytania, wierząc, że dzięki nim nigdy więcej nie poniesie porażki. Pierwsze dotyczy tego, jak zawsze rozpoznać właściwy moment. Opowieść wystawia to pragnienie pewności na próbę.",
        "Um rei procura respostas para três perguntas fundamentais, convencido de que assim poderá evitar falhar no futuro. Com a primeira, quer saber como reconhecer sempre o momento certo. A história põe à prova este desejo de certeza.",
        "Král hledá odpovědi na tři základní otázky, protože věří, že díky nim už v budoucnu nikdy neselže. První otázkou chce zjistit, jak vždy poznat správný okamžik. Příběh tuto touhu po jistotě vystavuje zkoušce."
    )
    "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. With his second question, he wants to know which people matter most and whose company he should seek. Those he asks for advice give different answers." -> Text(
        de, en,
        "Un re cerca risposta a tre domande fondamentali, convinto che gli impediranno di fallire in futuro. Con la seconda vuole sapere quali persone siano importanti per lui e di chi debba circondarsi. Le persone a cui chiede consiglio gli danno risposte diverse.",
        "Un roi cherche des réponses à trois questions fondamentales, convaincu qu'elles lui éviteront tout échec à l'avenir. Avec la deuxième, il veut savoir quelles personnes comptent pour lui et de qui il devrait s'entourer. Les personnes qu'il consulte lui donnent des réponses différentes.",
        "Un rey busca respuestas a tres preguntas fundamentales, convencido de que así evitará fracasar en el futuro. Con la segunda quiere saber qué personas son importantes para él y de quiénes debería rodearse. Las personas a las que pide consejo le dan respuestas distintas.",
        "Een koning zoekt antwoorden op drie fundamentele vragen, omdat hij denkt daarmee nooit meer te zullen falen. Met de tweede wil hij weten welke mensen belangrijk voor hem zijn en met wie hij zich moet omringen. De mensen die hij om raad vraagt, geven verschillende antwoorden.",
        "Król szuka odpowiedzi na trzy podstawowe pytania, wierząc, że dzięki nim nigdy więcej nie poniesie porażki. Drugie dotyczy tego, którzy ludzie są dla niego ważni i kim powinien się otaczać. Osoby, które prosi o radę, udzielają mu różnych odpowiedzi.",
        "Um rei procura respostas para três perguntas fundamentais, convencido de que assim poderá evitar falhar no futuro. Com a segunda, quer saber que pessoas são importantes para ele e de quem se deve rodear. As pessoas a quem pede conselho dão-lhe respostas diferentes.",
        "Král hledá odpovědi na tři základní otázky, protože věří, že díky nim už v budoucnu nikdy neselže. Druhou otázkou chce zjistit, kteří lidé jsou pro něj důležití a kým by se měl obklopovat. Lidé, které žádá o radu, mu dávají různé odpovědi."
    )
    "A king seeks answers to three fundamental questions, believing they will keep him from ever failing. He wants to know the most important thing to do. Visiting a hermit, he discovers how an unexpected encounter can change what matters in the moment." -> Text(
        de, en,
        "Un re cerca risposta a tre domande fondamentali, convinto che gli impediranno di fallire in futuro. Vuole sapere quale sia l'azione più importante da compiere. Da un eremita scopre come un incontro inatteso possa cambiare ciò che conta in quel momento.",
        "Un roi cherche des réponses à trois questions fondamentales, convaincu qu'elles lui éviteront tout échec à l'avenir. Il veut savoir quelle est l'action la plus importante à accomplir. Chez un ermite, il découvre qu'une rencontre inattendue peut changer ce qui compte sur le moment.",
        "Un rey busca respuestas a tres preguntas fundamentales, convencido de que así evitará fracasar en el futuro. Quiere saber cuál es la acción más importante que debe realizar. Al visitar a un ermitaño descubre que un encuentro inesperado puede cambiar lo que importa en ese momento.",
        "Een koning zoekt antwoorden op drie fundamentele vragen, omdat hij denkt daarmee nooit meer te zullen falen. Hij wil weten wat de belangrijkste daad is. Bij een kluizenaar ontdekt hij hoe een onverwachte ontmoeting kan veranderen wat op dat moment telt.",
        "Król szuka odpowiedzi na trzy podstawowe pytania, wierząc, że dzięki nim nigdy więcej nie poniesie porażki. Chce wiedzieć, jakie działanie jest najważniejsze. Podczas wizyty u pustelnika przekonuje się, jak niespodziewane spotkanie może zmienić to, co w danej chwili ma znaczenie.",
        "Um rei procura respostas para três perguntas fundamentais, convencido de que assim poderá evitar falhar no futuro. Quer saber qual é a ação mais importante a realizar. Ao visitar um eremita, descobre como um encontro inesperado pode mudar aquilo que importa naquele momento.",
        "Král hledá odpovědi na tři základní otázky, protože věří, že díky nim už v budoucnu nikdy neselže. Chce vědět, jaký čin je nejdůležitější. U poustevníka pozná, jak může nečekané setkání změnit to, na čem právě záleží."
    )
    "Kant asks about the possibilities and limits of knowledge. You might begin by discussing a belief you feel fairly certain about." -> Text(
        de, en,
        "Kant indaga le possibilità e i limiti della conoscenza. Per iniziare la conversazione si può partire da una convinzione di cui si è abbastanza sicuri.",
        "Kant s'interroge sur les possibilités et les limites de notre connaissance. Pour lancer la discussion, on peut partir d'une conviction dont on est assez sûr.",
        "Kant pregunta por las posibilidades y los límites de nuestro conocimiento. Para empezar la conversación se puede partir de una convicción de la que se esté bastante seguro.",
        "Kant vraagt naar de mogelijkheden en grenzen van onze kennis. Een gesprek kan beginnen bij een overtuiging waarover je vrij zeker bent.",
        "Kant pyta o możliwości i granice naszej wiedzy. Rozmowę można zacząć od przekonania, którego jest się dość pewnym.",
        "Kant interroga-se sobre as possibilidades e os limites do nosso conhecimento. Para começar a conversa, pode partir-se de uma convicção de que se tenha bastante certeza.",
        "Kant se ptá na možnosti a hranice našeho poznání. Rozhovor můžete začít přesvědčením, kterým jste si poměrně jistí."
    )
    "Kant asks what is morally right to do. You might begin with a situation where doing the right thing and doing the easy thing pulled in different directions." -> Text(
        de, en,
        "Kant si chiede quale sia l'azione moralmente giusta. Per iniziare si può pensare a una situazione in cui fare la cosa giusta e fare quella più comoda erano in contrasto.",
        "Kant pose la question de l'action moralement juste. Pour commencer, on peut évoquer une situation où faire ce qui est juste et choisir la facilité allaient dans des directions opposées.",
        "Kant plantea la pregunta de qué es moralmente correcto hacer. Se puede empezar con una situación en la que hacer lo correcto y hacer lo cómodo fueran opciones distintas.",
        "Kant stelt de vraag wat moreel juist handelen is. Je kunt beginnen met een situatie waarin het juiste doen en de gemakkelijke weg kiezen niet samenvielen.",
        "Kant pyta o to, jakie postępowanie jest moralnie słuszne. Rozmowę można zacząć od sytuacji, w której to, co słuszne, różniło się od tego, co wygodne.",
        "Kant coloca a questão de como agir de forma moralmente correta. Pode começar-se por uma situação em que fazer o que estava certo e fazer o que era mais cómodo eram coisas diferentes.",
        "Kant se ptá, jaké jednání je morálně správné. Začít můžete situací, kdy správné a pohodlné řešení nebylo totéž."
    )
    "Kant relates this question to religion. It can also be understood personally: What do I hope for even though I cannot control the outcome?" -> Text(
        de, en,
        "Kant collega questa domanda alla religione. Nella conversazione può essere letta anche in modo personale: che cosa spero, pur non potendo controllare l'esito?",
        "Kant rattache cette question à la religion. On peut aussi l'aborder personnellement : qu'est-ce que j'espère même si je ne peux pas en maîtriser l'issue ?",
        "Kant relaciona esta pregunta con la religión. También se puede entender de manera personal: ¿qué espero aunque no pueda controlar el resultado?",
        "Kant verbindt deze vraag met religie. Je kunt haar ook persoonlijk opvatten: waarop hoop ik, ook al heb ik de uitkomst niet in de hand?",
        "Kant wiąże to pytanie z religią. Można je też odczytać osobiście: na co mam nadzieję, choć nie mogę kontrolować wyniku?",
        "Kant associa esta pergunta à religião. Na conversa, também pode ser entendida de forma pessoal: em que tenho esperança, mesmo sem poder controlar o resultado?",
        "Kant tuto otázku řadí k náboženství. V rozhovoru ji lze chápat i osobně: v co doufám, přestože nemohu ovlivnit výsledek?"
    )
    "A demon announces that everything will recur: joyful and painful moments, down to the smallest detail. The question is how one responds to this idea." -> Text(
        de, en,
        "Un demone annuncia che tutto tornerà: i momenti felici e quelli dolorosi, fin nei minimi dettagli. Ciò che conta è come si reagisce a questa idea.",
        "Un démon annonce que tout reviendra : les moments heureux comme les moments douloureux, jusque dans les moindres détails. L'essentiel est la manière dont on réagit à cette idée.",
        "Un demonio anuncia que todo volverá a suceder: los momentos felices y los dolorosos, hasta el más mínimo detalle. Lo decisivo es cómo se reacciona ante esa idea.",
        "Een demon kondigt aan dat alles terugkeert: de mooie en de pijnlijke momenten, tot in het kleinste detail. Waar het om gaat, is hoe je op die gedachte reageert.",
        "Demon oznajmia, że wszystko powróci: chwile piękne i bolesne, w najdrobniejszych szczegółach. Istotne jest to, jak człowiek reaguje na tę myśl.",
        "Um demónio anuncia que tudo voltará a acontecer: os momentos felizes e os dolorosos, até ao mais pequeno pormenor. O essencial é a forma como se reage a esta ideia.",
        "Démon oznamuje, že se všechno bude opakovat: krásné i bolestné okamžiky až do nejmenších podrobností. Rozhodující je, jak na tuto představu člověk zareaguje."
    )
    "A young poet asks Rilke to judge his verses. Rilke suggests asking himself instead whether he must write." -> Text(
        de, en,
        "Un giovane poeta chiede a Rilke un giudizio sui suoi versi. Rilke gli suggerisce invece di domandarsi se debba scrivere.",
        "Un jeune poète demande à Rilke de juger ses vers. Rilke lui propose plutôt de se demander s'il doit écrire.",
        "Un joven poeta pide a Rilke que juzgue sus versos. En cambio, Rilke le propone preguntarse si necesita escribir.",
        "Een jonge dichter vraagt Rilke om een oordeel over zijn verzen. Rilke stelt hem in plaats daarvan voor zichzelf af te vragen of hij moet schrijven.",
        "Młody poeta prosi Rilkego o ocenę swoich wierszy. Rilke proponuje mu zamiast tego, by zapytał samego siebie, czy musi pisać.",
        "Um jovem poeta pede a Rilke que avalie os seus versos. Em vez disso, Rilke sugere-lhe que pergunte a si próprio se tem de escrever.",
        "Mladý básník žádá Rilka o posouzení svých veršů. Rilke mu místo toho navrhuje, aby se sám sebe zeptal, zda musí psát."
    )
    "Weber returns to Tolstoy's questions about what to do and how to live. He distinguishes what science can clarify from the choice of which values to live by." -> Text(
        de, en,
        "Weber riprende le domande di Tolstoj su che cosa fare e come vivere. Distingue ciò che la scienza può chiarire dalla scelta dei valori secondo cui vivere.",
        "Weber reprend les questions de Tolstoï sur ce qu'il faut faire et sur la manière de vivre. Il distingue ce que la science peut éclairer du choix des valeurs selon lesquelles vivre.",
        "Weber retoma las preguntas de Tolstói sobre qué hacer y cómo vivir. Distingue lo que la ciencia puede aclarar de la elección de los valores por los que se quiere vivir.",
        "Weber neemt Tolstojs vragen op over wat we moeten doen en hoe we moeten leven. Hij maakt onderscheid tussen wat de wetenschap kan verhelderen en de keuze volgens welke waarden we willen leven.",
        "Weber podejmuje pytania Tołstoja o to, co robić i jak żyć. Odróżnia to, co nauka może wyjaśnić, od wyboru wartości, według których chce się żyć.",
        "Weber retoma as perguntas de Tolstói sobre o que fazer e como viver. Distingue aquilo que a ciência pode esclarecer da escolha dos valores pelos quais se quer viver.",
        "Weber se vrací k Tolstého otázkám, co máme dělat a jak máme žít. Rozlišuje mezi tím, co může objasnit věda, a volbou hodnot, podle nichž chceme žít."
    )
    "Glaucon tells the story of a ring that makes its wearer invisible. He challenges Socrates: Do we act justly because we believe it is right, or because others are watching?" -> Text(
        de, en,
        "Glaucone racconta di un anello che rende invisibile chi lo indossa. Con questa storia sfida Socrate: agiamo con giustizia perché lo riteniamo giusto o perché gli altri ci osservano?",
        "Glaucon raconte l'histoire d'un anneau qui rend invisible la personne qui le porte. Il met ainsi Socrate au défi : agissons-nous justement parce que nous le jugeons juste ou parce que les autres nous regardent ?",
        "Glaucón cuenta la historia de un anillo que hace invisible a quien lo lleva. Con ella plantea un desafío a Sócrates: ¿actuamos con justicia porque creemos que es lo correcto o porque los demás nos observan?",
        "Glaucon vertelt over een ring die de drager onzichtbaar maakt. Daarmee daagt hij Socrates uit: handelen we rechtvaardig omdat we dat juist vinden, of omdat anderen ons zien?",
        "Glaukon opowiada o pierścieniu, który czyni niewidzialnym tego, kto go nosi. Stawia Sokratesowi pytanie: czy postępujemy sprawiedliwie, bo uważamy to za słuszne, czy dlatego, że inni nas obserwują?",
        "Gláucon conta a história de um anel que torna invisível quem o usa. Com ela, desafia Sócrates: agimos com justiça por acreditarmos que é o correto ou porque os outros nos observam?",
        "Glaukón vypráví o prstenu, který svého nositele činí neviditelným. Touto příhodou vyzývá Sókrata: jednáme spravedlivě, protože to považujeme za správné, nebo protože nás ostatní sledují?"
    )
    "Frankenstein's creature observes a family without belonging. It wonders what it is and whether it is a monster. The question explores how others' views shape our self-image." -> Text(
        de, en,
        "La creatura di Frankenstein osserva una famiglia senza farne parte. Si chiede che cosa sia e se sia un mostro. La domanda esplora come lo sguardo degli altri plasmi l'immagine che abbiamo di noi stessi.",
        "La créature de Frankenstein observe une famille sans en faire partie. Elle se demande ce qu'elle est et si elle est un monstre. La question explore la manière dont le regard des autres façonne l'image de soi.",
        "La criatura de Frankenstein observa a una familia sin formar parte de ella. Se pregunta qué es y si es un monstruo. La pregunta explora cómo la mirada de los demás moldea la imagen que tenemos de nosotros mismos.",
        "Frankensteins schepsel observeert een gezin zonder erbij te horen. Het vraagt zich af wat het is en of het een monster is. De vraag onderzoekt hoe de blik van anderen ons zelfbeeld vormt.",
        "Stworzenie Frankensteina obserwuje rodzinę, do której nie należy. Zastanawia się, czym jest i czy jest potworem. Pytanie dotyczy tego, jak spojrzenie innych kształtuje obraz samego siebie.",
        "A criatura de Frankenstein observa uma família sem fazer parte dela. Pergunta-se o que é e se é um monstro. A pergunta explora como o olhar dos outros molda a imagem que temos de nós próprios.",
        "Frankensteinovo stvoření pozoruje rodinu, aniž by k ní patřilo. Ptá se, čím vlastně je a zda je netvor. Otázka se zabývá tím, jak pohled druhých utváří obraz nás samých."
    )
    "Elizabeth's aunt teases her because her romantic interest, George Wickham, is now pursuing another woman. When her aunt invites her on a trip, Elizabeth is delighted and jokingly asks what young men are compared with rocks and mountains." -> Text(
        de, en,
        "La zia di Elizabeth la prende in giro perché George Wickham, di cui Elizabeth è invaghita, ora si interessa a un'altra donna. Quando la zia la invita a fare un viaggio, Elizabeth è entusiasta e chiede scherzando che cosa siano i giovani uomini in confronto a rocce e montagne.",
        "La tante d'Elizabeth la taquine parce que George Wickham, qui lui plaît, s'intéresse désormais à une autre femme. Lorsque sa tante l'invite à voyager, Elizabeth est ravie et demande en plaisantant ce que valent les jeunes hommes face aux rochers et aux montagnes.",
        "La tía de Elizabeth se burla cariñosamente de ella porque George Wickham, por quien siente interés, ahora corteja a otra mujer. Cuando su tía la invita a viajar, Elizabeth se entusiasma y pregunta en broma qué son los jóvenes comparados con las rocas y las montañas.",
        "Elizabeths tante plaagt haar omdat George Wickham, die Elizabeth leuk vindt, inmiddels belangstelling heeft voor een andere vrouw. Wanneer haar tante haar uitnodigt voor een reis, is Elizabeth verrukt en vraagt ze voor de grap wat jonge mannen voorstellen vergeleken met rotsen en bergen.",
        "Ciotka Elizabeth droczy się z nią, bo George Wickham, którym Elizabeth była zainteresowana, zabiega teraz o względy innej kobiety. Gdy ciotka zaprasza ją w podróż, Elizabeth jest zachwycona i żartobliwie pyta, czym są młodzi mężczyźni wobec skał i gór.",
        "A tia de Elizabeth provoca-a porque George Wickham, por quem Elizabeth tem interesse, anda agora atrás de outra mulher. Quando a tia a convida para uma viagem, Elizabeth fica entusiasmada e pergunta, a brincar, o que são os jovens comparados com rochas e montanhas.",
        "Elizabethina teta ji škádlí, protože George Wickham, o kterého se Elizabeth zajímala, nyní usiluje o jinou ženu. Když ji teta pozve na cestu, Elizabeth je nadšená a žertem se ptá, co jsou mladí muži ve srovnání se skalami a horami."
    )
    "King poses this question in a sermon about a complete life. He speaks about looking beyond one's own interests and accepting responsibility for others." -> Text(
        de, en,
        "King pone questa domanda in un sermone sulla pienezza della vita. Parla della necessità di guardare oltre i propri interessi e assumersi una responsabilità verso gli altri.",
        "King pose cette question dans un sermon sur une vie accomplie. Il invite à regarder au-delà de ses propres intérêts et à prendre des responsabilités envers les autres.",
        "King plantea esta pregunta en un sermón sobre una vida plena. Habla de mirar más allá de los propios intereses y asumir responsabilidades hacia otras personas.",
        "King stelt deze vraag in een preek over een vervuld leven. Hij spreekt over verder kijken dan je eigen belangen en verantwoordelijkheid nemen voor anderen.",
        "King stawia to pytanie w kazaniu o pełni życia. Mówi o tym, by spojrzeć poza własne interesy i przyjąć odpowiedzialność za innych ludzi.",
        "King coloca esta pergunta num sermão sobre uma vida plena. Fala de olhar para além dos próprios interesses e assumir responsabilidade pelas outras pessoas.",
        "King tuto otázku klade v kázání o naplněném životě. Mluví o tom, že je třeba hledět za hranice vlastních zájmů a přijmout odpovědnost za druhé."
    )
    "In her lecture, Malala advocates every child's right to education. She asks why it is easy to give guns but hard to give books." -> Text(
        de, en,
        "Nel suo discorso Malala difende il diritto di ogni bambino all'istruzione. Si chiede perché sia facile dare armi, ma difficile dare libri.",
        "Dans son discours, Malala défend le droit de chaque enfant à l'éducation. Elle demande pourquoi il est facile de donner des armes, mais difficile de donner des livres.",
        "En su discurso, Malala defiende el derecho de todos los niños a la educación. Pregunta por qué es fácil dar armas, pero difícil dar libros.",
        "In haar toespraak zet Malala zich in voor het recht van ieder kind op onderwijs. Ze vraagt waarom het gemakkelijk is wapens te geven, maar moeilijk om boeken te geven.",
        "W swoim przemówieniu Malala opowiada się za prawem każdego dziecka do edukacji. Pyta, dlaczego łatwo jest dawać broń, a trudno dawać książki.",
        "No seu discurso, Malala defende o direito de todas as crianças à educação. Pergunta por que razão é fácil dar armas, mas difícil dar livros.",
        "Malala ve svém projevu hájí právo každého dítěte na vzdělání. Ptá se, proč je snadné dávat zbraně, ale těžké dávat knihy."
    )
    else -> additionalGreatQuestionContext(de, en) ?: Text(de, en)
}
