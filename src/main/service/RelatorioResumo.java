package main.service;

public class RelatorioResumo {

    private final int totalPedidos;
    private final int pedidosCancelados;
    private final double valorTotalMovimentado;

    public RelatorioResumo(int totalPedidos, int pedidosCancelados, double valorTotalMovimentado) {
        this.totalPedidos = totalPedidos;
        this.pedidosCancelados = pedidosCancelados;
        this.valorTotalMovimentado = valorTotalMovimentado;
    }

    public int getTotalPedidos() {
        return totalPedidos;
    }

    public int getPedidosCancelados() {
        return pedidosCancelados;
    }

    public double getValorTotalMovimentado() {
        return valorTotalMovimentado;
    }
}
