package main.service;

//* Importa bibliotecas */ 
import java.util.Optional;

//* Importa modelo */
import main.model.ItemPedido;

public class ItemPedidoService {

    public Optional<ItemPedido> criarItemSeValido(String codigo, String nome, int quantidade, double preco) {
        if (quantidade <= 0) {
            return Optional.empty();
        }
        if (preco < 0) {
            return Optional.empty();
        }
        return Optional.of(new ItemPedido(codigo, nome, quantidade, preco));
    }
}
