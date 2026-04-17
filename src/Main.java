import entities.Sale;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);

        System.out.print("Entre o caminho do arquivo: ");
        String path = in.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            List<Sale> sales = new ArrayList<>();
            String line = br.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                sales.add(new Sale(Integer.parseInt(fields[0]), Integer.parseInt(fields[1]),
                        fields[2], Integer.parseInt(fields[3]), Double.parseDouble(fields[4])));

                line = br.readLine();
            }

            Map<String, Double> totalSeller = new HashMap<>();

            sales.forEach(s -> {
                String seller = s.getSeller();
                double total = s.getTotal();

                totalSeller.put(
                        seller,
                        totalSeller.getOrDefault(seller, 0.0) + total
                );
            });

            System.out.println("\nTotal de vendas por vendedor:");
            totalSeller.forEach((seller, total) -> System.out.printf("%s - R$ %.2f%n", seller, total));

        } catch (FileNotFoundException e) {
            System.out.printf("Erro: " + path + " (O sistema não pode encontrar o arquivo especificado)");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}