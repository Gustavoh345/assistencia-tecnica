import java.sql.SQLOutput;

public class TesteEquipamento {
    public static void main(String[] args){
        Cliente cliente = new Cliente();
        cliente.nome = "Maqueico Africano Preto Absoluto";
        cliente.email = "silvio999@email.com";
        cliente.telefone = "11999999999";
        Equipamento celular = new Equipamento();
        celular.marca = "Nokia";
        celular.modelo = "Nokia s40 5g (cor CARVÂO)";
        celular.numeroSerie = "1299912999";
        celular.cliente = cliente;
        System.out.println("O celular: " + celular.modelo + "\n pertence ao cliente: "+ celular.cliente.nome);
    }
}
