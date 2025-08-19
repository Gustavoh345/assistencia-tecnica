public class Tecnico {

    String nome;
    String telefone;
    String email;



    //Um método sem retorno
    void exibirInformacoes()
    {
        System.out.println("---------------------------");
        System.out.println("Nome: "+nome);
        System.out.println("Email: "+email);
        System.out.println("Telefone: "+telefone);

    }

    //Metodo com retorno
    String exibirDados()
    {
        //usando uma variavel local no return
        String texto = "\n---------------------------";
        texto += "\nNome: "+nome;
        texto += "\nEmail: "+email;
        texto += "\nTelefone: "+telefone;
        return texto;

    }

    String exibirDados2()
    {
        //return sem uma variavel local
        return "\n---------------------------"
         + "\nNome: " + nome
         + "\nEmail: " + email
         + "\nTelefone: "+telefone;
    }

    //Método sem retorno que recebe parametro
    void cadastrarNome(String nome)
    {
        this.nome = nome;
    }

    void cadastrarTecnico(String nome, String email, String telefone)
    {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }
}