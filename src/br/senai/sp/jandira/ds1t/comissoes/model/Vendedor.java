package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeVendedor;
    double totalVendas;
    double percentualComissao;
    double valorComissao;


    public void coletarDados(){
        Scanner leitor = new Scanner(System.in);
        calcularComissao();

        // Obtendo os dados dos vendedores
        System.out.println("**CALCULADORA DE COMISSÕES**");
        System.out.println("-------------------------------");
        System.out.print("Nome do vendedor: ");
        nomeVendedor = leitor.nextLine();

        // Obtendo o total de vendas do vendedor
        System.out.print("Total de vendas do(a) " + nomeVendedor + ":");
        totalVendas = leitor.nextDouble();

        calcularComissao();

    }
        public void calcularComissao(){
            if (totalVendas < 20000){
                percentualComissao = 5;
            } else {
                percentualComissao = 10;
            }
            valorComissao = totalVendas * percentualComissao / 100;
            exibirDados();

        }

        public void exibirDados(){
            System.out.println("-------------------------");
            System.out.println("NOME DO VENDEDOR" + nomeVendedor);
            System.out.println("TOTAL DE VENDAS: R$" + totalVendas);
            System.out.println("PERCENTUAL DE COMISSÃO: R$" + valorComissao);
            System.out.println("--------------------------");


        }
}
