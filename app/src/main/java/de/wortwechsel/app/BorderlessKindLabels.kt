package de.wortwechsel.app

private val italianBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "MODO DI DIRE",
    "DREI AUSSAGEN" to "TRE AFFERMAZIONI",
    "ZUSAMMEN" to "INSIEME",
    "RATEN" to "INDOVINA",
    "GEO" to "GEO",
    "SPRACHBILD" to "PAROLE PER IMMAGINI",
    "SPRACHKUNDE" to "ALLA SCOPERTA DELLE PAROLE",
    "ALLTAGSVERGLEICH" to "CONFRONTO QUOTIDIANO",
    "MITBRINGSEL" to "QUALCOSA DA CONDIVIDERE",
    "PERSPEKTIVWECHSEL" to "CAMBIO DI PROSPETTIVA"
)

private val frenchBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "EXPRESSION",
    "DREI AUSSAGEN" to "TROIS AFFIRMATIONS",
    "ZUSAMMEN" to "ENSEMBLE",
    "RATEN" to "DEVINETTE",
    "GEO" to "GÉO",
    "SPRACHBILD" to "LES MOTS EN IMAGE",
    "SPRACHKUNDE" to "À LA DÉCOUVERTE DES MOTS",
    "ALLTAGSVERGLEICH" to "COMPARER LE QUOTIDIEN",
    "MITBRINGSEL" to "À PARTAGER",
    "PERSPEKTIVWECHSEL" to "CHANGEMENT DE PERSPECTIVE"
)

private val spanishBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "EXPRESIÓN",
    "DREI AUSSAGEN" to "TRES AFIRMACIONES",
    "ZUSAMMEN" to "EN COMÚN",
    "RATEN" to "ADIVINA",
    "GEO" to "GEO",
    "SPRACHBILD" to "PALABRAS EN IMÁGENES",
    "SPRACHKUNDE" to "DESCUBRIR PALABRAS",
    "ALLTAGSVERGLEICH" to "COMPARAR EL DÍA A DÍA",
    "MITBRINGSEL" to "ALGO PARA COMPARTIR",
    "PERSPEKTIVWECHSEL" to "CAMBIO DE PERSPECTIVA"
)

private val dutchBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "UITDRUKKING",
    "DREI AUSSAGEN" to "DRIE BEWERINGEN",
    "ZUSAMMEN" to "SAMEN",
    "RATEN" to "RADEN",
    "GEO" to "GEO",
    "SPRACHBILD" to "WOORDEN IN BEELD",
    "SPRACHKUNDE" to "WOORDEN ONTDEKKEN",
    "ALLTAGSVERGLEICH" to "DAGELIJKS LEVEN VERGELIJKEN",
    "MITBRINGSEL" to "IETS OM TE DELEN",
    "PERSPEKTIVWECHSEL" to "ANDER PERSPECTIEF"
)

private val polishBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "WYRAŻENIE",
    "DREI AUSSAGEN" to "TRZY STWIERDZENIA",
    "ZUSAMMEN" to "RAZEM",
    "RATEN" to "ZGADYWANIE",
    "GEO" to "GEO",
    "SPRACHBILD" to "SŁOWA NA OBRAZKACH",
    "SPRACHKUNDE" to "ODKRYWANIE SŁÓW",
    "ALLTAGSVERGLEICH" to "PORÓWNANIE CODZIENNOŚCI",
    "MITBRINGSEL" to "COŚ, CZYM MOŻNA SIĘ PODZIELIĆ",
    "PERSPEKTIVWECHSEL" to "ZMIANA PERSPEKTYWY"
)

private val portugueseBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "EXPRESSÃO",
    "DREI AUSSAGEN" to "TRÊS AFIRMAÇÕES",
    "ZUSAMMEN" to "EM CONJUNTO",
    "RATEN" to "ADIVINHAR",
    "GEO" to "GEO",
    "SPRACHBILD" to "PALAVRAS EM IMAGENS",
    "SPRACHKUNDE" to "DESCOBRIR PALAVRAS",
    "ALLTAGSVERGLEICH" to "COMPARAR O DIA A DIA",
    "MITBRINGSEL" to "ALGO PARA PARTILHAR",
    "PERSPEKTIVWECHSEL" to "MUDAR DE PERSPETIVA"
)

private val czechBorderlessKindLabels = mapOf(
    "REDEWENDUNG" to "RČENÍ",
    "DREI AUSSAGEN" to "TŘI TVRZENÍ",
    "ZUSAMMEN" to "SPOLEČNĚ",
    "RATEN" to "HÁDÁNÍ",
    "GEO" to "GEO",
    "SPRACHBILD" to "SLOVA NA OBRÁZKU",
    "SPRACHKUNDE" to "OBJEVOVÁNÍ SLOV",
    "ALLTAGSVERGLEICH" to "SROVNÁNÍ KAŽDODENNOSTI",
    "MITBRINGSEL" to "NĚCO KE SDÍLENÍ",
    "PERSPEKTIVWECHSEL" to "ZMĚNA PERSPEKTIVY"
)

internal fun borderlessKindLabel(kind: Text, language: Language): String =
    when (language) {
        Language.IT -> italianBorderlessKindLabels[kind.de]
        Language.FR -> frenchBorderlessKindLabels[kind.de]
        Language.ES -> spanishBorderlessKindLabels[kind.de]
        Language.NL -> dutchBorderlessKindLabels[kind.de]
        Language.PL -> polishBorderlessKindLabels[kind.de]
        Language.PT -> portugueseBorderlessKindLabels[kind.de]
        Language.CS -> czechBorderlessKindLabels[kind.de]
        else -> null
    } ?: questionKindLabel(kind, language)
