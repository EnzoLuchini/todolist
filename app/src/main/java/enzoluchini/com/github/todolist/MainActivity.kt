package enzoluchini.com.github.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import enzoluchini.com.github.todolist.navigation.AppNavigation
import enzoluchini.com.github.todolist.ui.theme.ToDoListTheme
import enzoluchini.com.github.todolist.viewmodel.TarefaViewModel

class MainActivity : ComponentActivity() {

    private val tarefaViewModel: TarefaViewModel by viewModels {
        TarefaViewModel.factory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoListTheme {
                AppNavigation(viewModel = tarefaViewModel)
            }
        }
    }
}
