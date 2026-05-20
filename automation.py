import pyautogui
import time

# Configurações de SEGURANÇA MÁXIMA
pyautogui.PAUSE = 0.8  # Aumenta o intervalo entre comandos para o Windows processar
pyautogui.FAILSAFE = True # Se algo der errado, arraste o mouse para o canto superior esquerdo para PARAR

def automacao_blindada():
    try:
        # 1. Limpar a área de trabalho
        pyautogui.hotkey('win', 'd')
        time.sleep(1)

        # 2. Abrir Informações do Sistema (Caminho direto para não errar)
        pyautogui.hotkey('win', 'r')
        time.sleep(0.5)
        pyautogui.write('control system') # Abre direto as propriedades do sistema
        pyautogui.press('enter')
        time.sleep(4) # Espera a janela abrir completamente
        pyautogui.hotkey('alt', 'f4')
        time.sleep(1)

        # 3. Abrir o Word
        pyautogui.hotkey('win', 'r')
        time.sleep(0.5)
        pyautogui.write('winword')
        pyautogui.press('enter')
        
        # Espera generosa para o Word (Ponto onde a maioria dos scripts falha)
        time.sleep(8) 
        pyautogui.press('enter') # Entra no documento em branco
        time.sleep(2)

        # 4. Configurar Fonte (Método Infalível)
        pyautogui.hotkey('ctrl', 'd') # Abre janela de Fonte
        time.sleep(1.5)
        pyautogui.write('Times New Roman')
        pyautogui.press('tab', presses=3) # Pula Estilo, Estilo da Fonte e vai para Tamanho
        pyautogui.write('25')
        pyautogui.press('enter')
        time.sleep(1)

        # 5. Digitar o texto (Sem acentos complexos para evitar conflito de teclado)
        texto = (
            "Sujeito: Eu, Israel Monteiro Ferreira (Aposto explicativo).\n"
            "Verbo: estou ensinando (Locucao verbal).\n"
            "Objetos: te e a programar com automacao."
        )
        pyautogui.write(texto, interval=0.02)
        time.sleep(2)

        # 6. Fechar sem salvar (Método para Word em Português)
        pyautogui.hotkey('alt', 'f4')
        time.sleep(2)
        pyautogui.press('n') # 'n' de 'Não Salvar' no Office BR
        time.sleep(1)

        # 7. Reiniciar o Computador (Comando de linha de comando - Não falha)
        # Se quiser apenas testar sem reiniciar, comente a linha abaixo.
        pyautogui.hotkey('win', 'r')
        time.sleep(0.5)
        pyautogui.write('shutdown /r /t 10') # Reinicia em 10 segundos
        pyautogui.press('enter')

    except Exception as e:
        print(f"Erro detectado: {e}")

if __name__ == "__main__":
    print("O script começará em 5 segundos. Não mexa no mouse ou teclado!")
    time.sleep(5)
    automacao_blindada()
