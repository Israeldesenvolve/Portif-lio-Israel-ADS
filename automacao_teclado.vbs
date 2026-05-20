' Script VBScript para Automação de Teclado (Versão Corrigida para Windows 11)
' Objetivo: Abrir Word -> Fechar Sem Salvar -> Reiniciar PC

Set WshShell = WScript.CreateObject("WScript.Shell")

' PARTE 1: Abrir o Word de forma mais direta (Método Run)
' O comando "winword.exe" é universal para iniciar o Microsoft Word.N
WshShell.Run "winword.exe"

' Espera 4 segundos para o Word iniciar e a janela ficar ativa.
WScript.Sleep 4000 

' ---

' PARTE 2: Fechar o Word sem salvar
' Alt + F4 na janela ativa do Word.
' O Word perguntará "Deseja salvar?".
WshShell.SendKeys "%{F4}" 

' Espera 1 segundo para a caixa de diálogo "Salvar Alterações" aparecer.
WScript.Sleep 1000

' Envia a tecla 'N' para "Não Salvar" no diálogo do Word.
' No Windows em Português, a tecla 'N' normalmente corresponde ao botão "Não Salvar" ou "Não".
WshShell.SendKeys "N"

' Espera 2 segundos para o Word fechar.
WScript.Sleep 2000

' ---

' PARTE 3: Reiniciar o PC (Alt + F4 no Desktop, Seta Direita, Enter)

' 1. Minimiza todas as janelas para garantir que o Alt+F4 abra o diálogo "Desligar o Windows" no Desktop.
' WshShell.SendKeys "#d" ' (Tecla Windows + D) - *Opcional, mas recomendado*

' 2. Pressiona Alt + F4. Isso abrirá o diálogo "Desligar o Windows".
WshShell.SendKeys "%{F4}"

' Espera 1 segundo para o diálogo aparecer.
WScript.Sleep 1000

' 3. Envia a tecla de Seta para a Direita.
' O padrão é geralmente "Desligar". A seta para a direita muda para "Reiniciar".
WshShell.SendKeys "{RIGHT}" 

' 4. Pressiona Enter para confirmar a reinicialização.
WshShell.SendKeys "~"

' Fim da automação - o computador será reiniciado.
WScript.Quit