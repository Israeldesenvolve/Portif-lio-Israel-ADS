# Venda de ingressos com capacidade máxima de 100 pessoas

capacidade_maxima = 100
ingressos_vendidos = 0
preco_inteira = 50  # valor do ingresso inteiro em reais
preco_meia = preco_inteira / 2  # meia-entrada para estudantes

print("Bem-vindo ao sistema de venda de ingressos!")
print("Meia-entrada disponível para estudantes (R$ 25).")

while ingressos_vendidos < capacidade_maxima:
    print(f"\nIngressos disponíveis: {capacidade_maxima - ingressos_vendidos}")
    try:
        quantidade = int(input("Quantos ingressos deseja comprar? "))
        if quantidade <= 0:
            print("Por favor, digite um número positivo.")
            continue
        if ingressos_vendidos + quantidade > capacidade_maxima:
            print("Não há ingressos suficientes disponíveis.")
            continue

        meia = int(input("Quantos desses são meia-entrada para estudantes? "))
        if meia < 0 or meia > quantidade:
            print("Quantidade de meia-entrada inválida.")
            continue

        inteira = quantidade - meia
        valor_total = (inteira * preco_inteira) + (meia * preco_meia)

        print(f"\nResumo da compra:")
        if inteira > 0:
            print(f"{inteira} ingresso(s) inteiro(s) (R$ {preco_inteira} cada)")
        if meia > 0:
            print(f"{meia} meia-entrada(s) para estudantes (R$ {preco_meia} cada)")
        print(f"Valor total: R$ {valor_total}")

        confirmar = input("Deseja confirmar a compra? (s/n): ").lower()
        if confirmar == 's':
            ingressos_vendidos += quantidade
            print("Compra realizada com sucesso! Obrigado pela compra.")
        else:
            print("Compra cancelada.")
    except ValueError:
        print("Por favor, digite um número válido.")

print("\nIngressos esgotados! Evento lotado.")