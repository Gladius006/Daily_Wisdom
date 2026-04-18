package com.example.randomquote

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuote: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var btnNewQuote: Button
    private lateinit var tvQuoteNumber: TextView

    private val quotes = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("In the middle of every difficulty lies opportunity.", "Albert Einstein"),
        Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote("Life is what happens when you're busy making other plans.", "John Lennon"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle"),
        Quote("Spread love everywhere you go. Let no one ever come to you without leaving happier.", "Mother Teresa"),
        Quote("When you reach the end of your rope, tie a knot in it and hang on.", "Franklin D. Roosevelt"),
        Quote("Always remember that you are absolutely unique. Just like everyone else.", "Margaret Mead"),
        Quote("Do not go where the path may lead, go instead where there is no path and leave a trail.", "Ralph Waldo Emerson"),
        Quote("You will face many defeats in life, but never let yourself be defeated.", "Maya Angelou"),
        Quote("The greatest glory in living lies not in never falling, but in rising every time we fall.", "Nelson Mandela"),
        Quote("In the end, it's not the years in your life that count. It's the life in your years.", "Abraham Lincoln"),
        Quote("Never let the fear of striking out keep you from playing the game.", "Babe Ruth"),
        Quote("Life is either a daring adventure or nothing at all.", "Helen Keller"),
        Quote("Many of life's failures are people who did not realize how close they were to success when they gave up.", "Thomas A. Edison"),
        Quote("You have brains in your head. You have feet in your shoes. You can steer yourself any direction you choose.", "Dr. Seuss"),
        Quote("If life were predictable it would cease to be life, and be without flavor.", "Eleanor Roosevelt"),
        Quote("If you look at what you have in life, you'll always have more.", "Oprah Winfrey"),
        Quote("If you want to live a happy life, tie it to a goal, not to people or things.", "Albert Einstein")
    )

    private var currentIndex = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvQuote = findViewById(R.id.tvQuote)
        tvAuthor = findViewById(R.id.tvAuthor)
        btnNewQuote = findViewById(R.id.btnNewQuote)
        tvQuoteNumber = findViewById(R.id.tvQuoteNumber)

        displayRandomQuote()

        btnNewQuote.setOnClickListener {
            animateAndShowQuote()
        }
    }

    private fun animateAndShowQuote() {
        val fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)

        tvQuote.startAnimation(fadeOut)
        tvAuthor.startAnimation(fadeOut)

        fadeOut.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(animation: android.view.animation.Animation?) {}
            override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
            override fun onAnimationEnd(animation: android.view.animation.Animation?) {
                displayRandomQuote()
                tvQuote.startAnimation(fadeIn)
                tvAuthor.startAnimation(fadeIn)
            }
        })
    }

    private fun displayRandomQuote() {
        var newIndex: Int
        do {
            newIndex = (quotes.indices).random()
        } while (newIndex == currentIndex && quotes.size > 1)

        currentIndex = newIndex
        val quote = quotes[currentIndex]

        tvQuote.text = "\u201C${quote.text}\u201D"
        tvAuthor.text = "— ${quote.author}"
        tvQuoteNumber.text = "${currentIndex + 1} / ${quotes.size}"
    }
}

data class Quote(val text: String, val author: String)
