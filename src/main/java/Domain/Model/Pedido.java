package Domain.Model;

import java.util.*;

public class Pedido {
    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(ItemPedido item){
        itens.add(item);
    }

    public double calcularTotal(){
        return itens.stream().mapToDouble(ItemPedido::calcularSubTotal).sum();
    }

    public int quantidadeItens(){
        return itens.size();
    }
}
