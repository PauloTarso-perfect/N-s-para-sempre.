package com.example.model

import com.example.data.EasterEggEntity

object EasterEggProvider {
    fun generateInitialEggs(): List<EasterEggEntity> {
        val list = mutableListOf<EasterEggEntity>()
        
        // 1 - 20: Engraçados
        val funny = listOf(
            "Onde vamos comer?" to "O eterno dilema humano resolvido com um cara ou coroa cósmico.",
            "Roubo de Almofada" to "Você jura que a almofada do sofá era sua por direito.",
            "A Guerra do Ar Condicionado" to "22°C vs 18°C: A eterna batalha das estações dentro de casa.",
            "Mensagem no Grupo Errado" to "Aquele print do nosso papo que quase foi para o grupo da família.",
            "O Último Pedaço de Pizza" to "Oferecer por educação e rezar secretamente para o outro aceitar.",
            "Risada de Porquinho" to "Aquele segundo em que o riso foi tão sincero que escapou um som fofo.",
            "Áudio de 5 Minutos" to "Um podcast exclusivo narrando os acontecimentos do dia.",
            "A Fome das 23h" to "Ir até a cozinha na ponta dos pés em busca de um docinho escondido.",
            "Mestre Cuca Improvisado" to "Aquela receita da internet que ficou feia mas estranhamente deliciosa.",
            "Drama do Filme Não Escolhido" to "Passar 40 minutos escolhendo o filme no streaming e dormir nos trailers.",
            "Toque de Pés Gelados" to "Encostar o pé gelado sob a coberta só para ver a reação de susto.",
            "Dança Desajeitada na Sala" to "Sem ritmo, mas com 100% de dedicação e felicidade.",
            "O Espirro Dramático" to "Aquele espirro alto que faz o gato e todo mundo no raio de 10m pular.",
            "Protetor do Lado da Cama" to "Reivindicar o lado da cama mais perto da tomada desde o primeiro dia.",
            "Carro com Canto do Galo" to "Cantar desafinado no trânsito fingindo que é o show do ano.",
            "A Compra Impulsiva" to "Comprar uma bugiganga fofa que juramos que seria extremamente útil.",
            "Figurinha Proibida" to "Aquela figurinha no WhatsApp que só nós dois entendemos o contexto.",
            "Modo Preguiça Ativado" to "Decidir cancelar os planos para ficar jogado no sofá comendo pipoca.",
            "Penteado Maluco de Manhã" to "O cabelo desarrumado ao acordar que parece uma obra de arte abstrata.",
            "O Ladrão de Moletom" to "Aquele moletom confortável que misteriosamente trocou de dono para sempre."
        )
        funny.forEachIndexed { i, (title, desc) ->
            list.add(EasterEggEntity("ee_${i + 1}", title, desc, "Engraçado", "Explore e toque no elemento da tela no ritmo certo."))
        }

        // 21 - 40: Românticos
        val romantic = listOf(
            "Primeiro Olhar" to "Aquele fração de segundo em que o tempo pareceu parar por completo.",
            "Mãos Dadas no Frio" to "O aquecimento instantâneo que acontece quando nossas mãos se encontram.",
            "O Abraço Acolhedor" to "Aquele abraço que faz o barulho do mundo desaparecer na hora.",
            "Sorriso Involuntário" to "Pegar a si mesmo sorrindo sozinho ao olhar uma foto nossa.",
            "A Trilha Sonora de Nós" to "Aquela música que toca no rádio e instantaneamente nos transporta.",
            "Sussurro ao Ouvido" to "Palavras doces ditas bem devagar quando ninguém mais pode ouvir.",
            "Olhares do Outro Lado da Sala" to "Saber exatamente o que o outro está pensando apenas com um piscar de olhos.",
            "Café da Manhã Surpresa" to "Preparar um carinho quentinho antes mesmo do sol despertar.",
            "Bilhetinho Escondido" to "Achar uma mensagem fofa guardada no bolso do casaco.",
            "Dançar na Chuva" to "Não se importar de se molhar quando estamos juntos.",
            "O Primeiro Eu Te Amo" to "O momento em que a palavra saiu do peito antes mesmo da mente processar.",
            "Promessa de Estelar" to "Prometer cuidar um do outro em todas as fases da lua.",
            "Carinho no Cabelo" to "O cafuné que desliga qualquer estresse do dia cansativo.",
            "Parar o Tempo" to "Desejar que o relógio não avançasse durante nossos melhores encontros.",
            "O Perfume Marcante" to "Sentir o aroma do outro e sentir saudade imediata.",
            "Fotos Sem Filtro" to "A beleza da nossa espontaneidade registrada sem retoques.",
            "Apoio Incondicional" to "Ser o porto seguro quando o resto do mundo parece incerto.",
            "Sonhar com o Amanhã" to "Planejar viagens e futuros cantinhos com os olhos brilhando.",
            "Elogio Sincero" to "Ouvir 'você está lindo(a)' exatamente quando se sentia mais desajeitado.",
            "Nossa Linguagem Secreta" to "Apelidos e códigos que só fazem sentido para o nosso coração."
        )
        romantic.forEachIndexed { i, (title, desc) ->
            list.add(EasterEggEntity("ee_${i + 21}", title, desc, "Romântico", "Conecte as estrelas com carinho para desbloquear."))
        }

        // 41 - 60: Escondidos (Gestos e Toques)
        val hidden = (1..20).map { i ->
            "Segredo Cósmico #$i" to "Gesto oculto desbloqueado ao realizar interações especiais de toque sustentado na constelação."
        }
        hidden.forEachIndexed { i, (title, desc) ->
            list.add(EasterEggEntity("ee_${i + 41}", title, desc, "Escondido", "Toque longo ou gesto em forma de coração na tela."))
        }

        // 61 - 80: Horários & Sazonais
        val timeBased = listOf(
            "Madrugada dos Pensamentos (00:00)" to "O silêncio do mundo e a certeza de que você é meu melhor pensamento.",
            "Portal do Desejo (11:11)" to "Fazer um pedido especial exatamente no mesmo minuto do dia.",
            "Madrugada do Amor (03:00)" to "A hora secreta para os apaixonados insones.",
            "Bom Dia, Meu Amor (07:00)" to "Iniciar o dia lembrando da pessoa que faz tudo valer a pena.",
            "Pôr do Sol Mágico (18:00)" to "A hora dourada em que as estrelas do nosso céu começam a brilhar.",
            "Aniversário de Nós" to "A data que reescreveu a história das nossas vidas.",
            "Dia dos Namorados Espacial" to "Celebrar o amor além de qualquer órbita ou gravidade.",
            "Noite de Lua Cheia" to "A iluminação perfeita para o nosso brilho compartilhado.",
            "Primeiro Dia de Primavera" to "Florescer sentimentos renovados a cada estação.",
            "Noite de Frio e Edredom" to "A desculpa perfeita para ficar ainda mais perto."
        ) + (1..10).map { i ->
            "Momento Temporal #$i" to "Desbloqueado em condições especiais de data e horário do aplicativo."
        }
        timeBased.forEachIndexed { i, (title, desc) ->
            list.add(EasterEggEntity("ee_${i + 61}", title, desc, "Horário", "Abra o aplicativo em horários místico-românticos como 11:11 ou meia-noite."))
        }

        // 81 - 100: Desbloqueáveis & Pós-Pedido
        val unlockables = (1..20).map { i ->
            "Conquista de Amor #$i" to "Desbloqueado à medida que novos capítulos da nossa história são vivenciados e registrados no diário."
        }
        unlockables.forEachIndexed { i, (title, desc) ->
            list.add(EasterEggEntity("ee_${i + 81}", title, desc, "Desbloqueável", "Avance no diário do relacionamento e complete capítulos."))
        }

        return list
    }
}
