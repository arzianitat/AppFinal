package com.example.appfinal

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appfinal.adapter.TaskAdapter
import com.example.appfinal.data.TaskDatabase
import com.example.appfinal.data.TaskEntity
import com.example.appfinal.databinding.ActivityMainBinding
import com.example.appfinal.repository.TaskRepository
import com.example.appfinal.viewmodel.TaskViewModel
import com.example.appfinal.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import android.view.Menu
import android.view.MenuItem
import com.example.appfinal.R


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter

    private val viewModel: TaskViewModel by viewModels {
        TaskViewModelFactory(
            TaskRepository(
                TaskDatabase.getDatabase(this).taskDao()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        setupRecyclerView()
        observeTasks()

        binding.addTaskBtn.setOnClickListener {
            val input = android.widget.EditText(this)

            android.app.AlertDialog.Builder(this)
                .setTitle("Add Task")
                .setView(input)
                .setPositiveButton("Add") { _, _ ->
                    val text = input.text.toString()
                    if (text.isNotEmpty()) {
                        viewModel.insertTask(TaskEntity(title = text))
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            R.id.action_clear -> {

                android.app.AlertDialog.Builder(this)
                    .setTitle("Clear All Tasks")
                    .setMessage("Are you sure you want to delete all tasks?")
                    .setPositiveButton("Yes") { _, _ ->
                        viewModel.deleteAllTasks()
                    }
                    .setNegativeButton("No", null)
                    .show()

                return true
            }

            R.id.action_about -> {

                android.app.AlertDialog.Builder(this)
                    .setTitle("About")
                    .setMessage("Task Manager App\nCreated for Android Final Project")
                    .setPositiveButton("OK", null)
                    .show()

                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }



    private fun setupRecyclerView() {
        adapter = TaskAdapter(emptyList()) { task ->
            viewModel.deleteTask(task)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeTasks() {
        lifecycleScope.launch {
            viewModel.allTasks.collect { list: List<TaskEntity> ->
                adapter.updateList(list)
            }
        }
    }


}

