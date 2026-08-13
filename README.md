# ContaBancaria

Projeto desenvolvido para aplicar conceitos de **encapsulamento** em Java.

## Regras de Negócio
- **Atributos privados:** `titular`, `saldo` e `limite` encapsulados sem `setSaldo()`.
- **Saldo inicial:** Sempre inicializado em `0.0`.
- **Depósitos:** Permite apenas valores maiores que `0`.
- **Saques com Limite:** Permite saques utilizando o `saldo + limite` disponível, aceitando saldo negativo até o limite estipulado.

## Estrutura
- `ContaBancaria.java`: Classe contendo as regras e a lógica das operações.
- `Main.java`: Bateria de testes demonstrando depósitos, saques normais, uso do limite e bloqueio de operações inválidas.

## Como Executar

### Compilar e rodar via terminal (Requer Java 21+)
javac ContaBancaria.java Main.java
java Main