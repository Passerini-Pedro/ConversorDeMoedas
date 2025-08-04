package org.example;

import org.example.model.ExchangeResponse;
import org.example.service.ExchangeService;

import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ExchangeService service = new ExchangeService();

    public static void main(String[] args) {
        try {
            System.out.print("Digite a moeda base (ex: BRL): ");
            String base = scanner.nextLine().trim();

            ExchangeResponse resp = service.fetchRates(base);
            Map<String, Double> rates = resp.rates();  // note: access via record
            System.out.println("Taxas obtidas para " + base.toUpperCase());

            while (true) {
                System.out.println("\nOpções:");
                System.out.println("1. Mostrar todas as taxas");
                System.out.println("2. Filtrar moedas específicas");
                System.out.println("3. Converter valor");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                int opt = Integer.parseInt(scanner.nextLine());

                switch (opt) {
                    case 1 ->
                            rates.forEach((k, v) -> System.out.printf("%s: %.4f%n", k, v));
                    case 2 -> {
                        System.out.print("Moedas (ex: EUR,BRL,USD): ");
                        String[] list = scanner.nextLine().split(",");
                        service.filterRates(rates, list)
                                .forEach((k, v) -> System.out.printf("%s: %.4f%n", k, v));
                    }
                    case 3 -> {
                        // Mostra as moedas disponíveis para o usuário
                        System.out.println("Moedas disponíveis: " + rates.keySet());

                        System.out.print("Moeda destino (ex: EUR): ");
                        String target = scanner.nextLine().trim().toUpperCase();

                        // Verifica se a moeda existe mesmo (evita NPE)
                        if (rates == null || !rates.containsKey(target)) {
                            System.out.println("Moeda não disponível: " + target);
                            break;
                        }

                        System.out.print("Valor em " + base.toUpperCase() + " (use ponto como separador decimal): ");
                        String amountInput = scanner.nextLine().trim();

                        double amount;
                        try {
                            amount = Double.parseDouble(amountInput);
                        } catch (NumberFormatException e) {
                            System.out.println("Valor inválido: " + amountInput);
                            break;
                        }

                        double result = service.convert(amount, rates.get(target));
                        System.out.printf("%.2f %s = %.2f %s%n",
                                amount, base.toUpperCase(), result, target);

                    }
                    case 0 -> {
                        System.out.println("Encerrando.");
                        return;
                    }
                    default -> System.out.println("Opção inválida.");
                }
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Erro na API: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Entrada numérica inválida.");
        }
    }
}