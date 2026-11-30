package org.example;

import org.example.dao.*;
import org.example.model.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final AssinaturaDAO assinaturaDAO = new AssinaturaDAO();
    private static final PerfilDAO perfilDAO = new PerfilDAO();
    private static final FilmeDAO filmeDAO = new FilmeDAO();
    private static final AtorDAO atorDAO = new AtorDAO();
    private static final ElencoDAO elencoDAO = new ElencoDAO();
    private static final HistoricoAssistidoDAO historicoDAO = new HistoricoAssistidoDAO();
    private static final RelatorioJoinDAO joinDAO = new RelatorioJoinDAO();

    public static void main(String[] args) {
        while (true) {
            mostrarMenuPrincipal();
            String escolha = lerTexto("Escolha uma opção: ");

            if (escolha.equals("0")) {
                System.out.println("Encerrando o sistema Flixtel...");
                break;
            }

            switch (escolha) {
                case "1" -> menuUsuario();
                case "2" -> menuAssinaturas();
                case "3" -> menuPerfil();
                case "4" -> menuFilme();
                case "5" -> menuAtor();
                case "6" -> menuElenco();
                case "7" -> menuHistorico();
                case "8" -> menuJoins();
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n========== FLIXTEL - MENU PRINCIPAL ==========");
        System.out.println("1 - Gerenciar Usuários");
        System.out.println("2 - Gerenciar Assinaturas");
        System.out.println("3 - Gerenciar Perfis");
        System.out.println("4 - Gerenciar Filmes");
        System.out.println("5 - Gerenciar Atores");
        System.out.println("6 - Gerenciar Elenco");
        System.out.println("7 - Gerenciar Histórico Assistido");
        System.out.println("8 - Consultas com JOIN (1:1, 1:N e N:M)");
        System.out.println("0 - Sair");
        System.out.println("==============================================");
    }

    private static void mostrarSubMenuEntidade(String nomeEntidade, String filtroBusca, String campoUpdateFiltro, String campoUpdateSemFiltro) {
        System.out.println("\n--- Gerenciar " + nomeEntidade + " ---");
        System.out.println("1 - Inserir (INSERT)");
        System.out.println("2 - Busca Geral - Listar todos (SELECT)");
        System.out.println("3 - Busca por Filtro - " + filtroBusca + " (SELECT WHERE)");
        System.out.println("4 - Atualizar com Filtro - " + campoUpdateFiltro + " (UPDATE WHERE)");
        System.out.println("5 - Atualizar sem Filtro - " + campoUpdateSemFiltro + " (UPDATE GERAL)");
        System.out.println("6 - Remover com Filtro obrigatório por ID (DELETE WHERE)");
        System.out.println("0 - Voltar");
    }

    // ==================== 1. USUÁRIO ====================
    private static void menuUsuario() {
        while (true) {
            mostrarSubMenuEntidade("Usuário", "Por Nome", "E-mail por ID", "Senha de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    String nome = lerTexto("Nome completo: ");
                    String email = lerTexto("E-mail: ");
                    String senha = lerTexto("Senha (até 6 caracteres): ");
                    String data = lerTexto("Data de cadastro (AAAA-MM-DD): ");
                    if (usuarioDAO.inserirUsuario(new Usuario(nome, email, senha, data))) {
                        System.out.println("Usuário inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<Usuario> lista = usuarioDAO.listarUsuarios();
                    System.out.println("\nLista de Usuários:");
                    for (Usuario u : lista) {
                        System.out.println("[" + u.getIdUsuario() + "] " + u.getNomeCompleto() + " | " + u.getEmail() + " | Cadastro: " + u.getDataCadastro());
                    }
                }
                case "3" -> {
                    String nome = lerTexto("Digite o nome para buscar: ");
                    List<Usuario> lista = usuarioDAO.buscarPorNome(nome);
                    for (Usuario u : lista) {
                        System.out.println("[" + u.getIdUsuario() + "] " + u.getNomeCompleto() + " | " + u.getEmail() + " | Cadastro: " + u.getDataCadastro());
                    }
                }
                case "4" -> {
                    int id = lerInt("ID do usuário a atualizar: ");
                    String novoEmail = lerTexto("Novo e-mail: ");
                    if (usuarioDAO.atualizarEmailPorId(id, novoEmail)) {
                        System.out.println("E-mail atualizado com sucesso!");
                    } else {
                        System.out.println("Nenhum usuário encontrado com esse ID.");
                    }
                }
                case "5" -> {
                    String novaSenha = lerTexto("Nova senha padrão para TODOS os usuários (até 6 caracteres): ");
                    if (usuarioDAO.atualizarSenhaTodos(novaSenha)) {
                        System.out.println("Senha de todos os usuários atualizada!");
                    }
                }
                case "6" -> {
                    int id = lerInt("ID do usuário a remover (filtro obrigatório): ");
                    if (usuarioDAO.removerUsuario(id)) {
                        System.out.println("Usuário removido com sucesso!");
                    } else {
                        System.out.println("Nenhum usuário encontrado com esse ID.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 2. ASSINATURAS ====================
    private static void menuAssinaturas() {
        while (true) {
            mostrarSubMenuEntidade("Assinaturas", "Por Tipo de Plano", "Plano e Valor por ID", "Status ativo de todas");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    String plano = lerTexto("Tipo de plano (Básico / Padrão / Premium): ");
                    double valor = lerDouble("Valor da mensalidade: ");
                    String vencimento = lerTexto("Data de vencimento (AAAA-MM-DD): ");
                    boolean ativo = lerBoolean("Status ativo (true / false): ");
                    int idUsuario = lerInt("ID do usuário dono da assinatura: ");
                    if (assinaturaDAO.inserirAssinatura(new Assinatura(plano, valor, vencimento, ativo, idUsuario))) {
                        System.out.println("Assinatura inserida com sucesso!");
                    }
                }
                case "2" -> {
                    List<Assinatura> lista = assinaturaDAO.listarAssinaturas();
                    System.out.println("\nLista de Assinaturas:");
                    for (Assinatura a : lista) {
                        System.out.println("[" + a.getIdAssinatura() + "] Plano: " + a.getTipoPlano() + " | R$ " + a.getValorMensalidade() +
                                " | Venc: " + a.getDataVencimento() + " | Ativo: " + a.isStatusAtivo() + " | ID Usuário: " + a.getIdUsuarioAssinatura());
                    }
                }
                case "3" -> {
                    String plano = lerTexto("Tipo de plano para filtrar (Básico / Padrão / Premium): ");
                    List<Assinatura> lista = assinaturaDAO.buscarPorPlano(plano);
                    for (Assinatura a : lista) {
                        System.out.println("[" + a.getIdAssinatura() + "] Plano: " + a.getTipoPlano() + " | R$ " + a.getValorMensalidade() +
                                " | ID Usuário: " + a.getIdUsuarioAssinatura());
                    }
                }
                case "4" -> {
                    int id = lerInt("ID da assinatura a atualizar: ");
                    String novoPlano = lerTexto("Novo plano (Básico / Padrão / Premium): ");
                    double novoValor = lerDouble("Novo valor da mensalidade: ");
                    if (assinaturaDAO.atualizarPlanoPorId(id, novoPlano, novoValor)) {
                        System.out.println("Assinatura atualizada com sucesso!");
                    } else {
                        System.out.println("Nenhuma assinatura encontrada com esse ID.");
                    }
                }
                case "5" -> {
                    boolean novoStatus = lerBoolean("Novo status ativo para TODAS as assinaturas (true / false): ");
                    if (assinaturaDAO.atualizarStatusTodas(novoStatus)) {
                        System.out.println("Status de todas as assinaturas atualizado!");
                    }
                }
                case "6" -> {
                    int id = lerInt("ID da assinatura a remover (filtro obrigatório): ");
                    if (assinaturaDAO.removerAssinatura(id)) {
                        System.out.println("Assinatura removida com sucesso!");
                    } else {
                        System.out.println("Nenhuma assinatura encontrada com esse ID.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 3. PERFIL ====================
    private static void menuPerfil() {
        while (true) {
            mostrarSubMenuEntidade("Perfil", "Por Classificação de Idade", "Nome do Perfil por ID", "Classificação de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    int idUsuario = lerInt("ID do usuário dono do perfil: ");
                    String nome = lerTexto("Nome do perfil: ");
                    String classif = lerTexto("Classificação de idade (L, 10, 12, 14, 15, 16, 18): ");
                    if (perfilDAO.inserirPerfil(new Perfil(idUsuario, nome, classif))) {
                        System.out.println("Perfil inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<Perfil> lista = perfilDAO.listarPerfis();
                    System.out.println("\nLista de Perfis:");
                    for (Perfil p : lista) {
                        System.out.println("[" + p.getIdPerfil() + "] Nome: " + p.getNomePerfil() + " | Classificação: " + p.getClassificacaoIdade() + " | ID Usuário: " + p.getIdUsuario());
                    }
                }
                case "3" -> {
                    String classif = lerTexto("Classificação para filtrar (L, 10, 12, 14, 15, 16, 18): ");
                    List<Perfil> lista = perfilDAO.buscarPorClassificacao(classif);
                    for (Perfil p : lista) {
                        System.out.println("[" + p.getIdPerfil() + "] Nome: " + p.getNomePerfil() + " | Classificação: " + p.getClassificacaoIdade() + " | ID Usuário: " + p.getIdUsuario());
                    }
                }
                case "4" -> {
                    int id = lerInt("ID do perfil a atualizar: ");
                    String novoNome = lerTexto("Novo nome do perfil: ");
                    if (perfilDAO.atualizarNomePorId(id, novoNome)) {
                        System.out.println("Perfil atualizado com sucesso!");
                    } else {
                        System.out.println("Nenhum perfil encontrado com esse ID.");
                    }
                }
                case "5" -> {
                    String novaClassif = lerTexto("Nova classificação para TODOS os perfis (L, 10, 12, 14, 15, 16, 18): ");
                    if (perfilDAO.atualizarClassificacaoTodos(novaClassif)) {
                        System.out.println("Classificação de todos os perfis atualizada!");
                    }
                }
                case "6" -> {
                    int id = lerInt("ID do perfil a remover (filtro obrigatório): ");
                    if (perfilDAO.removerPerfil(id)) {
                        System.out.println("Perfil removido com sucesso!");
                    } else {
                        System.out.println("Nenhum perfil encontrado com esse ID.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 4. FILME ====================
    private static void menuFilme() {
        while (true) {
            mostrarSubMenuEntidade("Filme", "Por Classificação de Idade", "Duração por ID", "Classificação de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    String titulo = lerTexto("Título do filme: ");
                    int duracao = lerInt("Duração em minutos: ");
                    int ano = lerInt("Ano de lançamento (AAAA): ");
                    String sinopse = lerTexto("Sinopse: ");
                    String classif = lerTexto("Classificação de idade (L, 10, 12, 14, 15, 16, 18): ");
                    if (filmeDAO.inserirFilme(new Filme(titulo, duracao, ano, sinopse, classif))) {
                        System.out.println("Filme inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<Filme> lista = filmeDAO.listarFilmes();
                    System.out.println("\nLista de Filmes:");
                    for (Filme f : lista) {
                        System.out.println("[" + f.getIdFilme() + "] " + f.getTitulo() + " (" + f.getAnoLancamento() + ") - " +
                                f.getDuracaoMinutos() + " min | Classif: " + f.getClassificacaoIdade() + " | Sinopse: " + f.getSinopse());
                    }
                }
                case "3" -> {
                    String classif = lerTexto("Classificação para filtrar (L, 10, 12, 14, 15, 16, 18): ");
                    List<Filme> lista = filmeDAO.buscarPorClassificacao(classif);
                    for (Filme f : lista) {
                        System.out.println("[" + f.getIdFilme() + "] " + f.getTitulo() + " (" + f.getAnoLancamento() + ") - " + f.getDuracaoMinutos() + " min");
                    }
                }
                case "4" -> {
                    int id = lerInt("ID do filme a atualizar: ");
                    int novaDuracao = lerInt("Nova duração em minutos: ");
                    if (filmeDAO.atualizarDuracaoPorId(id, novaDuracao)) {
                        System.out.println("Filme atualizado com sucesso!");
                    } else {
                        System.out.println("Nenhum filme encontrado com esse ID.");
                    }
                }
                case "5" -> {
                    String novaClassif = lerTexto("Nova classificação para TODOS os filmes (L, 10, 12, 14, 15, 16, 18): ");
                    if (filmeDAO.atualizarClassificacaoTodos(novaClassif)) {
                        System.out.println("Classificação de todos os filmes atualizada!");
                    }
                }
                case "6" -> {
                    int id = lerInt("ID do filme a remover (filtro obrigatório): ");
                    if (filmeDAO.removerFilme(id)) {
                        System.out.println("Filme removido com sucesso!");
                    } else {
                        System.out.println("Nenhum filme encontrado com esse ID.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 5. ATOR ====================
    private static void menuAtor() {
        while (true) {
            mostrarSubMenuEntidade("Ator", "Por Nacionalidade", "Nome Artístico por ID", "Nacionalidade de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    String nome = lerTexto("Nome artístico: ");
                    String nac = lerTexto("Nacionalidade: ");
                    String dataNasc = lerTexto("Data de nascimento (AAAA-MM-DD): ");
                    if (atorDAO.inserirAtor(new Ator(nome, nac, dataNasc))) {
                        System.out.println("Ator inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<Ator> lista = atorDAO.listarAtores();
                    System.out.println("\nLista de Atores:");
                    for (Ator a : lista) {
                        System.out.println("[" + a.getIdAtor() + "] " + a.getNomeArtistico() + " | " + a.getNacionalidade() + " | Nasc: " + a.getDataNascimento());
                    }
                }
                case "3" -> {
                    String nac = lerTexto("Nacionalidade para filtrar: ");
                    List<Ator> lista = atorDAO.buscarPorNacionalidade(nac);
                    for (Ator a : lista) {
                        System.out.println("[" + a.getIdAtor() + "] " + a.getNomeArtistico() + " | " + a.getNacionalidade());
                    }
                }
                case "4" -> {
                    int id = lerInt("ID do ator a atualizar: ");
                    String novoNome = lerTexto("Novo nome artístico: ");
                    if (atorDAO.atualizarNomePorId(id, novoNome)) {
                        System.out.println("Ator atualizado com sucesso!");
                    } else {
                        System.out.println("Nenhum ator encontrado com esse ID.");
                    }
                }
                case "5" -> {
                    String novaNac = lerTexto("Nova nacionalidade para TODOS os atores: ");
                    if (atorDAO.atualizarNacionalidadeTodos(novaNac)) {
                        System.out.println("Nacionalidade de todos os atores atualizada!");
                    }
                }
                case "6" -> {
                    int id = lerInt("ID do ator a remover (filtro obrigatório): ");
                    if (atorDAO.removerAtor(id)) {
                        System.out.println("Ator removido com sucesso!");
                    } else {
                        System.out.println("Nenhum ator encontrado com esse ID.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 6. ELENCO ====================
    private static void menuElenco() {
        while (true) {
            mostrarSubMenuEntidade("Elenco", "Por ID do Filme", "Nome do Personagem por ID Ator e ID Filme", "Nome do Personagem de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    int idAtor = lerInt("ID do ator: ");
                    int idFilme = lerInt("ID do filme: ");
                    String personagem = lerTexto("Nome do personagem: ");
                    if (elencoDAO.inserirElenco(new Elenco(idAtor, idFilme, personagem))) {
                        System.out.println("Registro de elenco inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<Elenco> lista = elencoDAO.listarElenco();
                    System.out.println("\nLista de Elenco:");
                    for (Elenco e : lista) {
                        System.out.println("ID Filme: " + e.getElencoIdFilme() + " | ID Ator: " + e.getElencoIdAtor() + " | Personagem: " + e.getNomePersonagem());
                    }
                }
                case "3" -> {
                    int idFilme = lerInt("ID do filme para buscar elenco: ");
                    List<Elenco> lista = elencoDAO.buscarPorFilme(idFilme);
                    for (Elenco e : lista) {
                        System.out.println("ID Filme: " + e.getElencoIdFilme() + " | ID Ator: " + e.getElencoIdAtor() + " | Personagem: " + e.getNomePersonagem());
                    }
                }
                case "4" -> {
                    int idAtor = lerInt("ID do ator: ");
                    int idFilme = lerInt("ID do filme: ");
                    String novoPersonagem = lerTexto("Novo nome do personagem: ");
                    if (elencoDAO.atualizarPersonagemPorIds(idAtor, idFilme, novoPersonagem)) {
                        System.out.println("Personagem atualizado com sucesso!");
                    } else {
                        System.out.println("Registro não encontrado no elenco.");
                    }
                }
                case "5" -> {
                    String novoPersonagem = lerTexto("Novo nome de personagem para TODOS os registros do elenco: ");
                    if (elencoDAO.atualizarPersonagemTodos(novoPersonagem)) {
                        System.out.println("Todos os personagens foram atualizados!");
                    }
                }
                case "6" -> {
                    int idAtor = lerInt("ID do ator a remover do elenco (filtro obrigatório): ");
                    int idFilme = lerInt("ID do filme a remover do elenco (filtro obrigatório): ");
                    if (elencoDAO.removerElenco(idAtor, idFilme)) {
                        System.out.println("Registro removido do elenco com sucesso!");
                    } else {
                        System.out.println("Registro não encontrado.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 7. HISTÓRICO ASSISTIDO ====================
    private static void menuHistorico() {
        while (true) {
            mostrarSubMenuEntidade("Histórico Assistido", "Por ID do Perfil", "Data por ID Filme e ID Perfil", "Data de visualização de todos");
            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    int idFilme = lerInt("ID do filme assistido: ");
                    int idPerfil = lerInt("ID do perfil que assistiu: ");
                    String data = lerTexto("Data de visualização (AAAA-MM-DD): ");
                    if (historicoDAO.inserirHistorico(new HistoricoAssistido(idFilme, idPerfil, data))) {
                        System.out.println("Histórico inserido com sucesso!");
                    }
                }
                case "2" -> {
                    List<HistoricoAssistido> lista = historicoDAO.listarHistorico();
                    System.out.println("\nLista de Histórico Assistido:");
                    for (HistoricoAssistido h : lista) {
                        System.out.println("ID Perfil: " + h.getHaIdPerfil() + " | ID Filme: " + h.getHaIdFilme() + " | Data: " + h.getDataVisualizacao());
                    }
                }
                case "3" -> {
                    int idPerfil = lerInt("ID do perfil para filtrar histórico: ");
                    List<HistoricoAssistido> lista = historicoDAO.buscarPorPerfil(idPerfil);
                    for (HistoricoAssistido h : lista) {
                        System.out.println("ID Perfil: " + h.getHaIdPerfil() + " | ID Filme: " + h.getHaIdFilme() + " | Data: " + h.getDataVisualizacao());
                    }
                }
                case "4" -> {
                    int idFilme = lerInt("ID do filme: ");
                    int idPerfil = lerInt("ID do perfil: ");
                    String novaData = lerTexto("Nova data de visualização (AAAA-MM-DD): ");
                    if (historicoDAO.atualizarDataPorIds(idFilme, idPerfil, novaData)) {
                        System.out.println("Histórico atualizado com sucesso!");
                    } else {
                        System.out.println("Registro não encontrado no histórico.");
                    }
                }
                case "5" -> {
                    String novaData = lerTexto("Nova data de visualização para TODOS os registros (AAAA-MM-DD): ");
                    if (historicoDAO.atualizarDataTodos(novaData)) {
                        System.out.println("Todas as datas do histórico foram atualizadas!");
                    }
                }
                case "6" -> {
                    int idFilme = lerInt("ID do filme a remover do histórico (filtro obrigatório): ");
                    int idPerfil = lerInt("ID do perfil a remover do histórico (filtro obrigatório): ");
                    if (historicoDAO.removerHistorico(idFilme, idPerfil)) {
                        System.out.println("Registro removido do histórico com sucesso!");
                    } else {
                        System.out.println("Registro não encontrado.");
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== 8. CONSULTAS COM JOIN ====================
    private static void menuJoins() {
        while (true) {
            System.out.println("\n--- Consultas com JOIN (1:1, 1:N e N:M) ---");
            System.out.println("1 - JOIN 1:1 -> Usuários e suas Assinaturas");
            System.out.println("2 - JOIN 1:N -> Usuários e seus Perfis");
            System.out.println("3 - JOIN N:M -> Perfis e Filmes Assistidos (Histórico)");
            System.out.println("4 - JOIN N:M -> Filmes, Atores e Personagens (Elenco)");
            System.out.println("0 - Voltar");

            String op = lerTexto("Escolha uma opção: ");
            if (op.equals("0")) break;

            switch (op) {
                case "1" -> {
                    System.out.println("\n[JOIN 1:1 - Usuário + Assinaturas]");
                    for (String linha : joinDAO.consultarJoin1Para1()) {
                        System.out.println(linha);
                    }
                }
                case "2" -> {
                    System.out.println("\n[JOIN 1:N - Usuário + Perfil]");
                    for (String linha : joinDAO.consultarJoin1ParaN()) {
                        System.out.println(linha);
                    }
                }
                case "3" -> {
                    System.out.println("\n[JOIN N:M - Perfil + Historico_Assistido + Filme]");
                    for (String linha : joinDAO.consultarJoinNParaMHistorico()) {
                        System.out.println(linha);
                    }
                }
                case "4" -> {
                    System.out.println("\n[JOIN N:M - Filme + Elenco + Ator]");
                    for (String linha : joinDAO.consultarJoinNParaMElenco()) {
                        System.out.println(linha);
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ==================== MÉTODOS AUXILIARES DE LEITURA ====================
    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }

    private static boolean lerBoolean(String mensagem) {
        System.out.print(mensagem);
        String texto = scanner.nextLine().trim().toLowerCase();
        return texto.equals("true") || texto.equals("1") || texto.equals("s") || texto.equals("sim");
    }
}
