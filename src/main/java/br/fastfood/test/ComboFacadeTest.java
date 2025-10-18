package br.fastfood.test;

import br.fastfood.facade.ComboFacade;
import br.fastfood.model.Combo;

public class ComboFacadeTest {

    private static int testesFalhos = 0;
    private static ComboFacade facade;

    public static void main(String[] args) {
        System.out.println("--- EXECUTANDO TESTES DO FACADE ---");
        
        runTestCriarCombo1Master();
        runTestCriarCombo2Super();
        runTestCriarCombo3Kids();
        runTestCriarComboInvalido();

        System.out.println("-----------------------------------");
        if (testesFalhos == 0) {
            System.out.println(">>> FACADE: Todos os testes passaram!");
        } else {
            System.out.println(">>> FACADE: Falharam " + testesFalhos + " testes.");
        }
    }

    private static void setup() {
        facade = new ComboFacade();
    }

    public static void runTestCriarCombo1Master() {
        System.out.println("\n[Teste: Combo 1 Master]");
        setup();
        
        facade.criarCombo(1);
        Combo combo = facade.getCombo();
        
        assertNotNull(combo, "Combo 1 não deve ser nulo");
        if(combo != null) {
            assertEquals("Big Cheddar", combo.getBurger().getNome(), "Combo 1 - Burger");
            assertEquals("Coca-Cola", combo.getBebida().getNome(), "Combo 1 - Bebida");
            assertEquals("Sundae", combo.getSobremesa().getNome(), "Combo 1 - Sobremesa");
            assertEquals(35.90, facade.getPrecoTotal(), "Combo 1 - Preço Total");
        }
    }

    public static void runTestCriarCombo2Super() {
        System.out.println("\n[Teste: Combo 2 Super]");
        setup();
        
        facade.criarCombo(2);
        Combo combo = facade.getCombo();
        
        assertNotNull(combo, "Combo 2 não deve ser nulo");
        if(combo != null) {
            assertEquals("Mega Bacon", combo.getBurger().getNome(), "Combo 2 - Burger");
            assertEquals("Guaraná", combo.getBebida().getNome(), "Combo 2 - Bebida");
            assertEquals("Torta de Maçã", combo.getSobremesa().getNome(), "Combo 2 - Sobremesa");
            assertEquals(32.50, facade.getPrecoTotal(), "Combo 2 - Preço Total");
        }
    }

    public static void runTestCriarCombo3Kids() {
        System.out.println("\n[Teste: Combo 3 Kids]");
        setup();
        
        facade.criarCombo(3);
        Combo combo = facade.getCombo();
        
        assertNotNull(combo, "Combo 3 não deve ser nulo");
        if(combo != null) {
            assertEquals("Mini Burger", combo.getBurger().getNome(), "Combo 3 - Burger");
            assertEquals("Suco Laranja", combo.getBebida().getNome(), "Combo 3 - Bebida");
            assertEquals("Sorvete", combo.getSobremesa().getNome(), "Combo 3 - Sobremesa");
            assertEquals(22.90, facade.getPrecoTotal(), "Combo 3 - Preço Total");
        }
    }

    public static void runTestCriarComboInvalido() {
        System.out.println("\n[Teste: Combo Inválido]");
        setup();
        
        facade.criarCombo(99);
        
        assertNull(facade.getCombo(), "Combo Inválido deve ser nulo");
        assertEquals(0.0, facade.getPrecoTotal(), "Combo Inválido - Preço Total");
    }

    private static void assertEquals(Object esperado, Object atual, String nomeTeste) {
        if (!esperado.equals(atual)) {
            System.out.printf("[FALHA] %s: Esperado '%s', mas foi '%s'\n", nomeTeste, esperado, atual);
            testesFalhos++;
        } else {
            System.out.printf("[SUCESSO] %s: OK\n", nomeTeste);
        }
    }
    
    private static void assertNotNull(Object obj, String nomeTeste) {
        if (obj == null) {
            System.out.printf("[FALHA] %s: Objeto não deveria ser nulo\n", nomeTeste);
            testesFalhos++;
        } else {
            System.out.printf("[SUCESSO] %s: OK (não nulo)\n", nomeTeste);
        }
    }
    
    private static void assertNull(Object obj, String nomeTeste) {
        if (obj != null) {
            System.out.printf("[FALHA] %s: Objeto deveria ser nulo\n", nomeTeste);
            testesFalhos++;
        } else {
            System.out.printf("[SUCESSO] %s: OK (nulo)\n", nomeTeste);
        }
    }
}