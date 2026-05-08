package main.service;

//* Importa bibliotecas */
import java.util.List;
import java.util.Optional;

//* Importa modelo */
import main.model.ItemPedido;
import main.model.Pedido;

//* Importa repositório */
import main.repository.PedidoRepository;

public class PedidoService {

    public enum CancelamentoResultado {
        SUCESSO,
        NAO_ENCONTRADO,
        JA_CANCELADO
    }

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Optional<Integer> criarPedidoComItens(String cliente, List<ItemPedido> itens) {
        if (itens == null || itens.isEmpty()) {
            return Optional.empty();
        }
        int numero = pedidoRepository.obterNumeroDoProximoPedido();
        Pedido pedido = new Pedido(numero, cliente);
        for (ItemPedido item : itens) {
            pedido.adicionarItem(item);
        }
        pedidoRepository.salvar(pedido);
        return Optional.of(numero);
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.listarTodos();
    }

    public Optional<Pedido> buscarPedido(int numero) {
        return pedidoRepository.buscarPorNumero(numero);
    }

    public CancelamentoResultado cancelarPedido(int numero) {
        Optional<Pedido> opt = pedidoRepository.buscarPorNumero(numero);
        if (!opt.isPresent()) {
            return CancelamentoResultado.NAO_ENCONTRADO;
        }
        Pedido p = opt.get();
        if ("CANCELADO".equals(p.getStatus())) {
            return CancelamentoResultado.JA_CANCELADO;
        }
        p.setStatus("CANCELADO");
        return CancelamentoResultado.SUCESSO;
    }
}
