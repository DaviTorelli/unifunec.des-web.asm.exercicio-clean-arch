package main.model;

//* Importa biblioteca */
import java.util.ArrayList;

public class Pedido {

    private int numero;
    private String cliente;
    private String status;
    private ArrayList<ItemPedido> itens;

    public Pedido(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.status = "ABERTO";
        this.itens = new ArrayList<ItemPedido>();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < itens.size(); i++) {
            total += itens.get(i).getSubtotal();
        }
        return total;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
