# Chain of Responsibility — Sistema de Aprovação de Despesas

<p align="center">
  <a href="https://www.ufjf.br/" rel="noopener">
    <img width=261 height=148 src="https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Logo_da_UFJF.png/640px-Logo_da_UFJF.png" alt="Logo UFJF">
  </a>
</p>

<h3 align="center">DCC078-2025.3-A — Aspectos Avançados em Engenharia de Software (UFJF/ICE)</h3>

---

## 📝 Sumário
- [Sobre](#sobre)
- [Diagrama Nível de Projeto](#diagrama)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Exemplo de Uso](#exemplo)
- [Como Executar e Testes](#testes)
- [Autor](#autor)

## 🧐 Sobre <a name="sobre"></a>
> **Disciplina:** DCC078 – Aspectos Avançados em Engenharia de Software   </br>
> **Projeto:** Sistema de Aprovação de Despesas - Chain of Responsibility   </br>
> **Docente:** Prof. Marco Antônio Pereira Araújo  </br>
> **Data de entrega:** 06/11/2025   </br>
> **Aluno:** [Gabriel Campos Lima Alves](#autor)  </br>

### Padrão Chain of Responsibility
Implementação do padrão **Chain of Responsibility** para estabelecer uma cadeia de aprovadores de despesas em uma organização.
O **Chain of Responsibility** é um padrão comportamental que permite passar requisições ao longo de uma cadeia de manipuladores, demonstrando:
- Desacoplamento entre cliente e responsáveis pela requisição
- Cadeia dinâmica de processadores (aprovadores)
- Flexibilidade para adicionar novos níveis de aprovação
- Permite que cada aprovador decida se processa ou passa para o próximo
- Elimina a necessidade de switch/if statements para determinar quem aprova

## 📐 Diagrama de Classe <a name="diagrama"></a>
O diagrama abaixo representa a arquitetura do projeto, destacando a aplicação do padrão **Chain of Responsibility** no sistema de aprovação:

<p align="center">
  <img src="./ChainOfResponsibility.png" alt="Diagrama de Classe - Chain of Responsibility" width="800"/>
</p>

## 🚀 Funcionalidades <a name="funcionalidades"></a>
### Sistema de Aprovação de Despesas Implementado
- **TipoDespesa**: Interface para definir tipos de despesas
- **TipoDespesaMaterial/Viagem/Equipamento/Investimento/Consultoria**: Implementações concretas Singleton
- **Despesa**: Classe que encapsula uma despesa com seu tipo
- **Aprovador**: Classe abstrata base que implementa a cadeia
- **AprovadorAnalista/Gerente/Diretor/CEO**: Aprovadores concretos em cada nível

### Recursos
- ✅ Cadeia de aprovação configurável dinamicamente
- ✅ Cada aprovador valida apenas despesas de seu nível
- ✅ Automaticamente passa para o próximo aprovador se necessário
- ✅ Retorna o cargo do aprovador ou "Sem aprovacao" se não houver responsável
- ✅ Fácil extensão para adicionar novos níveis de aprovação
- ✅ Desacoplamento entre tipos de despesa e aprovadores
- ✅ Utilização de Singleton para tipos de despesa (imutáveis)

##  Tecnologias <a name="tecnologias"></a>
- **Java 11+**
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências
- **Git** - Controle de versão

## 📊 Exemplo de Uso <a name="exemplo"></a>
```java
Aprovador ceo = new AprovadorCEO(null);
Aprovador diretor = new AprovadorDiretor(ceo);
Aprovador gerente = new AprovadorGerente(diretor);
Aprovador analista = new AprovadorAnalista(gerente);

Despesa material = new Despesa(TipoDespesaMaterial.getTipoDespesaMaterial());
String aprovadorMaterial = analista.aprovarDespesa(material);
System.out.println(aprovadorMaterial);

Despesa viagem = new Despesa(TipoDespesaViagem.getTipoDespesaViagem());
String aprovadorViagem = analista.aprovarDespesa(viagem);
System.out.println(aprovadorViagem);

Despesa equipamento = new Despesa(TipoDespesaEquipamento.getTipoDespesaEquipamento());
String aprovadorEquipamento = analista.aprovarDespesa(equipamento);
System.out.println(aprovadorEquipamento);

Despesa investimento = new Despesa(TipoDespesaInvestimento.getTipoDespesaInvestimento());
String aprovadorInvestimento = analista.aprovarDespesa(investimento);
System.out.println(aprovadorInvestimento);

Despesa consultoria = new Despesa(TipoDespesaConsultoria.getTipoDespesaConsultoria());
String aprovadorConsultoria = analista.aprovarDespesa(consultoria);
System.out.println(aprovadorConsultoria);

Aprovador diretorGeral = new AprovadorCEO(null);
Aprovador novoDiretor = new AprovadorDiretor(diretorGeral);
Aprovador novoGerente = new AprovadorGerente(novoDiretor);

public void processarDespesa(Aprovador primeiroAprovador, Despesa despesa) {
    String resultado = primeiroAprovador.aprovarDespesa(despesa);
    System.out.println("Despesa aprovada por: " + resultado);
}
```

## 🧪 Como Executar e Testes <a name="testes"></a>
### Cobertura de Testes
- ✅ **Testes de Aprovação em Primeiro Nível**: Material é aprovado pelo Analista
- ✅ **Testes de Passagem na Cadeia**: Viagem passa do Analista para o Gerente
- ✅ **Testes de Múltiplos Níveis**: Equipamento passa por múltiplos aprovadores até o Diretor
- ✅ **Testes do Topo da Cadeia**: Investimento vai até o CEO
- ✅ **Testes do Padrão**: Consultoria retorna "Sem aprovacao"

### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+

### Comandos
```bash
# Compilar o projeto
mvn clean compile

# Executar testes
mvn test

# Executar teste específico
mvn test -Dtest=DespesaTest#deveRetornarAnalistaParaAprovacaoMaterial

# Empacotar
mvn package
```

## 👨‍💻 Autor <a name="autor"></a>
**Gabriel Campos Lima Alves**
Matrícula: 202176005
Email: campos.gabriel@estudante.ufjf.br
GitHub: [@CamposCodes](https://github.com/CamposCodes)

---

*Projeto de uso acadêmico exclusivo para a disciplina DCC078 - UFJF*
