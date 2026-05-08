# Loja — exemplo refatorado (SOLID e Clean Architecture)

Este projeto é um sistema de pedidos em console que foi reorganizado para estudar refatoração guiada por **SOLID** e por ideias de **Clean Architecture**:

- entidades em `model`;
- persistência atrás de interface (`repository`);
- casos de uso em `service`;
- borda do console separada (`SistemaLoja` como controller e `LojaConsolePresenter` para as telas).

O código não usa framework; o foco é ver dependências apontando para abstrações (por exemplo, serviços que dependem de `PedidoRepository`, não do armazenamento concreto em memória).

## Requisitos

- Java JDK 8 ou superior (o Ant está configurado para `source` / `target` 1.8).
- Apache Ant instalado e no `PATH` (`ant -version`).

## Compilar com Ant

Na raiz do projeto (pasta onde está o `build.xml`):

```bash
ant compile
```

Isso gera as classes em `build/classes/`.

Outros alvos úteis do `build.xml`:

| Comando   | Efeito |
|-----------|--------|
| `ant clean` | Remove `build/` e `dist/`. |
| `ant run`   | Compila e executa `main.Main`. |
| `ant jar`   | Gera o JAR em `dist/` (ex.: `CaseLegadoRefatoracao.jar`). |

## Executar com `java` e `-cp` (classpath)

Depois de compilar, rode a classe principal informando o diretório das classes no classpath:

```bash
java -cp build/classes main.Main
```

No Linux ou macOS o separador de classpath é `:` (como acima). No Windows use `;` e barras conforme o sistema:

```bash
java -cp build\classes main.Main
```

### Alternativa com JAR

```bash
ant jar
java -jar dist/CaseLegadoRefatoracao.jar
```

## NetBeans (opcional)

Projeto compatível com NetBeans 8 ou superior: **File → Open Project**, selecione esta pasta e use **F6** para executar (`main.class=main.Main` em `nbproject/project.properties`).

## Pacote principal

`main`
