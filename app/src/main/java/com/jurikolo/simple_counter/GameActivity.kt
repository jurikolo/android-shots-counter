package name.jurikolo.simple_counter

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class GameActivity : AppCompatActivity() {
    private var homeShotsCount = 0
    private var awayShotsCount = 0

    private lateinit var homeShotsTextView: TextView
    private lateinit var awayShotsTextView: TextView
    private lateinit var homeIncreaseButton: Button
    private lateinit var homeDecreaseButton: Button
    private lateinit var awayIncreaseButton: Button
    private lateinit var awayDecreaseButton: Button
    private lateinit var restartButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        initializeViews()
        setupClickListeners()
        updateDisplays()
    }

    private fun initializeViews() {
        homeShotsTextView = findViewById(R.id.tvHomeShots)
        awayShotsTextView = findViewById(R.id.tvAwayShots)
        homeIncreaseButton = findViewById(R.id.btnHomeIncrease)
        homeDecreaseButton = findViewById(R.id.btnHomeDecrease)
        awayIncreaseButton = findViewById(R.id.btnAwayIncrease)
        awayDecreaseButton = findViewById(R.id.btnAwayDecrease)
        restartButton = findViewById(R.id.btnRestart)
    }

    private fun setupClickListeners() {
        homeIncreaseButton.setOnClickListener {
            homeShotsCount++
            updateDisplays()
        }

        homeDecreaseButton.setOnClickListener {
            if (homeShotsCount > 0) {
                homeShotsCount--
                updateDisplays()
            }
        }

        awayIncreaseButton.setOnClickListener {
            awayShotsCount++
            updateDisplays()
        }

        awayDecreaseButton.setOnClickListener {
            if (awayShotsCount > 0) {
                awayShotsCount--
                updateDisplays()
            }
        }

        restartButton.setOnClickListener {
            showRestartConfirmationDialog()
        }
    }

    private fun updateDisplays() {
        homeShotsTextView.text = homeShotsCount.toString()
        awayShotsTextView.text = awayShotsCount.toString()
    }

    private fun showRestartConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Restart Game")
            .setMessage("Are you sure you want to restart the game? This will reset both counters to 0.")
            .setPositiveButton("Yes") { _, _ ->
                restartGame()
            }
            .setNegativeButton("No", null)
            .show()
    }

    private fun restartGame() {
        homeShotsCount = 0
        awayShotsCount = 0
        updateDisplays()
    }
}