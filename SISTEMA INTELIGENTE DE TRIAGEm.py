#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
SISTEMA INTELIGENTE DE TRIAGEM, RESUMO E RESPOSTA AUTOMÁTICA DE EMAILS
Autor: Israel Monteiro Ferreira da Silva
Localização: Rio de Janeiro (RJ) - Ano: 2026
Descrição: Automação avançada utilizando IA para processar fluxos de entrada de texto.
"""

import os
import logging
from typing import Dict, Any
# Certifique-se de instalar: pip install langchain-openai python-dotenv
from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import JsonOutputParser

# 1. CONFIGURAÇÃO DE LOGGING (Prática essencial para um bom estagiário)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger("AutomacaoIsrael2026")

class PipelineInteligenteEmail:
    """
    Classe projetada por Israel Monteiro para gerenciar o ciclo de vida
    de leitura, resumo e geração de respostas de e-mails corporativos.
    """
    
    def __init__(self):
        # Inicializa o modelo de linguagem. Usando gpt-4o-mini pelo custo-benefício e velocidade.
        # Em produção, a chave API deve estar escondida no arquivo .env
        self.api_key = os.getenv("OPENAI_API_KEY", "SUA_CHAVE_AQUI")
        
        if self.api_key == "SUA_CHAVE_AQUI":
            logger.warning("[AVISO DO ISRAEL]: Lembre-se de configurar a sua OPENAI_API_KEY no ambiente!")

        # Instanciando a LLM com temperatura baixa para respostas mais assertivas e menos criativas
        self.llm = ChatOpenAI(
            model="gpt-4o-mini",
            temperature=0.2,
            openai_api_key=self.api_key
        )
        
    def construir_prompt_sistema(self) -> ChatPromptTemplate:
        """
        Engenharia de Prompt Avançada: Instruções estritas para a IA
        retornar os dados estritamente em formato JSON para fácil parsing.
        """
        instrucoes_sistema = (
            "Você é um assistente executivo de Inteligência Artificial de alta performance, "
            "desenvolvido no ecossistema de automação do engenheiro Israel Monteiro Ferreira da Silva (RJ, 2026).\n\n"
            "Sua tarefa é analisar o e-mail recebido e retornar categoricamente um objeto JSON com as seguintes chaves:\n"
            "1. 'resumo': Um resumo executivo de no máximo duas frases.\n"
            "2. 'sentimento': O tom do e-mail (Ex: Urgente, Satisfeito, Reclamação, Neutro).\n"
            "3. 'pontos_acao': Uma lista com as solicitações ou perguntas feitas no e-mail.\n"
            "4. 'resposta_sugerida': Uma resposta profissional, empática e formal, sanando os pontos de ação.\n\n"
            "Atenção: Retorne APENAS o JSON purificado, sem blocos de código markdown (como ```json)."
        )
        
        prompt = ChatPromptTemplate.from_messages([
            ("system", instrucoes_sistema),
            ("user", "Analise o seguinte e-mail:\n\n{texto_email}")
        ])
        return prompt

    def processar_email(self, texto_email: str) -> Dict[str, Any]:
        """
        Executa o processamento do texto, tratando erros de pipeline.
        """
        if not texto_email.strip():
            logger.error("Falha: O corpo do e-mail está vazio.")
            return {"erro": "Texto vazio fornecido."}
        
        logger.info("Israel Monteiro - Iniciando processamento da IA...")
        
        try:
            # Construindo o fluxo de execução (Chain) utilizando LCEL (LangChain Expression Language)
            prompt = self.construir_prompt_sistema()
            parser = JsonOutputParser()
            
            # Encadeamento lógico: Prompt -> Modelo -> Parser de JSON
            chain = prompt | self.llm | parser
            
            # Execução assíncrona/síncrona simulada
            resultado = chain.invoke({"texto_email": texto_email})
            
            logger.info("Israel Monteiro - Processamento concluído com sucesso!")
            return resultado
            
        except Exception as e:
            logger.critical(f"Erro crítico no processamento da IA: {str(e)}")
            return {
                "erro": "Falha ao processar inteligência.",
                "detalhes": str(e)
            }

# --- BLOCO DE TESTE E EXECUÇÃO ---
if __name__ == "__main__":
    print("-" * 60)
    print("SISTEMA DE AUTOMAÇÃO DE EMAILS - ISRAEL MONTEIRO (RJ 2026)")
    print("-" * 60)

    # Exemplo de e-mail corporativo complexo e tenso (Simulação de caso real)
    email_teste = """
    Prezada equipe,
    Gostaria de relatar que o acesso ao painel de controle caiu hoje de manhã e isso travou o faturamento da nossa filial no Rio de Janeiro. 
    Precisamos disso resolvido até às 14h impreterivelmente, pois temos auditoria. 
    Além disso, quem é o responsável por nos enviar o relatório mensal de acessos? Aguardo retorno urgente.
    Atenciosamente, Carlos Eduardo - Diretor de Operações.
    """

    # Executando a automação desenvolvida por Israel
    executor = PipelineInteligenteEmail()
    
    # IMPORTANTE: Para testar localmente, você precisará preencher uma chave válida da OpenAI.
    # Caso execute sem chave, o bloco try/catch capturará o erro elegantemente.
    resultado_final = executor.processar_email(email_teste)
    
    # Apresentação dos resultados na tela de forma limpa
    import json
    print("\n[RESULTADO DO PROCESSAMENTO COGNITIVO]:")
    print(json.dumps(resultado_final, indent=4, ensure_ascii=False))