package com.suman.kotlin_variance_modifiers

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.suman.kotlin_variance_modifiers.databinding.ActivityMainBinding
import com.suman.kotlin_variance_modifiers.model.Person
import com.suman.kotlin_variance_modifiers.model.User
import com.suman.kotlin_variance_modifiers.viewModels.UserViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val viewModel: UserViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // in (Contravariance)
        val personCollector : FlowCollector<Person> = FlowCollector{person->
            binding.txtview.text = person.name
        }
        lifecycleScope.launch {
            viewModel.getUserFlow().collect(personCollector)
        }

    }





}