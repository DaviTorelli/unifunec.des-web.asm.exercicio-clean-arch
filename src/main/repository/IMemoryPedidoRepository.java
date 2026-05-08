package main.repository;

//* Importa bibliotecas */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//* Importa modelo */
import main.model.Pedido;

public class IMemoryPedidoRepository implements PedidoRepository {

    private final List<Pedido> pedidos = new ArrayList<Pedido>();
    private int contadorPedido = 1;

    @Override
    public int obterNumeroDoProximoPedido() {
        return contadorPedido;
    }

    @Override
    public void salvar(Pedido pedido) {
        pedidos.add(pedido);
        contadorPedido++;
    }

    @Override
    public List<Pedido> listarTodos() {
        return new ArrayList<Pedido>(pedidos);
    }

    @Override
    public Optional<Pedido> buscarPorNumero(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumero() == numero) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }
}
