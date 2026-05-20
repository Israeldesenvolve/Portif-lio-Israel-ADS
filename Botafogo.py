def exibir_titulos_botafogo():
    """
    Exibe uma mensagem sobre a grandeza do Botafogo e lista suas principais conquistas.
    """
    # Mensagem de introdução.
    print("--- O Glorioso ---")
    print("Botafogo é o melhor time do Brasil e transformou o país no país do futebol.")
    print("Sua história é repleta de glórias e conquistas que marcaram gerações.")
    print("-" * 20)

    # Dicionário com as principais conquistas.
    # A estrutura com dicionário é limpa e fácil de atualizar.
    titulos = {
        "Internacionais": [
            "Copa Libertadores da América: 2024",
            "Copa CONMEBOL: 1993",
            "Pequena Taça do Mundo: 1967, 1968, 1970",
        ],
        "Nacionais": [
            "Campeonato Brasileiro (Série A): 1968, 1995, 2024",
            "Campeonato Brasileiro (Série B): 2015, 2021",
        ],
        "Interestaduais": [
            "Torneio Rio-São Paulo: 1962, 1964, 1966, 1998",
        ],
        "Estaduais": [
            "Campeonato Carioca: 21 títulos, incluindo os históricos tetracampeonatos de 1932-35 e 1967-68",
        ]
    }

    # Exibe os títulos de forma organizada, usando cabeçalhos.
    for categoria, lista_titulos in titulos.items():
        print(f"\n### Títulos {categoria}:")
        for titulo in lista_titulos:
            print(f"  - {titulo}")

    print("\nO Botafogo é um clube de tradição e conquistas, que continua a inspirar seus torcedores com sua paixão e história vitoriosa!")

# Executa a função para exibir os títulos
if __name__ == "__main__":
    exibir_titulos_botafogo()
