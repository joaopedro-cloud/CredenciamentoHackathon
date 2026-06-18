package atividadefillebuffered2.CredenciamentodeHackathon.application;

import atividadefillebuffered2.CredenciamentodeHackathon.entities.Desenvolvedor;
import atividadefillebuffered2.CredenciamentodeHackathon.entities.Designer;
import atividadefillebuffered2.CredenciamentodeHackathon.entities.Participante;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaCredenciamentoHackathon {

    public static void main(String[] args) {

        String arquivoEntrada = "inscricoes_brutas.txt";
        String arquivoAprovados = "aprovados_hackathon.txt";
        String arquivoPendencias = "pendencias_inscricao.txt";


        criarArquivoEntrada(arquivoEntrada);

        List<Participante> participantesAprovados = new ArrayList<>();
        List<String> linhasPendentes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivoEntrada))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numeroLinha++;
                String linhaOriginal = linha;

                try {
                    Participante participante = processarLinha(linha);
                    if (participante != null) {
                        participantesAprovados.add(participante);
                    } else {
                        linhasPendentes.add("Linha " + numeroLinha + ": " + linhaOriginal +
                                " - Motivo: Não foi possível identificar o tipo de participante");
                    }
                } catch (IllegalArgumentException e) {
                    // Erro de validação de idade ou matrícula
                    linhasPendentes.add("Linha " + numeroLinha + ": " + linhaOriginal +
                            " - Motivo: " + e.getMessage());
                } catch (Exception e) {
                    // Outros erros (split, formato inválido, etc.)
                    linhasPendentes.add("Linha " + numeroLinha + ": " + linhaOriginal +
                            " - Motivo: Erro no formato da linha - " + e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Erro: Arquivo de entrada não encontrado: " + arquivoEntrada);
            System.out.println("Certifique-se de que o arquivo está no diretório correto.");
            return;
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            return;
        }


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoAprovados))) {
            writer.write("=== PARTICIPANTES APROVADOS PARA O HACKATHON ===\n\n");
            writer.write("Total de participantes aprovados: " + participantesAprovados.size() + "\n\n");

            if (participantesAprovados.isEmpty()) {
                writer.write("Nenhum participante foi aprovado.");
            } else {
                for (Participante p : participantesAprovados) {
                    writer.write(p.toString());
                    writer.newLine();
                }
            }

            System.out.println("Arquivo de aprovados gerado com sucesso: " + arquivoAprovados);

        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo de aprovados: " + e.getMessage());
        }

        // Escrever arquivo de pendências
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoPendencias))) {
            writer.write("=== PENDÊNCIAS DE INSCRIÇÃO ===\n\n");
            writer.write("Total de pendências: " + linhasPendentes.size() + "\n\n");

            if (linhasPendentes.isEmpty()) {
                writer.write("Não houve pendências no processamento.");
            } else {
                for (String pendencia : linhasPendentes) {
                    writer.write(pendencia);
                    writer.newLine();
                }
            }

            System.out.println("Arquivo de pendências gerado com sucesso: " + arquivoPendencias);

        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo de pendências: " + e.getMessage());
        }


        System.out.println("\n=== RESUMO DO PROCESSAMENTO ===");
        System.out.println("Total de participantes processados: " + (participantesAprovados.size() + linhasPendentes.size()));
        System.out.println("Participantes aprovados: " + participantesAprovados.size());
        System.out.println("Pendências encontradas: " + linhasPendentes.size());
        System.out.println("\nArquivos gerados:");
        System.out.println("- " + arquivoAprovados);
        System.out.println("- " + arquivoPendencias);
    }


    private static void criarArquivoEntrada(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            System.out.println("Criando arquivo de entrada: " + nomeArquivo);

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
                String[] linhas = {
                        "DESENVOLVEDOR;João Silva;18;2024001;Java",
                        "DESIGNER;Maria Santos;19;2024002;Figma",
                        "DESENVOLVEDOR;Pedro Costa;15;2024003;Python",
                        "DESIGNER;Ana Oliveira;20;2024004;Photoshop",
                        "DESENVOLVEDOR;Lucas Ferreira;12;2024005;JavaScript",
                        "DESIGNER;Carlos Lima;22;2024006;Illustrator",
                        "DESENVOLVEDOR;Camila Rocha;17;2024007;Ruby",
                        "DESIGNER;Mariana Torres;16;2024008;Sketch",
                        "DESENVOLVEDOR;Rafael Almeida;19;2024009;C#",
                        "DESIGNER;Julia Pereira;21;2024010;Adobe XD",
                        "DESENVOLVEDOR;Felipe Santos;14;2024011;TypeScript",
                        "DESIGNER;Fernanda Souza;18;2024012;Procreate",
                        "DESENVOLVEDOR;Gustavo Lima;25;2024013;PHP",
                        "DESIGNER;Patrícia Gomes;13;2024014;Affinity Designer",
                        "DESENVOLVEDOR;Roberto Silva;20;2024015;Go",
                        "DESIGNER;Sandra Costa;17;2024016;Corel Draw",
                        "DESENVOLVEDOR;Marcelo Silva;16;2024017;Rust",
                        "DESIGNER;Tatiana Oliveira;19;2024018;Inkscape",
                        "DESENVOLVEDOR;Bruno Santos;11;2024019;Swift",
                        "DESIGNER;Larissa Pereira;20;2024020;Canva",
                        "DESENVOLVEDOR;André Lima;18;2024021;Kotlin",
                        "DESIGNER;Vanessa Rodrigues;21;2024022;Figma",
                        "DESENVOLVEDOR;Anderson Silva;19;2024023;Dart",
                        "DESIGNER;Viviane Almeida;15;2024024;Illustrator",
                        "DESENVOLVEDOR;Rodrigo Costa;22;2024025;JavaScript",
                        "DESIGNER;Laura Santos;17;2024026;Photoshop",
                        "DESENVOLVEDOR;Paulo Oliveira;20;2024027;Python",
                        "DESIGNER;Renata Souza;18;2024028;Sketch",
                        "DESENVOLVEDOR;Roberta Lima;16;2024029;Java",
                        "DESIGNER;Fernando Rocha;14;2024030;Figma",
                        ";Dados;Faltando;16;2024031;Invalid",
                        "DESENVOLVEDOR;Nome;Idade;Matricula;LinguagemFaltante"
                };

                for (String linha : linhas) {
                    writer.write(linha);
                    writer.newLine();
                }

                System.out.println("Arquivo de entrada criado com sucesso!");

            } catch (IOException e) {
                System.out.println("Erro ao criar arquivo de entrada: " + e.getMessage());
            }
        } else {
            System.out.println("Arquivo de entrada encontrado: " + nomeArquivo);
        }
    }

    private static Participante processarLinha(String linha) {
        if (linha == null || linha.trim().isEmpty()) {
            throw new IllegalArgumentException("Linha vazia");
        }

        String[] partes = linha.split(";");

        if (partes.length < 4) {
            throw new IllegalArgumentException("Número insuficiente de colunas");
        }

        String tipo = partes[0].trim();


        if (tipo.isEmpty()) {
            throw new IllegalArgumentException("Tipo de participante não especificado");
        }

        String nome = partes[1].trim();

        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Nome não pode estar vazio");
        }

        int idade;
        try {
            idade = Integer.parseInt(partes[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Idade inválida: " + partes[2]);
        }

        String matricula = partes[3].trim();

        if (matricula.isEmpty()) {
            throw new IllegalArgumentException("Matrícula não pode estar vazia");
        }

        if (tipo.equalsIgnoreCase("DESENVOLVEDOR")) {
            if (partes.length < 5) {
                throw new IllegalArgumentException("Falta linguagem favorita para desenvolvedor");
            }
            String linguagemFavorita = partes[4].trim();
            if (linguagemFavorita.isEmpty()) {
                throw new IllegalArgumentException("Linguagem favorita não pode estar vazia");
            }
            return new Desenvolvedor(nome, idade, matricula, linguagemFavorita);

        } else if (tipo.equalsIgnoreCase("DESIGNER")) {
            if (partes.length < 5) {
                throw new IllegalArgumentException("Falta ferramenta visual para designer");
            }
            String ferramentaVisual = partes[4].trim();
            if (ferramentaVisual.isEmpty()) {
                throw new IllegalArgumentException("Ferramenta visual não pode estar vazia");
            }
            return new Designer(nome, idade, matricula, ferramentaVisual);

        } else {
            throw new IllegalArgumentException("Tipo de participante inválido: " + tipo);
        }
    }
}