package com.example.name_job2_userprofilereg

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.name_job2_userprofilereg.data.Note
import com.example.name_job2_userprofilereg.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Retrieve Note data using IntentCompat for better compatibility
        val note = IntentCompat.getParcelableExtra(intent, "note_data", Note::class.java)

        // Populate UI or show error
        if (note != null) {
            Log.d("DetailActivity", "Note received: ${note.name}, ${note.gmail}")
            binding.detailName.text = note.name
            binding.detailGmailSub.text = note.gmail
            binding.detailPhone.text = note.phone
            binding.detailGmail.text = note.gmail
            binding.detailAddress.text = note.address
            binding.detailDob.text = note.dob
        } else {
            Log.e("DetailActivity", "Note data is null!")
            Toast.makeText(this, "Failed to load note data", Toast.LENGTH_SHORT).show()
            // Finish if data is missing to avoid showing a blank screen
            finish()

        }
    }
}
