import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Gson gson = new Gson();
        int opcao = 0;
        String chaveAPI = "a201545a26f859e6b4fd8b18"; // Sua chave configurada

        System.out.println("***************************************************");
        System.out.println("Seja bem-vindo ao Conversor de Moeda! =]");

        while (opcao != 7) {
            System.out.println("""
                    
                    1) Dólar [USD] =>> Peso argentino [ARS]
                    2) Peso argentino [ARS] =>> Dólar [USD]
                    3) Dólar [USD] =>> Real brasileiro [BRL]
                    4) Real brasileiro [BRL] =>> Dólar [USD]
                    5) Dólar [USD] =>> Peso colombiano [COP]
                    6) Peso colombiano [COP] =>> Dólar [USD]
                    7) Sair
                    Escolha uma opção válida:
                    ***************************************************""");

            opcao = leitura.nextInt();
            if (opcao == 7) break;

            String moedaBase = "";
            String moedaAlvo = "";

            switch (opcao) {
                case 1 -> { moedaBase = "USD"; moedaAlvo = "ARS"; }
                case 2 -> { moedaBase = "ARS"; moedaAlvo = "USD"; }
                case 3 -> { moedaBase = "USD"; moedaAlvo = "BRL"; }
                case 4 -> { moedaBase = "BRL"; moedaAlvo = "USD"; }
                case 5 -> { moedaBase = "USD"; moedaAlvo = "COP"; }
                case 6 -> { moedaBase = "COP"; moedaAlvo = "USD"; }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            System.out.println("Digite o valor que deseja converter:");
            double valorParaConversao = leitura.nextDouble();

            try {
                String endereco = "https://v6.exchangerate-api.com/v6/" + chaveAPI + "/latest/" + moedaBase;
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                Moedas minhasMoedas = gson.fromJson(response.body(), Moedas.class);
                Double taxa = minhasMoedas.conversion_rates().get(moedaAlvo);
                double valorConvertido = valorParaConversao * taxa;

                System.out.printf("Valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                        valorParaConversao, moedaBase, valorConvertido, moedaAlvo);

            } catch (Exception e) {
                System.out.println("Erro ao realizar a conversão. Verifique sua conexão.");
            }
        }
        System.out.println("Programa finalizado!");
    }
}