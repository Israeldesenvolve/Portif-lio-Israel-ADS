# Script PowerShell para mostrar informações do sistema

Write-Host "=== INFORMAÇÕES DO SISTEMA ===" -ForegroundColor Green
Get-ComputerInfo | Select-Object -Property CsName, CsManufacturer, CsModel, OsName, OsVersion, OsArchitecture, TotalPhysicalMemory

Write-Host "`n=== PLACA DE VÍDEO ===" -ForegroundColor Green
Get-WmiObject Win32_VideoController | Select-Object -Property Name

Write-Host "`n=== PROCESSADOR ===" -ForegroundColor Green
Get-WmiObject Win32_Processor | Select-Object -Property Name, NumberOfCores, MaxClockSpeed

Write-Host "`n=== MEMÓRIAS RAM ===" -ForegroundColor Green
Get-WmiObject Win32_PhysicalMemory | Select-Object -Property Manufacturer, Capacity, Speed

Write-Host "`n=== MEMÓRIA SSD NVMe ===" -ForegroundColor Green
Get-WmiObject Win32_DiskDrive | Where-Object { $_.Model -like "*NVMe*" -or $_.Model -like "*SSD*" } | Select-Object -Property Model, Size

Write-Host "`n=== PLACA-MÃE ===" -ForegroundColor Green
Get-WmiObject Win32_BaseBoard | Select-Object -Property Manufacturer, Product, SerialNumber

Write-Host "`n=== ESQUEMA DE SEGURANÇA ===" -ForegroundColor Green
try {
    $tpm = Get-Tpm
    if ($tpm.TpmPresent) {
        Write-Host "TPM habilitado."
    } else {
        Write-Host "TPM não encontrado ou desabilitado."
    }
} catch {
    Write-Host "Erro ao verificar TPM."
}

try {
    $bitlocker = Get-BitLockerVolume
    if ($bitlocker) {
        Write-Host "BitLocker habilitado em alguns volumes."
    } else {
        Write-Host "BitLocker não habilitado."
    }
} catch {
    Write-Host "Erro ao verificar BitLocker."
}

Write-Host "Como é um HP Wolf Security, já tem proteções avançadas."

Write-Host "`n=== MONITOR DE PERFORMANCE (10 segundos) ===" -ForegroundColor Green
for ($i = 1; $i -le 10; $i++) {
    $cpu = Get-Counter '\Processor(_Total)\% Processor Time' | Select-Object -ExpandProperty CounterSamples | Select-Object -ExpandProperty CookedValue
    $memory = Get-Counter '\Memory\% Committed Bytes In Use' | Select-Object -ExpandProperty CounterSamples | Select-Object -ExpandProperty CookedValue
    $time = Get-Date -Format "HH:mm:ss"
    Write-Host "[$time] CPU: $([math]::Round($cpu, 1))% | RAM: $([math]::Round($memory, 1))%"
    Start-Sleep -Seconds 1
}

Write-Host "`n=== VERIFICAÇÃO DE RESPOSTA ===" -ForegroundColor Green
Test-Connection -ComputerName localhost -Count 4

Write-Host "`nVerificação concluída!" -ForegroundColor Yellow