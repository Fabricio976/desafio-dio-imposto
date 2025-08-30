## Projeto Simples: Calculadora de Impostos com Padrão Strategy

A Solução com o Padrão Strategy</br>
O padrão Strategy propõe a criação de uma interface que define a operação comum (neste caso, calcularImposto) e classes concretas que implementam essa interface para cada algoritmo específico.

**Componentes do Projeto:**</br>
Interface | ImpostoStrategy: Define o contrato que todas as estratégias de cálculo de imposto devem seguir.

Classes Concretas | Icms, Ipi: Implementam a interface ImpostoStrategy com suas respectivas regras de cálculo.

Classe de Contexto | Orcamento: Mantém uma referência a um objeto ImpostoStrategy e o utiliza para realizar o cálculo.

**Vantagens da Abordagem com Strategy**</br>
Flexibilidade e Extensibilidade: Para adicionar um novo imposto (por exemplo, PIS), basta criar uma nova classe Pis que implemente ImpostoStrategy. Não é necessário alterar a classe Orcamento ou qualquer código existente.

Desacoplamento: A classe Orcamento não está acoplada às regras de negócio específicas de cada imposto. Ela apenas conhece a interface ImpostoStrategy.

Código mais Limpo e Organizado: As responsabilidades são bem definidas. Cada classe tem um único propósito, tornando o código mais fácil de entender e manter.

Facilidade de Teste: Cada estratégia de imposto pode ser testada de forma isolada, facilitando a criação de testes unitários.
