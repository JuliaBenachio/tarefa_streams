//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
import java.util.stream.*;

class Pessoa {
    String nome;
    String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return nome + " - " + sexo;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite pessoas no formato: nome,sexo (ex: Maria,F)");
        System.out.println("Digite 'fim' para encerrar");

        List<Pessoa> listaPessoas = new ArrayList<>();

        while (true) {
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }

            String[] partes = entrada.split(",");

            if (partes.length == 2) {
                String nome = partes[0].trim();
                String sexo = partes[1].trim();

                listaPessoas.add(new Pessoa(nome, sexo));
            } else {
                System.out.println("Formato inválido! Use nome,sexo");
            }
        }

        // 🔥 Stream + Lambda para filtrar mulheres
        List<Pessoa> mulheres = listaPessoas.stream()
                .filter(p -> p.sexo.equalsIgnoreCase("F"))
                .collect(Collectors.toList());

        System.out.println("\nLista de mulheres:");
        mulheres.forEach(p -> System.out.println(p));
    }
}