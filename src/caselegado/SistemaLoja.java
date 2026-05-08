package caselegado;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaLoja {

    private ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
    private Scanner scanner = new Scanner(System.in);
    private int contadorPedido = 1;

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

        Pedido pedido = new Pedido(contadorPedido, cliente);

        System.out.print("Quantidade de itens: ");
        int qtdItens = Integer.parseInt(scanner.nextLine());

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

            if (quantidade <= 0) {
                System.out.println("Quantidade inválida. Item ignorado.");
            } else if (preco < 0) {
                System.out.println("Preço inválido. Item ignorado.");
            } else {
                ItemPedido item = new ItemPedido(codigo, nome, quantidade, preco);
                pedido.adicionarItem(item);
            }
        }

        if (pedido.getItens().size() == 0) {
            System.out.println("Pedido sem itens válidos. Não foi salvo.");
        } else {
            pedidos.add(pedido);
            System.out.println("Pedido criado com sucesso.");
            System.out.println("Número do pedido: " + contadorPedido);
            System.out.println("Valor total: R$ " + String.format("%.2f", pedido.calcularTotal()));
            contadorPedido++;
        }
    }

    private void listarPedidos() {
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

        boolean encontrado = false;

        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);

            if (p.getNumero() == numero) {
                encontrado = true;
                System.out.println("\nPedido encontrado:");
                System.out.println("Cliente: " + p.getCliente());
                System.out.println("Status: " + p.getStatus());
                System.out.println("Total: R$ " + String.format("%.2f", p.calcularTotal()));
            }
        }

        if (!encontrado) {
            System.out.println("Pedido não encontrado.");
        }
    }

    private void cancelarPedido() {
        System.out.print("Digite o número do pedido a cancelar: ");
        int numero = Integer.parseInt(scanner.nextLine());

        boolean encontrado = false;

        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);

            if (p.getNumero() == numero) {
                encontrado = true;

                if (p.getStatus().equals("CANCELADO")) {
                    System.out.println("Pedido já está cancelado.");
                } else {
                    p.setStatus("CANCELADO");
                    System.out.println("Pedido cancelado com sucesso.");
                }
            }
        }

        if (!encontrado) {
            System.out.println("Pedido não encontrado.");
        }
    }

    private void relatorio() {
        int totalPedidos = pedidos.size();
        int pedidosCancelados = 0;
        double valorTotal = 0;

        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);

            if (p.getStatus().equals("CANCELADO")) {
                pedidosCancelados++;
            }

            valorTotal += p.calcularTotal();
        }

        System.out.println("\n=========== RELATÓRIO ===========");
        System.out.println("Total de pedidos: " + totalPedidos);
        System.out.println("Pedidos cancelados: " + pedidosCancelados);
        System.out.println("Valor total movimentado: R$ " + String.format("%.2f", valorTotal));
    }
}
