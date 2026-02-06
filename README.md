# Mobilidade UC - Sistema de Gestão de Alugueres de Veiculos

Este projeto foi desenvolvido no ambito da unidade curricular de **Programação Orientada aos Objetos**.

## 📋 Descrição do Projeto

O objetivo principal deste trabalho foi consolidar os conceitos de programação orientada aos objetos em Java. Como tal, foi implementado um serviço de mobilidade que permite a estudantes e funcionários o aluguer de veículos como bicicletas, trotinetes elétricas e e-bikes. O sistema controla os alugueres, desde a identificação do utilizador até ao cálculo de custos baseado no tempo de utilização e serviços adicionais.

## 🛠️ Funcionalidades Principais
* **Gestão de Utilizadores:** Diferenciação entre estudantes e funcionários (Docentes e Não Docentes).
* **Gestão de Frota:** Suporte para bicicletas (individuais/duplas), trotinetes (com/sem LCD) e e-bikes (bateria fixa/removível).
* **Cálculo de Custo:** Sistema dinâmico que aplica preços distintos por tipo de utilizador e veículo.
* **Persistência de Dados:**
    * Carregamento de utilizadores e veículos a partir dos ficheiros de texto (`.txt`).
    * Gravação do histórico de alugueres através de Serialização de Objetos num ficheiro de objetos (`.obj`).

## 💻 Tecnologias Utilizadas
- **Linguagem:** Java.
- **Conceitos de Programação:**
  * Herança e Polimorfismo: Implementação de uma hierarquia de classes para evitar a redundância de código.
  * Encapsulamento: Cada classe gere internamente os seus dados, protegendo variáveis e métodos.
  * Tratamento de Erros: Gestão de erros de execução e validação de dados de entrada.
  * Documentação: Código documentado seguindo o formato **Javadoc**.
