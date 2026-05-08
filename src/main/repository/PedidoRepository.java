package main.repository;

import java.util.List;
import java.util.Optional;
import main.model.Pedido;

public interface PedidoRepository {

    int obterNumeroDoProximoPedido();

    void salvar(Pedido pedido);

    List<Pedido> listarTodos();

    Optional<Pedido> buscarPorNumero(int numero);
}
