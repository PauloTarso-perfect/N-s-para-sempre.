package com.example.data.model

data class AstronomyCapsule(
    val dateText: String = "24 de Junho de 2026",
    val location: String = "Tubarão, Santa Catarina, Brasil",
    val coordinates: String = "-28.4831° S, -49.0069° W",
    val weather: String = "18°C • Céu limpo com brisa suave de sul",
    val moonPhase: String = "Lua Crescente (78% iluminada)",
    val sunsetTime: String = "17:34 BRT",
    val moonriseTime: String = "14:15 BRT",
    val visibleConstellations: List<String> = listOf(
        "Cruzeiro do Sul (Crux)",
        "Escorpião (Antares)",
        "Centauro (Alpha Centauri)",
        "Lira (Vega)",
        "Constelação Duda & Paulo ✨"
    ),
    val message: String = "No dia 24/06/2026, sob o céu límpido de Tubarão, as estrelas se alinharam para dar início à nossa história de amor. O universo testemunhou o instante exato em que nos tornamos um só."
)

object InitialContentData {
    val initialMemories = listOf(
        com.example.data.db.MemoryEntity(
            id = 1,
            title = "O Primeiro Encontro",
            dateText = "24/06/2026 • Tubarão",
            description = "O dia em que nossos olhares se cruzaram pela primeira vez. Naquela mesma noite, o nosso primeiro beijo e a certeza instantânea de que algo muito especial havia começado.",
            iconName = "star",
            imageResName = "img_story_beginning_1785698436894",
            isHighlight = true
        ),
        com.example.data.db.MemoryEntity(
            id = 2,
            title = "A Presença Diária",
            dateText = "Desde Junho de 2026",
            description = "Passamos a nos ver quase todos os dias. A conexão cresceu de forma tão leve, rápida e profunda que parecia que já nos conhecíamos de outras vidas.",
            iconName = "favorite",
            imageResName = "img_hero_night_sky_1785698411123",
            isHighlight = false
        ),
        com.example.data.db.MemoryEntity(
            id = 3,
            title = "O Novo Ciclo de Vida",
            dateText = "Recente",
            description = "A assinatura da demissão de um dos empregos marcou a libertação e o encerramento de um ciclo para você. E simboliza o início de uma nova fase cheia de luz, conquistas e amor entre nós.",
            iconName = "sparkles",
            imageResName = "img_flower_garden_1785698449837",
            isHighlight = true
        ),
        com.example.data.db.MemoryEntity(
            id = 4,
            title = "Pequenas Coisas & Risos",
            dateText = "Todos os dias",
            description = "As conversas sem fim de madrugada, as risadas espontâneas, os olhares cúmplices no meio da multidão e a paz de estar nos braços um do outro.",
            iconName = "heart_smile",
            imageResName = "img_time_capsule_1785698462853",
            isHighlight = false
        )
    )

    val initialBucketList = listOf(
        com.example.data.db.BucketListItemEntity(id = 1, title = "Viajar juntos para ver a Aurora Boreal", category = "Viagem", isCompleted = false),
        com.example.data.db.BucketListItemEntity(id = 2, title = "Passar um fim de semana numa cabana na serra com lareira", category = "Romance", isCompleted = false),
        com.example.data.db.BucketListItemEntity(id = 3, title = "Cozinhar um jantar especial de 3 pratos juntos", category = "Momento", isCompleted = true, completionDate = "2026-07-15"),
        com.example.data.db.BucketListItemEntity(id = 4, title = "Fazer uma viagem inesquecível de praia na Bahia", category = "Viagem", isCompleted = false),
        com.example.data.db.BucketListItemEntity(id = 5, title = "Assistir ao pôr do sol no topo de uma montanha", category = "Aventura", isCompleted = false)
    )

    val initialLoveReasons = listOf(
        com.example.data.db.LoveReasonEntity(id = 1, number = 1, reason = "Pelo seu sorriso que ilumina qualquer dia escuro."),
        com.example.data.db.LoveReasonEntity(id = 2, number = 2, reason = "Pela forma carinhosa e doce como você cuida das pessoas ao seu redor."),
        com.example.data.db.LoveReasonEntity(id = 3, number = 3, reason = "Porque com você, a vida ganhou uma cor nova e vibrante."),
        com.example.data.db.LoveReasonEntity(id = 4, number = 4, reason = "Pela coragem com que você abraça seus novos ciclos e desafios."),
        com.example.data.db.LoveReasonEntity(id = 5, number = 5, reason = "Pelo abraço seguro que parece o meu lugar favorito no mundo."),
        com.example.data.db.LoveReasonEntity(id = 6, number = 6, reason = "Porque até nos momentos em silêncio a nossa sintonia é perfeita."),
        com.example.data.db.LoveReasonEntity(id = 7, number = 7, reason = "Pelas risadas bobas que só a gente entende."),
        com.example.data.db.LoveReasonEntity(id = 8, number = 8, reason = "Porque desde 24/06/2026 eu sou mais feliz a cada dia com você."),
        com.example.data.db.LoveReasonEntity(id = 9, number = 9, reason = "Pelo seu olhar compreensivo e acolhedor."),
        com.example.data.db.LoveReasonEntity(id = 10, number = 10, reason = "Porque o meu futuro fica incomparavelmente lindo ao seu lado.")
    )
}
