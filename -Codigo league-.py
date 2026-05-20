
import pyautogui
import time

def abrir_league():
    # Configuração de segurança: mova o mouse para o canto da tela para abortar
    pyautogui.FAILSAFE = True
    pyautogui.PAUSE = 0.5 

    # 1. Pressiona a tecla Windows
    pyautogui.press('win')
    
    # 2. Aguarda o menu abrir e digita
    time.sleep(1)
    pyautogui.write('league of legends', interval=0.05)
    
    # 3. Espera os 2 segundos solicitados
    time.sleep(2)
    
    # 4. Dá o Enter
    pyautogui.press('enter')
    
    print("Comando executado. Encerrando script...")

if __name__ == "__main__":
    abrir_league()
    # O script encerra aqui automaticamente (o 'break' do processo)
