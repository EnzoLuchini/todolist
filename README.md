# to-do-list

Aplicativo Android de gerenciamento de tarefas desenvolvido para demonstrar um fluxo CRUD completo com persistência local. O usuário pode cadastrar, visualizar, editar, concluir e excluir tarefas sem sair do aplicativo, e os dados permanecem armazenados entre execuções.

## Tecnologias utilizadas

- Kotlin
- Jetpack Compose e Material 3
- Room
- Coroutines e Flow
- ViewModel
- Navigation Compose
- Gradle, Android Gradle Plugin e KSP

## Arquitetura e responsabilidades

O projeto separa persistência, regras de acesso aos dados, estado da interface e navegação:

```mermaid
flowchart LR
    A[MainActivity] --> B[AppNavigation]
    B --> C[ListaTarefasScreen]
    B --> D[FormularioTarefaScreen]
    C --> E[TarefaViewModel]
    D --> E
    E --> F[TarefaRepository]
    F --> G[TarefaDao]
    G --> H[(Room)]
```

### TarefaRepository

`TarefaRepository` funciona como a camada de acesso aos dados da aplicação. Ele recebe o `TarefaDao`, expõe os fluxos de consulta e concentra as operações de inserção, atualização e exclusão. Assim, as telas e a ViewModel não precisam conhecer diretamente os detalhes do Room.

### TarefaViewModel

`TarefaViewModel` conecta a interface ao repositório. A lista de tarefas é exposta como estado observável, derivado de `Flow`, e as operações de escrita são executadas no `viewModelScope`. A Factory da ViewModel monta as dependências usando o banco local da aplicação.

### ListaTarefasScreen

`ListaTarefasScreen` observa o estado enviado pela ViewModel e apresenta os registros em uma `LazyColumn`. Cada item permite marcar a tarefa como concluída, abrir a edição e solicitar a exclusão. A exclusão exige confirmação em um diálogo. O botão flutuante inicia o cadastro de uma nova tarefa. A tela também possui previews das ações principais.

### FormularioTarefaScreen

`FormularioTarefaScreen` atende aos modos de cadastro e edição. Sem um ID, inicia campos vazios e insere uma nova tarefa. Com um ID válido, observa o registro correspondente, preenche os campos e salva uma atualização preservando a condição de conclusão. O título é obrigatório, há ação de retorno e também foram incluídos previews.

### AppNavigation

`AppNavigation` utiliza um `NavHost` com duas rotas:

- `lista`: tela inicial com todas as tarefas;
- `formulario?tarefaId={tarefaId}`: formulário com argumento inteiro opcional.

O valor `-1` representa um novo cadastro. Ao editar, a lista envia o ID real da tarefa pela rota. Depois de salvar ou usar o botão de voltar, a navegação retorna para a lista sem encerrar o aplicativo.

### MainActivity

`MainActivity` cria `TarefaViewModel` por meio de sua Factory, aplica o tema e inicia `AppNavigation`. Dessa forma, o conteúdo de exemplo do template não participa mais da tela principal e a mesma instância da ViewModel é compartilhada no fluxo de navegação.

## Como executar

Requisitos usados na validação deste repositório:

- Android Studio com Android SDK 36.1 instalado;
- JDK 21 para executar o Gradle;
- emulador ou dispositivo com Android 7.0 (API 24) ou superior.

Abra a raiz do projeto no Android Studio, aguarde a sincronização do Gradle, selecione um dispositivo e execute a configuração `app`.

Também é possível validar pelo PowerShell:

```powershell
.\gradlew.bat assembleDebug lintDebug
```

A validação registrada em 27/08/2026 concluiu o build e o Android Lint sem erros. O fluxo funcional também foi executado no emulador e está registrado nas evidências abaixo.

## Evidências

Todas as capturas da pasta `docs/evidencias` foram produzidas no emulador durante a execução real do aplicativo.

| Lista inicial | Cadastro | Tarefa na lista |
| --- | --- | --- |
| <img src="docs/evidencias/01-lista-inicial.png" width="240" alt="Lista inicial de tarefas"> | <img src="docs/evidencias/02-formulario-cadastro.png" width="240" alt="Formulário de cadastro"> | <img src="docs/evidencias/04-tarefa-cadastrada.png" width="240" alt="Tarefa cadastrada na lista"> |

| Cadastro preenchido | Formulário de edição | Tarefa editada |
| --- | --- | --- |
| <img src="docs/evidencias/03-cadastro-preenchido.png" width="240" alt="Cadastro de tarefa preenchido"> | <img src="docs/evidencias/05-edicao-tarefa.png" width="240" alt="Tarefa aberta para edição"> | <img src="docs/evidencias/07-tarefa-editada.png" width="240" alt="Tarefa editada na lista"> |

| Edição | Tarefa concluída | Exclusão |
| --- | --- | --- |
| <img src="docs/evidencias/06-edicao-preenchida.png" width="240" alt="Edição de tarefa"> | <img src="docs/evidencias/08-tarefa-concluida.png" width="240" alt="Tarefa marcada como concluída"> | <img src="docs/evidencias/09-confirmacao-exclusao.png" width="240" alt="Confirmação de exclusão"> |

| Exclusão concluída | Persistência após reinício |
| --- | --- |
| <img src="docs/evidencias/10-tarefa-excluida.png" width="240" alt="Lista após excluir a tarefa"> | <img src="docs/evidencias/11-persistencia-apos-reinicio.png" width="240" alt="Tarefa persistida após reinício do aplicativo"> |

## Exclusão com confirmação

Ao tocar no ícone de lixeira, a tarefa não é removida imediatamente. Um diálogo do
Material 3 é exibido sobre a própria tela da lista, apresentando o título da tarefa
selecionada e as ações **Cancelar** e **Excluir**. Cancelar fecha o diálogo sem alterar
a lista; Excluir remove apenas a tarefa escolhida e fecha o diálogo. A sequência completa
está documentada em [EVIDENCIAS_EXCLUSAO.md](EVIDENCIAS_EXCLUSAO.md).

| Lista antes | Diálogo aberto | Após cancelar |
| --- | --- | --- |
| <img src="docs/images/exclusao/01-lista-antes.png" width="240" alt="Lista antes da exclusão"> | <img src="docs/images/exclusao/02-dialogo-aberto.png" width="240" alt="Diálogo de confirmação aberto"> | <img src="docs/images/exclusao/03-apos-cancelar.png" width="240" alt="Lista inalterada após cancelar"> |

| Diálogo novamente | Após excluir |
| --- | --- |
| <img src="docs/images/exclusao/04-dialogo-novamente.png" width="240" alt="Diálogo aberto novamente"> | <img src="docs/images/exclusao/05-apos-excluir.png" width="240" alt="Lista após confirmar a exclusão"> |
