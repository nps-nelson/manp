package com.example.quizapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswer: Int
)

class MainActivity : AppCompatActivity() {

    private val questions = listOf(
        Question(
            "Quel langage est principalement utilisé pour le développement Android natif ?",
            listOf("Python", "Kotlin", "Swift", "Ruby"),
            1
        ),
        Question(
            "Quel composant Android représente une interface utilisateur unique ?",
            listOf("Service", "BroadcastReceiver", "Activity", "ContentProvider"),
            2
        ),
        Question(
            "Quel outil est le système de build officiel pour Android ?",
            listOf("Maven", "Gradle", "Ant", "Make"),
            1
        ),
        Question(
            "Comment appelle-t-on le fichier de configuration principal d'une application Android ?",
            listOf("AndroidManifest.xml", "config.json", "build.xml", "settings.gradle"),
            0
        )
    )

    private var currentQuestionIndex = 0
    private var score = 0

    private lateinit var questionTextView: TextView
    private lateinit var optionsRadioGroup: RadioGroup
    private lateinit var submitButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        questionTextView = findViewById(R.id.questionTextView)
        optionsRadioGroup = findViewById(R.id.optionsRadioGroup)
        submitButton = findViewById(R.id.submitButton)

        loadQuestion()

        submitButton.setOnClickListener {
            val selectedId = optionsRadioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Veuillez sélectionner une réponse", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRadioButton = findViewById<RadioButton>(selectedId)
            val answerIndex = optionsRadioGroup.indexOfChild(selectedRadioButton)

            if (answerIndex == questions[currentQuestionIndex].correctAnswer) {
                score++
            }

            currentQuestionIndex++
            if (currentQuestionIndex < questions.size) {
                loadQuestion()
            } else {
                showScore()
            }
        }
    }

    private fun loadQuestion() {
        optionsRadioGroup.clearCheck()
        val currentQuestion = questions[currentQuestionIndex]
        questionTextView.text = currentQuestion.text

        for (i in 0 until optionsRadioGroup.childCount) {
            val radioButton = optionsRadioGroup.getChildAt(i) as RadioButton
            radioButton.text = currentQuestion.options[i]
        }
    }

    private fun showScore() {
        questionTextView.text = "Quiz terminé !\n\nVotre score : $score / ${questions.size}"
        optionsRadioGroup.visibility = View.GONE
        submitButton.text = "Recommencer"
        submitButton.setOnClickListener {
            currentQuestionIndex = 0
            score = 0
            optionsRadioGroup.visibility = View.VISIBLE
            submitButton.text = "Valider"
            // Re-setup listener
            recreate()
        }
    }
}
