package mergeSort.desafio;

public class Candidato {

    private String nome;
    private int votosSindico;
    private int votosSubsindico;

    public Candidato(String nome, int votosSindico, int votosSubsindico) {
        this.nome = nome;
        this.votosSindico = votosSindico;
        this.votosSubsindico = votosSubsindico;
    }

    public String getNome() {
        return nome;
    }

    public int getVotosSindico() {
        return votosSindico;
    }

    public int getVotosSubsindico() {
        return votosSubsindico;
    }

    @Override
    public String toString() {
        return "Candidato{" +
                "nome='" + nome + '\'' +
                ", votosSindico=" + votosSindico +
                ", votosSubsindico=" + votosSubsindico +
                '}';
    }
}
