package org.example;

import org.example.DAO.*;
import org.example.MODEL.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;
        System.out.println("1 - Cadastrar Setor; ");
        System.out.println("2 - Cadastrar Máquina; ");
        System.out.println("3 - Cadastrar Produto; ");
        System.out.println("4 - Cadastrar Matéria-Prima; ");
        System.out.println("5 - Criar Ordem de Produção; ");
        System.out.println("6 - Executar Produção; ");
        System.out.println("7 - Consultar Ordens e Estoque; ");
        System.out.println("0 - SAIR; ");
        int opcao = SC.nextInt();
        SC.nextLine();


        switch (opcao) {
            case 1: {
                cadastrarSetor();
                break;
            }
            case 2: {
                cadastrarMaquina();
                break;
            }
            case 3: {
                cadastrarProduto();
                break;
            }
            case 4: {
                cadastrarMateriaPrima();
                break;
            }
            case 5: {
                criarOrdemProducao();
                break;
            }
            case 6: {
                executarProducao();
                break;
            }
            case 7: {
                //consultarOrdemEstoque();
                break;
            }
        }
        if (!sair) {
            inicio();
        }
    }

    private static void executarProducao() {
        var ordemDAO = new OrdemProducaoDAO();
        List<Integer> opcoes = new ArrayList<>();
        List<OrdemProducao> ordens = ordemDAO.listarOrdensProducoesPendentes();

        for (OrdemProducao ordem : ordens) {
            System.out.println("\n------ORDENS------");
            System.out.println("ID ORDEM: " + ordem.getId());
            System.out.println("ID MAQUINA: " + ordem.getIdMaquina());
            System.out.println("ID SETOR: " + ordem.getStatus());
            System.out.println("DATA SOLICITACAO: " + ordem.getDataSolicitacao());
            System.out.println("STATUS: " + ordem.getStatus());
            System.out.println("--------------------\n");

            opcoes.add(ordem.getId());
        }

        System.out.println("Digite o id a ordem para selecionar");
        int idOrde = SC.nextInt();
        SC.nextLine();

        if(opcoes.contains(idOrde)){

            boolean sair = false;

            while(!sair){
                var materiaprimadao = new MateriaPrimaDAO();
                    List<Integer> materiaprima = new ArrayList<>();
                    List<MateriaPrima>
            }

        }
    }

    private static void criarOrdemProducao() {

        List<Integer> opcoes = new ArrayList<>();
        var produtoDAO = new ProdutoDAO();
        List<Produto> produto = produtoDAO.listarProdutos();


        for (Produto produtos : produto) {
            System.out.println("--------- PRODUTOS ---------");
            System.out.println("ID: " + produtos.getId());
            System.out.println("Nome Produto: " + produtos.getNome());
            System.out.println("Categoria: " + produtos.getCategoria());
            System.out.println("--------------------------------------------");

            opcoes.add(produtos.getId());
        }

        System.out.println("Digite o ID do produto que deseja: ");
        int idProduto = SC.nextInt();
        SC.nextLine();


        if (opcoes.contains(idProduto)) {

            List<Integer> opcoesMaquinas = new ArrayList<>();
            var maquinaDAO = new MaquinaDAO();
            List<Maquinas> maquinas = maquinaDAO.listarMaquinasOperacionais();


            for (Maquinas maquina : maquinas) {
                System.out.println("--------- MAQUINAS ---------");
                System.out.println("ID: " + maquina.getId());
                System.out.println("Nome Máquina: " + maquina.getNome());
                System.out.println("ID Setor: " + maquina.getIdSetor());
                System.out.println("Status: " + maquina.getStatus());
                System.out.println("--------------------------------------------");

                opcoesMaquinas.add(maquina.getId());
            }

            System.out.println("Digite o ID da máquina: ");
            int idMaquina = SC.nextInt();
            SC.nextLine();


            if (opcoesMaquinas.contains(idMaquina)) {
                System.out.println("Informe a quantidade a ser produzida: ");
                double quatPro = SC.nextDouble();
                SC.nextLine();
                var ordemdao = new OrdemProducaoDAO();
                var ordem = new OrdemProducao(idProduto, idMaquina, quatPro, LocalDate.now(),"PENDENTE");

                try {

                    ordemdao.inserirOrdemProducao(ordem);
                    maquinaDAO.atualizarStatus(idMaquina, "EM_PRODUCAO");
                    System.out.println("Ordem de produção criada com sucesso!");
                } catch (RuntimeException e) {
                    e.printStackTrace();
                    System.out.println("Erro ao criar a ordem de produção.");
                }
            } else {
                System.out.println("ID de máquina inválido. Tente novamente.");
                criarOrdemProducao();
            }

        } else {
            System.out.println("ID de produto inválido. Tente novamente.");
            criarOrdemProducao();
        }
    }

    private static void cadastrarMateriaPrima() {
        System.out.println("Digite o nome da materia prima: ");
        String nome = SC.nextLine();
        System.out.println("Digite a quantidade em estoque: ");
        double quantidade = SC.nextDouble();
        SC.nextLine();

        if (!nome.isEmpty() && quantidade >= 0) {
            var materiaprima = new MateriaPrima(nome, quantidade);
            var dao = new MateriaPrimaDAO();

            boolean materiaprimaExiste = dao.buscarMateriaPrima(materiaprima);

            if (!materiaprimaExiste) {
               dao.inserirMateriaPrima(materiaprima);
            }else{
                System.out.println("Materia prima ja existe");
            }
        } else {
            System.out.println("Digite dados validos!!");
        }
    }

    private static void cadastrarSetor() {

        System.out.println("Digite o nome do Setor: ");
        String nomeSetor = SC.nextLine();

        if (!nomeSetor.isEmpty()) {
            var Setores = new Setores(nomeSetor);
            var SetoresDAO = new SetoresDAO();

            boolean setorExiste = SetoresDAO.buscarSetores(Setores);

            if (!setorExiste) {
                SetoresDAO.inserirSetores(Setores);
            } else {
                System.out.println("Setor ja existe");
            }
        } else {
            System.out.println("Insira dados validos!!");
        }
    }

    private static void cadastrarProduto() {
        System.out.println("Digite o nome do produto ");
        String nomeProduto = SC.nextLine();
        System.out.println("Digite o nome da categoria ");
        String categoria = SC.nextLine();
        SC.nextLine();

        if (!nomeProduto.isEmpty() && !categoria.isEmpty()) {
            var produto = new Produto(nomeProduto, categoria);
            var dao = new ProdutoDAO();

            boolean produtoExiste = dao.buscarProduto(produto);

            if (!produtoExiste) {
                dao.inserirProduto(produto);
            }else {
                System.out.println("Produto ja existente");
            }
        } else {
            System.out.println("Insira dados validos!!");
        }
    }

    private static void cadastrarMaquina() {

        System.out.println("Digite o nome da Máquina: ");
        String nomeMaquina = SC.nextLine();

        if (!nomeMaquina.isEmpty()) {
            List<Integer> opcoesSetor = new ArrayList<>();
            SetoresDAO setorDAO = new SetoresDAO();

            List<Setores> setores = setorDAO.listarSetores();

            for (Setores setor : setores) {
                System.out.println("\n-----SETORES-----");
                System.out.println("NOME SETOR: " + setor.getNome());
                System.out.println("ID SETOR: " + setor .getId());

                opcoesSetor.add(setor.getId());
            }


            System.out.println("---------------------------");
            System.out.println("Digite o ID do Setor: ");
            int idSetor = SC.nextInt();
            SC.nextLine();

            if (opcoesSetor.contains(idSetor)) {
                var maquina = new Maquinas(nomeMaquina, idSetor, "OPERACIONAL");

                MaquinaDAO dao = new MaquinaDAO();
                boolean maquinaExiste = dao.buscarMaquina(maquina);

                if (!maquinaExiste) {
                    dao.inserirMaquina(maquina);
                } else {
                    System.out.println("Máquina ja cadastrada!");
                }
            } else {
                System.out.println("Máquina e Setor não informado");
            }
        }
    }
}
