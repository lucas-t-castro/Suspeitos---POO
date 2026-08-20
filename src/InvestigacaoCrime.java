import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvestigacaoCrime {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> respostasPositivas = new ArrayList<>();

        String[] perguntas = {
                "Telefonou para a vítima? (s/n): ",
                "Esteve no local do crime? (s/n): ",
                "Mora perto da vítima? (s/n): ",
                "Devia para a vítima? (s/n): ",
                "Já trabalhou para a vítima? (s/n): "
        };

        for (String pergunta : perguntas) {
            System.out.print(pergunta);
            String resposta = scanner.nextLine().toLowerCase();

            if (resposta.equals("s") || resposta.equals("sim")) {
                respostasPositivas.add(resposta);
            }
        }

        int totalPositivas = respostasPositivas.size();

        if (totalPositivas == 2) {
            System.out.println("Classificação: Suspeita");
        } else if (totalPositivas >= 3 && totalPositivas <= 4) {
            System.out.println("Classificação: Cúmplice");
        } else if (totalPositivas == 5) {
            System.out.println("Classificação: Assassina");
        } else {
            System.out.println("Classificação: Inocente");
        }

        scanner.close();
    }
}