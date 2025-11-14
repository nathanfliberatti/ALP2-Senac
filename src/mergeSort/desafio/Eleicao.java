package mergeSort.desafio;

public class Eleicao {

    public void mergeSortCandidatos(Candidato [] candidatos, int n, boolean ordenarPorSindico) {
        if (n < 2) {
            return;
        }

        int mid = n/2;
        Candidato[] l = new Candidato[mid];
        Candidato[] r = new Candidato[n - mid];

        for(int i = 0; i < mid; i++) {
            l[i] = candidatos[i];
        }

        for(int i = mid; i < n; i++) {
            r[i - mid] = candidatos[i];
        }

        mergeSortCandidatos(l, mid, ordenarPorSindico);
        mergeSortCandidatos(r, n - mid, ordenarPorSindico);

        merge(candidatos, l, r, mid, n - mid, ordenarPorSindico);
    }

    public void merge(Candidato[] candidatos, Candidato[] l, Candidato[] r,
                      int leftSize, int rightSize, boolean ordenarPorSindico) {

        int i = 0;
        int j = 0;
        int k = 0;

        while(i < leftSize && j < rightSize) {
            int leftVotes = ordenarPorSindico ? l[i].getVotosSindico() :
                                                l[i].getVotosSubsindico();

            int rightVotes = ordenarPorSindico ? r[j].getVotosSindico() :
                                                 r[j].getVotosSubsindico();

            if (leftVotes >= rightVotes) {
                candidatos[k++] = l[i++];
            } else {
                candidatos[k++] = r[j++];
            }
        }

        while(i < leftSize) {
            candidatos[k++] = l[i++];
        }

        while(j < rightSize) {
            candidatos[k++] = r[j++];
        }
    }

}
