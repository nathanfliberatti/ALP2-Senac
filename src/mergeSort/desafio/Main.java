package mergeSort.desafio;

public class Main {

    public static void main(String[] args) {
        Candidato[] candidatos = {
                new Candidato("Alice", 50, 42),
                new Candidato("Bruno", 70, 20),
                new Candidato("Carla", 30, 60),
                new Candidato("Diego", 55, 10)
        };

        Eleicao eleicao = new Eleicao();

        System.out.println("=== Ordenando por votos para SÍNDICO ===");
        eleicao.mergeSortCandidatos(candidatos, candidatos.length, true);
        printArray(candidatos);

        System.out.println("\n=== Ordenando por votos para SUBSÍNDICO ===");
        eleicao.mergeSortCandidatos(candidatos, candidatos.length, false);
        printArray(candidatos);

    }

    private static void printArray(Candidato[] candidatos) {
        for(Candidato c : candidatos) {
            System.out.println(c);
        }
    }

}
