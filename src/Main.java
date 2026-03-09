import java.util.Scanner;
import com.google.gson.Gson;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();

        while (true) {

            System.out.println("\n******** Conversor de Moedas ********");
            System.out.println("1 - USD → BRL");
            System.out.println("2 - BRL → USD");
            System.out.println("3 - USD → EUR");
            System.out.println("4 - EUR → USD");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            if (opcao == 5) {
                System.out.println("Encerrando programa...");
                break;
            }

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            String json = ApiService.buscarTaxas();

            Moeda moeda = gson.fromJson(json, Moeda.class);

            double taxa = 0;

            switch (opcao) {

                case 1:
                    taxa = moeda.conversion_rates.get("BRL");
                    System.out.println("Resultado: " + (valor * taxa) + " BRL");
                    break;

                case 2:
                    taxa = 1 / moeda.conversion_rates.get("BRL");
                    System.out.println("Resultado: " + (valor * taxa) + " USD");
                    break;

                case 3:
                    taxa = moeda.conversion_rates.get("EUR");
                    System.out.println("Resultado: " + (valor * taxa) + " EUR");
                    break;

                case 4:
                    taxa = 1 / moeda.conversion_rates.get("EUR");
                    System.out.println("Resultado: " + (valor * taxa) + " USD");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}