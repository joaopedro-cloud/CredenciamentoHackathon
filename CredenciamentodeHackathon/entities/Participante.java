package atividadefillebuffered2.CredenciamentodeHackathon.entities;

public class Participante {
    private String nome;
    private int idade;
    private String matricula;

    public Participante(String nome, int idade, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        setIdade(idade);
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if (idade < 14 || idade > 21) {
            throw new IllegalArgumentException("Idade deve estar entre 14 e 21 anos. Idade informada: " + idade);
        }
        this.idade = idade;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("Matrícula não pode ser vazia.");
        }
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade + " | Matrícula: " + matricula;
    }
}