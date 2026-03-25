import java.io.IOException;
import java.util.Scanner;

public class Menu {
    public void inicializar() {
        ConsultaCep consultaCep = new ConsultaCep();

        System.out.println("Digite um número de CEP (apenas dígitos, sem traços ou pontos):");
        String cep = new Scanner(System.in).nextLine();

        try {
            Endereco endereco = consultaCep.buscaEnderecoPorCep(cep);
            System.out.println(endereco);
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.salvarJson(endereco);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicação.");
        }
    }
}
