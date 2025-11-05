package carro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    static List<CadastrarCarro> carros = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        popularLista();
        mostrarMenu();
    }

    public static void popularLista() {
        carros.add(new CadastrarCarro("Corsa", 1, "Branco"));
        carros.add(new CadastrarCarro("Cruze", 2, "Preto"));
        carros.add(new CadastrarCarro("Sorento", 3, "Cinza"));
    }

    public static void mostrarMenu() {
        System.out.println("Garagem de Carros ");
        System.out.println("1  Listar Carros");
        System.out.println("2  Cadastrar Novo Carro");
        System.out.println("3 Remover Carro");
        System.out.println("4  Filtrar Cor");
        System.out.println("5  Filtrar Modelo");
        System.out.println("0  Sair");
        System.out.print("Escolha: ");
        int resposta = scan.nextInt();
        scan.nextLine();

        switch (resposta) {
            case 1:
                ListarCarros();
                break;
            case 2:
                CadastrarNovoCarro();
                break;
            case 3:
                RemoverCarros();
                break;
            case 4:
                FiltrarCor();
                break;
            case 5:
                FiltrarModelo();
                break;
            case 0:
                System.out.println("Saindo");
                break;
            default:
                System.out.println("Opção inválida");
                mostrarMenu();
                break;
        }
    }

    public static void ListarCarros() {
        if (carros.isEmpty()) {
            System.out.println("Carro não cadastrado.");
        } else {
            for (CadastrarCarro carro : carros) {
                System.out.println("Vaga: " + carro.getVaga() +
                        " | Modelo: " + carro.getNome() +
                        " | Cor: " + carro.getCor());
            }
        }
        mostrarMenu();
    }

    public static void CadastrarNovoCarro() {
        CadastrarCarro carro = new CadastrarCarro();

        System.out.println("Nome do carro:");
        carro.setNome(scan.nextLine());

        System.out.println("Número da vaga:");
        carro.setVaga(scan.nextInt());
        scan.nextLine();

        if (verificaVaga(carro.getVaga())) {
            System.out.println("Vaga está sendo ocupada");
            mostrarMenu();
            return;
        }

        System.out.println("Cor do carro:");
        carro.setCor(scan.nextLine());

        carros.add(carro);
        System.out.println("Carro cadastrado");
        mostrarMenu();
    }

    public static boolean verificaVaga(int vaga) {
        for (CadastrarCarro c : carros) {
            if (c.getVaga() == vaga) {
                return true;
            }
        }
        return false;
    }

    public static void RemoverCarros() {
        System.out.println("Digite a vaga do carro para remover (ou 0 para voltar):");
        int vaga = scan.nextInt();
        scan.nextLine();

        if (vaga == 0) {
            mostrarMenu();
            return;
        }

        boolean removido = carros.removeIf(c -> c.getVaga() == vaga);

        System.out.println(removido ? "Carro removido" : "Nenhum carro encontrado nessa vaga.");

        mostrarMenu();
    }

    public static void FiltrarCor() {
        System.out.println("Digite a cor para filtrar:");
        String cor = scan.nextLine();

        boolean achou = false;
        for (CadastrarCarro carro : carros) {
            if (carro.getCor().equalsIgnoreCase(cor)) {
                System.out.println("Modelo: " + carro.getNome() + " | Cor: " +
                        carro.getCor() + " | Vaga: " + carro.getVaga());
                achou = true;
            }
        }

        if (!achou) System.out.println("Nenhum carro encontrado com essa cor.");

        mostrarMenu();
    }

    public static void FiltrarModelo() {
        System.out.println("Digite o modelo para filtrar:");
        String nome = scan.nextLine().toLowerCase();

        boolean achou = false;
        for (CadastrarCarro carro : carros) {
            if (carro.getNome().toLowerCase().contains(nome)) {
                System.out.println("Modelo: " + carro.getNome() + " | Cor: " +
                        carro.getCor() + " | Vaga: " + carro.getVaga());
                achou = true;
            }
        }

        if (!achou) System.out.println("Nenhum carro encontrado com esse modelo.");

        mostrarMenu();
    }

}
