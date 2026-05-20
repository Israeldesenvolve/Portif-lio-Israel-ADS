# Valores de conversão aproximados em 25/08/2025
# 1 USD (Dólar Americano) é a base para todos os cálculos.
valores_conversao = {
    'USD': 1.0,
    'BRL': 5.5,    # Real Brasileiro
    'EUR': 0.95,   # Euro
    'RUB': 90.0,   # Rublo Russo
    'ARS': 1000.0, # Peso Argentino
}

def converter_moeda(valor, moeda_origem, moeda_destino):
    """
    Converte um valor de uma moeda para outra.
    A conversão é feita em duas etapas:
    1. O valor de origem é convertido para a moeda base (USD).
    2. O valor em USD é convertido para a moeda de destino.
    """
    # Verifica se as moedas de origem e destino são válidas,
    # ou seja, se elas existem no nosso dicionário de valores.
    if moeda_origem not in valores_conversao or moeda_destino not in valores_conversao:
        return "Moeda inválida. Por favor, use BRL, USD, EUR, RUB ou ARS."

    # Calcula o valor na moeda base (USD).
    # Exemplo: Se 55 BRL, 55 / 5.5 = 10 USD.
    valor_em_usd = valor / valores_conversao[moeda_origem]
    
    # Converte o valor de USD para a moeda final.
    # Exemplo: 10 USD para EUR, 10 * 0.95 = 9.5 EUR.
    valor_convertido = valor_em_usd * valores_conversao[moeda_destino]
    
    return valor_convertido

def iniciar_calculadora_de_moedas():
    """
    Esta função inicia a interface da calculadora de moedas,
    solicitando valores e moedas para conversão.
    O programa continua rodando até que o usuário decida sair.
    """
    print("--- Bem-vindo(a) à sua Calculadora de Conversão de Moedas! ---")
    print("Moedas disponíveis: BRL (Real), USD (Dólar), EUR (Euro), RUB (Rublo), ARS (Peso Argentino)")

    # O loop principal que mantém a calculadora funcionando.
    while True:
        try:
            # Pede ao usuário para digitar os dados para a conversão.
            valor = float(input("\nDigite o valor que você quer converter: "))
            moeda_origem = input("De qual moeda? (ex: BRL): ").upper()
            moeda_destino = input("Para qual moeda? (ex: USD): ").upper()

            # Chama a função de conversão e guarda o resultado.
            resultado = converter_moeda(valor, moeda_origem, moeda_destino)

            # Se o resultado for uma mensagem de erro (string), exibe a mensagem.
            if isinstance(resultado, str):
                print(resultado)
            # Se for um número, formata e exibe o resultado da conversão.
            else:
                print(f"\n{valor:.2f} {moeda_origem} é equivalente a {resultado:.2f} {moeda_destino}.")

        # Captura erros se o usuário digitar algo que não seja um número no valor.
        except ValueError:
            print("Ops! Entrada inválida. Por favor, digite um número para o valor.")
        
        # Pergunta se o usuário quer continuar.
        continuar = input("\nDeseja fazer outra conversão? (s/n): ").lower()
        if continuar != 's':
            print("Obrigado por usar a calculadora de moedas. Até a próxima!")
            break # Encerra o loop e o programa.

# O código só será executado se o arquivo for rodado diretamente.
if __name__ == "__main__":
    iniciar_calculadora_de_moedas()