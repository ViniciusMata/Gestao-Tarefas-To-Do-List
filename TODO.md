# TODO - Validação Prioridade

## Status: Em progresso

### 1. [ ] Criar PriorityValidator.java
   - Caminho: `src/main/java/com/vinicius/todo/util/PriorityValidator.java`
   - Método: `static String validatePriority(Scanner sc)`

### 2. [ ] Editar app/Main.java
   - Import: `com.vinicius.todo.util.PriorityValidator`
   - Case 1 linha 41: `String prioridade = PriorityValidator.validatePriority(sc);`

### 3. [ ] Testar
   - `mvn clean compile`
   - Rodar app opção 1

**Próximo passo**: Criar PriorityValidator.java