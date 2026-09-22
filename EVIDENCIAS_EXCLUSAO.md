# Evidências — Exclusão com confirmação

Sequência capturada no emulador demonstrando o fluxo seguro de exclusão de tarefas.
Ao tocar no ícone de lixeira, um diálogo do Material 3 é exibido sobre a própria tela
da lista, informando o título da tarefa selecionada e oferecendo as ações **Cancelar**
e **Excluir**. Somente a tarefa escolhida é removida.

## 1. Lista antes da exclusão

![Lista antes da exclusão](docs/images/exclusao/01-lista-antes.png)

## 2. Diálogo aberto com a tarefa selecionada

Tarefa selecionada: **testes 123**.

![Diálogo de confirmação aberto](docs/images/exclusao/02-dialogo-aberto.png)

## 3. Resultado ao cancelar

A lista permanece inalterada após tocar em **Cancelar**.

![Resultado após cancelar](docs/images/exclusao/03-apos-cancelar.png)

## 4. Nova abertura do diálogo

Tarefa selecionada: **tarefa 4**.

![Diálogo de confirmação aberto novamente](docs/images/exclusao/04-dialogo-novamente.png)

## 5. Resultado após confirmar a exclusão

Apenas a **tarefa 4** foi removida; as demais tarefas foram preservadas.

![Resultado após excluir](docs/images/exclusao/05-apos-excluir.png)
