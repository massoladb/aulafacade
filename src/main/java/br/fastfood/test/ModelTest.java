package br.fastfood.test;

import br.fastfood.model.Bebida;
import br.fastfood.model.Burger;
import br.fastfood.model.Combo;
import br.fastfood.model.Sobremesa;

public class ModelTest {

    private static int testesFalhos = 0;

    public static void main(String[] args) {
        System.out.println("--- EXECUTANDO TESTES DO MODELO ---");
        
        runTestCriacaoItens();
        runTestComboPrecoTotal();

        System.out.println("-----------------------------------");
        if (testesFalhos == 0) {
            System.out.println(">>> MODELO: Todos os testes passaram!");
        } else {
            System.out.println(">>> MODELO: Falharam " + testesFalhos + " testes.");
        }
    }

    public static void runTestCriacaoItens() {
        System.out.println("\n[Teste: Criação de Itens]");
        
        Burger burger = new Burger("Test Burger", 10.50);
        assertEquals("Test Burger", burger.getNome(), "Nome do Burger");
        assertEquals(10.50, burger.getPreco(), "Preço do Burger");

        Bebida bebida = new Bebida("Test Bebida", 5.00);
        assertEquals("Test Bebida", bebida.getNome(), "Nome da Bebida");
        assertEquals(5.00, bebida.getPreco(), "Preço da Bebida");

        Sobremesa sobremesa = new Sobremesa("Test Sobremesa", 3.25);
        assertEquals("Test Sobremesa", sobremesa.getNome(), "Nome da Sobremesa");
        assertEquals(3.25, sobremesa.getPreco(), "Preço da Sobremesa");
    }

    public static void runTestComboPrecoTotal() {
        System.out.println("\n[Teste: Preço Total do Combo]");
        
        Burger burger = new Burger("Burger", 10.00);
        Bebida bebida = new Bebida("Bebida", 5.00);
        Sobremesa sobremesa = new Sobremesa("Sobremesa", 3.00);
        
        Combo combo = new Combo(burger, bebida, sobremesa);
        
        assertEquals(18.00, combo.getPrecoTotal(), "Soma do Preço Total do Combo");
    }

    private static void assertEquals(Object esperado, Object atual, String nomeTeste) {
        if (!esperado.equals(atual)) {
            System.out.printf("[FALHA] %s: Esperado '%s', mas foi '%s'\n", nomeTeste, esperado, atual);
            testesFalhos++;
        } else {
            System.out.printf("[SUCESSO] %s: OK\n", nomeTeste);
        }
    }
}