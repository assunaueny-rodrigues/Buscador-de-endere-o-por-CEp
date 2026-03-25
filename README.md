# Buscador por CEP

Esta é uma aplicação simples em Java que permite consultar informações de endereço a partir de um CEP (Código de Endereçamento Postal) brasileiro.

## O que faz

A aplicação conecta-se à API gratuita ViaCEP (https://viacep.com.br/) para buscar dados como logradouro, bairro, cidade e complemento com base no CEP informado pelo usuário.

## Como usar

1. **Pré-requisitos**:
   - Java 11 ou superior instalado.
   - Biblioteca Gson (baixe o JAR em https://github.com/google/gson e adicione ao classpath).

2. **Compilar**:
   - Navegue até a pasta `src` do projeto.
   - Execute: `javac *.java`

3. **Executar**:
   - Na pasta `src`, execute: `java -cp .;gson.jar Main` (no Windows; ajuste para Linux/Mac se necessário).
   - Digite um CEP válido (8 dígitos) quando solicitado.
   - A aplicação exibirá os dados do endereço ou uma mensagem de erro se o CEP for inválido ou houver problemas de conexão.

## Exemplo de uso

```
Digite o CEP (8 dígitos): 01001000
Endereco[cep=01001-000, logradouro=Praça da Sé, localidade=São Paulo, bairro=Sé, complemento=Lado ímpar]
```

## Estrutura do projeto

- `src/ConsultaCep.java`: Classe responsável pela consulta à API.
- `src/Endereco.java`: Record que representa os dados do endereço.
- `src/Main.java`: Classe principal que interage com o usuário.

## Observações

- CEPs inválidos ou inexistentes geram mensagens de erro.
- A aplicação trata erros de rede e valida o formato do CEP.
- Ideal para aprendizado de Java, APIs HTTP e manipulação de JSON.
