package com.example.raksha_kavach.model

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

object QuizRepository {
    val questions = listOf(
        QuizQuestion(
            question = "What is the most important PPE for working at heights?",
            options = listOf("Gloves", "Safety Harness", "Goggles", "Ear plugs"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "When should you inspect your safety helmet?",
            options = listOf("Once a year", "Before every use", "Only when damaged", "Never"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "What type of boots should be worn on a construction site?",
            options = listOf("Sandals", "Running shoes", "Steel-toe boots", "Flip-flops"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "What does PPE stand for?",
            options = listOf("Personal Protective Equipment", "Private Protection Essentials", "Public Prevention Effort", "Personal Prevention Equipment"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Which PPE protects your eyes during welding?",
            options = listOf("Helmet", "Face Shield / Goggles", "Gloves", "Boots"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "What should you do if your safety gear is damaged?",
            options = listOf("Use it anyway", "Replace it immediately", "Repair with tape", "Ignore it"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "How often should fire extinguishers be checked?",
            options = listOf("Every 5 years", "Monthly", "Only after use", "Never"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "What is a Near Miss?",
            options = listOf(
                "An accident with injury",
                "An event that could have caused injury but didn't",
                "A successful safety drill",
                "Missing a work shift"
            ),
            correctIndex = 1
        )
    )

    fun getDailyQuestions(count: Int = 3): List<QuizQuestion> {
        return questions.shuffled().take(count)
    }
}
