package br.fastfood.app;

import java.util.Scanner;

import br.fastfood.facade.ComboFacade;

public class Main {
    
    public static void main(String[] args) {
        ComboFacade facade = new ComboFacade(); 
        Scanner scanner = new Scanner(System.in);

        exibirCabecalho();
        
        while (true) {
            exibirMenu();
            int opcao;
            try {
                 opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Tente novamente.\n");
                continue;
            }
            
            if (opcao == 0) {
                System.out.println("Obrigado por pedir!");
                break;
            }
            
            facade.criarCombo(opcao);
            
            System.out.println("\n-------------------------------------");
            
            facade.exibirItens();
            
            if (facade.getPrecoTotal() > 0) {
                 System.out.printf("Total do Combo: R$ %.2f\n", facade.getPrecoTotal());
            }
           
            System.out.println("-------------------------------------\n");
        }
        
        scanner.close();
    }

    private static void exibirCabecalho() {
        System.out.println("=====================================");
        System.out.println("     BEM-VINDO AO FAST-FOOD FACADE   ");
        System.out.println("=====================================");
    }

    private static void exibirMenu() {
        System.out.println("Escolha seu combo (Padrão Facade):");
        System.out.println("1: Combo Master (Big Cheddar, Coca-Cola, Sundae) - R$ 35,90");
        System.out.println("2: Super Combo (Mega Bacon, Guaraná, Torta)     - R$ 32,50");
        System.out.println("3: Combo Kids (Mini Burger, Suco, Sorvete)      - R$ 22,90");
        System.out.println("0: Sair");
        System.out.print("Digite a opção: ");
    }
}