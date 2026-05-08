package main.repository;

//* Importa bibliotecas */
import java.util.List;
import java.util.Optional;

//* Importa modelo */
import main.model.Pedido;

public interface PedidoRepository {

    int obterNumeroDoProximoPedido();

    void salvar(Pedido pedido);

    List<Pedido> listarTodos();

    Optional<Pedido> buscarPorNumero(int numero);
}
