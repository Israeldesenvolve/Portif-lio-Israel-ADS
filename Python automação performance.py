import subprocess
import time
import platform
import psutil

def print_header(title):
    print(f"\n{'='*50}")
    print(f" {title.upper()} ")
    print(f"{'='*50}")

def get_system_info():
    print_header("Informações Gerais do Sistema")
    print(f"Nome do PC: {platform.node()}")
    print(f"Fabricante: {platform.system()}")
    print(f"Modelo: {platform.release()}")
    print(f"Arquitetura: {platform.architecture()[0]}")
    print(f"Processador: {platform.processor()}")
    print(f"Memória RAM Total: {psutil.virtual_memory().total // (1024**3)} GB")

def get_video_card():
    print_header("Placa de Vídeo")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_VideoController | Select-Object Name,DriverVersion,AdapterRAM'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_processor():
    print_header("Processador")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_Processor | Select-Object Name,NumberOfCores,NumberOfLogicalProcessors,MaxClockSpeed'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_ram():
    print_header("Memórias RAM")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_PhysicalMemory | Select-Object Manufacturer,Capacity,Speed,MemoryType'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_disks():
    print_header("Discos (SSD NVMe)")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_DiskDrive | Select-Object Model,Size,InterfaceType,MediaType'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_motherboard():
    print_header("Placa-Mãe")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_BaseBoard | Select-Object Manufacturer,Product,SerialNumber,Version'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_os():
    print_header("Sistema Operacional")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-CimInstance Win32_OperatingSystem | Select-Object Caption,Version,BuildNumber,TotalVisibleMemorySize,FreePhysicalMemory'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_security():
    print_header("Segurança")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-Tpm'], capture_output=True, text=True, timeout=10)
        if "TpmPresent" in result.stdout and "True" in result.stdout:
            print("TPM: Habilitado")
        else:
            print("TPM: Desabilitado ou não encontrado")
    except Exception as e:
        print(f"Erro TPM: {e}")

    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-BitLockerVolume'], capture_output=True, text=True, timeout=10)
        if result.stdout.strip():
            print("BitLocker: Habilitado")
        else:
            print("BitLocker: Desabilitado")
    except Exception as e:
        print(f"Erro BitLocker: {e}")

    print("HP Wolf Security: Verificar configurações adicionais no sistema.")

def get_network():
    print_header("Rede")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-NetAdapter | Select-Object Name,Status,MacAddress,LinkSpeed'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_services():
    print_header("Serviços Importantes")
    try:
        result = subprocess.run(['powershell.exe', '-Command', "Get-Service | Where-Object { $_.Name -in 'wuauserv','WinDefend','SecurityCenter','wscsvc' } | Select-Object Name,Status,DisplayName"], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def get_processes():
    print_header("Processos Ativos (Top 10 por CPU)")
    try:
        result = subprocess.run(['powershell.exe', '-Command', 'Get-Process | Sort-Object CPU -Descending | Select-Object -First 10 | Select-Object Name,CPU,Memory'], capture_output=True, text=True, timeout=10)
        print(result.stdout.strip())
    except Exception as e:
        print(f"Erro: {e}")

def monitor_performance(duration=10):
    print_header(f"Monitor de Performance ({duration} segundos)")
    start = time.time()
    try:
        while time.time() - start < duration:
            cpu = psutil.cpu_percent(interval=1)
            memory = psutil.virtual_memory()
            disk = psutil.disk_usage('/')
            agora = time.strftime('%H:%M:%S')
            print(f"[{agora}] CPU: {cpu:.1f}% | RAM: {memory.percent:.1f}% ({memory.used // (1024**2)} MB / {memory.total // (1024**2)} MB) | Disco: {disk.percent:.1f}%")
    except KeyboardInterrupt:
        print("Monitor parado.")

def check_response():
    print_header("Verificação de Resposta")
    try:
        result = subprocess.run(['ping', '-n', '4', 'localhost'], capture_output=True, text=True, timeout=10)
        print(result.stdout)
        if "Resposta de" in result.stdout or "Reply from" in result.stdout:
            print("Computador respondendo bem!")
        else:
            print("Problemas de resposta detectados.")
    except Exception as e:
        print(f"Erro: {e}")

def main():
    print("🚀 Mostrando Toda a Configuração do PC HP!")
    print("Isso vai exibir todas as especificações técnicas para você ver e mostrar aos amigos.")

    get_system_info()
    get_video_card()
    get_processor()
    get_ram()
    get_disks()
    get_motherboard()
    get_os()
    get_security()
    get_network()
    get_services()
    get_processes()
    monitor_performance(10)
    check_response()

    print("\n✅ Configuração completa exibida!")
    print("Mostre aos seus amigos! 😎")

if __name__ == "__main__":
    main()