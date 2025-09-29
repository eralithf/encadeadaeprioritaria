import java.util.LinkedList;
import java.util.List;

public class FilaDePrioridade {
    private List<Paciente> fila = new LinkedList<>();


    private int getPrioridade(Paciente p) {
        if (p.isUrgente()) return 3;
        if (p.getIdade() > 60) return 2;
        return 1;
    }

    public void enqueue(Paciente novoPaciente) {
        int prioridadeNovo = getPrioridade(novoPaciente);
        int pos = 0;
        for (Paciente pNaLista : fila) {
            if (getPrioridade(pNaLista) < prioridadeNovo) {
                break;
            }
            pos++;
        }
        fila.add(pos, novoPaciente);
        System.out.println(novoPaciente.getNome() + " (Prioridade " + prioridadeNovo + ") entrou na fila.");
    }

    public Paciente dequeue() {
        if (fila.isEmpty()) {
            System.out.println("Erro: A fila está vazia.");
            return null;
        }
        return fila.remove(0);
    }

    public void exibirFila() {
        System.out.println("--- Estado Atual da Fila de Prioridade ---");
        if(fila.isEmpty()) System.out.println(" (Fila Vazia)");
        for (int i = 0; i < fila.size(); i++) {
            System.out.println((i + 1) + "º: " + fila.get(i));
        }
        System.out.println("----------------------------------------");
    }
}