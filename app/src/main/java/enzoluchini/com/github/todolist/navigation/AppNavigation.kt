package enzoluchini.com.github.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import enzoluchini.com.github.todolist.ui.FormularioTarefaScreen
import enzoluchini.com.github.todolist.ui.ListaTarefasScreen
import enzoluchini.com.github.todolist.viewmodel.TarefaViewModel

private object Rotas {
    const val LISTA = "lista"
    const val FORMULARIO = "formulario"
    const val TAREFA_ID = "tarefaId"
    const val FORMULARIO_COM_ID = "$FORMULARIO/{$TAREFA_ID}"

    fun formulario(tarefaId: Int) = "$FORMULARIO/$tarefaId"
}

@Composable
fun AppNavigation(viewModel: TarefaViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Rotas.LISTA) {
        composable(Rotas.LISTA) {
            ListaTarefasScreen(
                viewModel = viewModel,
                onNovaTarefa = { navController.navigate(Rotas.formulario(0)) },
                onEditarTarefa = { id -> navController.navigate(Rotas.formulario(id)) }
            )
        }
        composable(
            route = Rotas.FORMULARIO_COM_ID,
            arguments = listOf(
                navArgument(Rotas.TAREFA_ID) {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val tarefaId = backStackEntry.arguments?.getInt(Rotas.TAREFA_ID) ?: 0
            FormularioTarefaScreen(
                viewModel = viewModel,
                tarefaId = tarefaId,
                onVoltar = { navController.popBackStack() }
            )
        }
    }
}
