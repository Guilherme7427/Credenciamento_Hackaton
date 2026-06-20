package Credenciamento_Hackaton.Participante;

public class Participante {
    private String nome;
    private int idade;
    private String matricula;

    public Participante(String nome, int idade, String matricula) {
        this.nome = nome;
        setIdade(idade);
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 14 || idade> 21) {
            throw new IllegalArgumentException("Idade invalida! O participante deve ter entre 14 e 21 anos de idade");
        }
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Nome: "+nome+ " | Idade: "+idade+ " | Matricula: "+matricula;
    }
}
