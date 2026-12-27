package com.knox.aistudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.knox.aistudio.data.ApiClient
import com.knox.aistudio.data.GenerateRequest
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KnoxStudioApp() }
    }
}

@Composable
fun KnoxStudioApp() {
    var prompt by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Ready") }
    var provider by remember { mutableStateOf("") }
    var jobId by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    MaterialTheme {
        Scaffold { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("KNOX AI STUDIO", style = MaterialTheme.typography.headlineMedium)
                Text("Hybrid AI Video Generator", style = MaterialTheme.typography.titleMedium)
                HorizontalDivider()
                Text("Text to Video", style = MaterialTheme.typography.titleLarge)
                OutlinedTextField(
                    value = prompt,
                    onValueChange = { prompt = it },
                    label = { Text("Describe your video") },
                    placeholder = { Text("A cinematic scene of a mysterious portal...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4
                )
                Button(
                    onClick = {
                        if (prompt.trim().length < 3) {
                            status = "Please enter a longer prompt"
                        } else {
                            scope.launch {
                                status = "Sending request..."
                                try {
                                    val job = ApiClient.api.createGeneration(GenerateRequest(prompt))
                                    jobId = job.id
                                    status = job.status
                                    provider = job.provider ?: ""
                                    if (job.message != null) status += " — ${job.message}"
                                } catch (e: Exception) {
                                    status = "Connection error: ${e.message}"
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Generate Video") }

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Generation Status", style = MaterialTheme.typography.titleMedium)
                        Text(status)
                        if (provider.isNotBlank()) Text("Engine: $provider")
                        if (jobId.isNotBlank()) Text("Job ID: $jobId")
                    }
                }
                Text("MVP note: the default backend provider is a demo stub; it does not create a real video yet.")
            }
        }
    }
}
