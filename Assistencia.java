import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class Assistencia {
    public static void main(String[] args) {
        System.out.println("Felipe, Gustavo e Nyls.");

        //instanciar um objeto
        Tecnico tecnico = new Tecnico(); //tecnico é o meu objeto e "new Tecnico()" salva ele na memória.
        tecnico.nome = "André";
        tecnico.email = "andré@myassist.com";
        tecnico.telefone ="999999999";

        System.out.println("Técnicos: ");
        tecnico.exibirInformacoes();

        Tecnico tecnico2 = new Tecnico();
        tecnico2.nome = "Marcos";
        tecnico2.email = "marcos@myassist.com";
        tecnico2.telefone ="456456456";
        System.out.println("Técnicos: ");
        //exibe os dados usando o metodo sem retorno: exibirInformacoes()
        tecnico2.exibirInformacoes();
        //exibe os dados usando o metodo retorno: exibirDados()
        System.out.println(tecnico2.exibirDados());

        Scanner leitor = new Scanner(System.in);
        Tecnico t3 = new Tecnico();
        System.out.println("Informe o nome do tecnico: ");
        t3.cadastrarNome(leitor.nextLine());


    }
}
