package Service;

import Domain.Model.Pedido;

public class PedidoService {
    public void finalizarPedido(Pedido pedido){
        if(pedido.quantidadeItens() == 0){
            throw new IllegalArgumentException("Pedido vazio");
        }

        System.out.println("Pedido finalizado com sucesso!");
        System.out.println("Total: RS" + pedido.calcularTotal());
    }
}
