package br.fastfood.facade;

import br.fastfood.model.Bebida;
import br.fastfood.model.Burger;
import br.fastfood.model.Combo;
import br.fastfood.model.ItemCombo;
import br.fastfood.model.Sobremesa;

public class ComboFacade {
    
    private Combo combo;

    public void criarCombo(int codigo) {
        ItemCombo burger;
        ItemCombo bebida;
        ItemCombo sobremesa;

        switch (codigo) {
            case 1 -> {
                System.out.println("Criando Combo Master...");
                burger = new Burger("Big Cheddar", 18.00); 
                bebida = new Bebida("Coca-Cola", 10.00);
                sobremesa = new Sobremesa("Sundae", 7.90);
            }
            
            case 2 -> {
                System.out.println("Criando Super Combo...");
                burger = new Burger("Mega Bacon", 17.00);
                bebida = new Bebida("Guaraná", 9.00);
                sobremesa = new Sobremesa("Torta de Maçã", 6.50);
            }

            case 3 -> {
                System.out.println("Criando Combo Kids...");
                burger = new Burger("Mini Burger", 10.00);
                bebida = new Bebida("Suco Laranja", 7.00);
                sobremesa = new Sobremesa("Sorvete", 5.90);
            }

            default -> {
                System.out.println("Código de combo inválido.");
                this.combo = null;
                return;
            }
        }
        
        this.combo = new Combo(burger, bebida, sobremesa);
    }

    private void exibirItem(ItemCombo item, String tipo) {
        System.out.printf("  > %s: %s (R$ %.2f)\n", 
            tipo, 
            item.getNome(), 
            item.getPreco());
    }

    public void exibirItens() {
        if (this.combo != null) {
            System.out.println("Itens do Combo:");
            exibirItem(this.combo.getBurger(), "Burger");
            exibirItem(this.combo.getBebida(), "Bebida");
            exibirItem(this.combo.getSobremesa(), "Sobremesa");
        } else {
            System.out.println("Nenhum combo foi criado ou o código era inválido.");
        }
    }

    public double getPrecoTotal() {
        if (this.combo != null) {
            return this.combo.getPrecoTotal();
        }
        return 0;
    }

    public Combo getCombo() {
        return this.combo;
    }
}