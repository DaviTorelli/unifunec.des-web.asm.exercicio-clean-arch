package main.service;

import java.util.List;
import main.model.Pedido;
import main.repository.PedidoRepository;

public class RelatorioService {

    private final PedidoRepository pedidoRepository;

    public RelatorioService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public RelatorioResumo gerarResumo() {
        List<Pedido> pedidos = pedidoRepository.listarTodos();
        int pedidosCancelados = 0;
        double valorTotal = 0;

        for (Pedido p : pedidos) {
            if ("CANCELADO".equals(p.getStatus())) {
                pedidosCancelados++;
            }
            valorTotal += p.calcularTotal();
        }

        return new RelatorioResumo(pedidos.size(), pedidosCancelados, valorTotal);
    }
}
