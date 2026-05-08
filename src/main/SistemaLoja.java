package main;

//* Importa bibliotecas */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

//* Importa modelos */
import main.model.ItemPedido;
import main.model.Pedido;

//* Importa repositórios */
import main.repository.IMemoryPedidoRepository;
import main.repository.PedidoRepository;

//* Importa serviços */
import main.service.ItemPedidoService;
import main.service.PedidoService;
import main.service.RelatorioResumo;
import main.service.RelatorioService;

//* Importa enum */
import main.service.PedidoService.CancelamentoResultado;

public class SistemaLoja {

    private final PedidoService pedidoService;
    private final ItemPedidoService itemPedidoService;
    private final RelatorioService relatorioService;
    private final Scanner scanner = new Scanner(System.in);

    public SistemaLoja() {
        PedidoRepository pedidoRepository = new IMemoryPedidoRepository();
        this.pedidoService = new PedidoService(pedidoRepository);
        this.itemPedidoService = new ItemPedidoService();
        this.relatorioService = new RelatorioService(pedidoRepository);
    }

    public void iniciar() {
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n=========== LOJA ===========");
            System.out.println("1 - Novo Pedido");
            System.out.println("2 - Listar Pedidos");
            System.out.println("3 - Buscar Pedido");
            System.out.println("4 - Cancelar Pedido");
            System.out.println("5 - Relatório Resumido");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opcao = 0;
            }

            if (opcao == 1) {
                criarPedido();
            } else if (opcao == 2) {
                listarPedidos();
            } else if (opcao == 3) {
                buscarPedido();
            } else if (opcao == 4) {
                cancelarPedido();
            } else if (opcao == 5) {
                relatorio();
            } else if (opcao == 6) {
                System.out.println("Sistema encerrado.");
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }

    private void criarPedido() {
        System.out.print("Nome do cliente: ");
        String cliente = scanner.nextLine();

        System.out.print("Quantidade de itens: ");
        int qtdItens = Integer.parseInt(scanner.nextLine());

        List<ItemPedido> itens = new ArrayList<ItemPedido>();

        for (int i = 0; i < qtdItens; i++) {
            System.out.println("\nItem " + (i + 1));
            System.out.print("Código do produto: ");
            String codigo = scanner.nextLine();

            System.out.print("Nome do produto: ");
            String nome = scanner.nextLine();

            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            System.out.print("Preço unitário: ");
            double preco = Double.parseDouble(scanner.nextLine().replace(",", "."));

            Optional<ItemPedido> item = itemPedidoService.criarItemSeValido(codigo, nome, quantidade, preco);
            if (!item.isPresent()) {
                if (quantidade <= 0) {
                    System.out.println("Quantidade inválida. Item ignorado.");
                } else if (preco < 0) {
                    System.out.println("Preço inválido. Item ignorado.");
                }
            } else {
                itens.add(item.get());
            }
        }

        Optional<Integer> numeroPedido = pedidoService.criarPedidoComItens(cliente, itens);
        if (!numeroPedido.isPresent()) {
            System.out.println("Pedido sem itens válidos. Não foi salvo.");
        } else {
            System.out.println("Pedido criado com sucesso.");
            System.out.println("Número do pedido: " + numeroPedido.get());
            Optional<Pedido> p = pedidoService.buscarPedido(numeroPedido.get());
            if (p.isPresent()) {
                System.out.println("Valor total: R$ " + String.format("%.2f", p.get().calcularTotal()));
            }
        }
    }

    private void listarPedidos() {
        List<Pedido> pedidos = pedidoService.listarPedidos();
        if (pedidos.size() == 0) {
            System.out.println("Nenhum pedido cadastrado.");
        } else {
            for (int i = 0; i < pedidos.size(); i++) {
                Pedido p = pedidos.get(i);
                System.out.println("\n-----------------------------------");
                System.out.println("Pedido: " + p.getNumero());
                System.out.println("Cliente: " + p.getCliente());
                System.out.println("Status: " + p.getStatus());
                System.out.println("Itens:");

                for (int j = 0; j < p.getItens().size(); j++) {
                    ItemPedido item = p.getItens().get(j);
                    System.out.println(item.getCodigo() + " - " + item.getNome()
                            + " - Qtd: " + item.getQuantidade()
                            + " - Preço: " + String.format("%.2f", item.getPreco())
                            + " - Subtotal: " + String.format("%.2f", item.getSubtotal()));
                }

                System.out.println("Total: R$ " + String.format("%.2f", p.calcularTotal()));
            }
        }
    }

    private void buscarPedido() {
        System.out.print("Digite o número do pedido: ");
        int numero = Integer.parseInt(scanner.nextLine());

        Optional<Pedido> pedido = pedidoService.buscarPedido(numero);
        if (!pedido.isPresent()) {
            System.out.println("Pedido não encontrado.");
        } else {
            Pedido p = pedido.get();
            System.out.println("\nPedido encontrado:");
            System.out.println("Cliente: " + p.getCliente());
            System.out.println("Status: " + p.getStatus());
            System.out.println("Total: R$ " + String.format("%.2f", p.calcularTotal()));
        }
    }

    private void cancelarPedido() {
        System.out.print("Digite o número do pedido a cancelar: ");
        int numero = Integer.parseInt(scanner.nextLine());

        CancelamentoResultado resultado = pedidoService.cancelarPedido(numero);
        if (resultado == CancelamentoResultado.NAO_ENCONTRADO) {
            System.out.println("Pedido não encontrado.");
        } else if (resultado == CancelamentoResultado.JA_CANCELADO) {
            System.out.println("Pedido já está cancelado.");
        } else {
            System.out.println("Pedido cancelado com sucesso.");
        }
    }

    private void relatorio() {
        RelatorioResumo resumo = relatorioService.gerarResumo();
        System.out.println("\n=========== RELATÓRIO ===========");
        System.out.println("Total de pedidos: " + resumo.getTotalPedidos());
        System.out.println("Pedidos cancelados: " + resumo.getPedidosCancelados());
        System.out.println("Valor total movimentado: R$ " + String.format("%.2f", resumo.getValorTotalMovimentado()));
    }
}
