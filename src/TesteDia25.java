public class TesteDia25 {
    public static void main(String[] args) {
        FilaDePrioridade filaP = new FilaDePrioridade();

        System.out.println(">>> Simulação de Chegada de Pacientes <<<\n");
        
        filaP.enqueue(new Paciente("João", 30, false));   // Prioridade 1
        filaP.enqueue(new Paciente("Maria", 65, false));  // Prioridade 2 (Idosa)
        filaP.enqueue(new Paciente("Pedro", 40, true));   // Prioridade 3 (Urgente)
        filaP.enqueue(new Paciente("Ana", 25, false));    // Prioridade 1
        filaP.enqueue(new Paciente("Carlos", 70, true));  // Prioridade 3 (Urgente)
        filaP.enqueue(new Paciente("Sofia", 80, false));  // Prioridade 2 (Idosa)

        System.out.println("\n>>> Verificando a ordem da fila após as chegadas <<<\n");
        filaP.exibirFila();

        System.out.println("\n>>> Iniciando Atendimentos <<<\n");
        System.out.println("Atendido: " + filaP.dequeue().getNome()); // Deve ser Pedro ou Carlos
        System.out.println("Atendido: " + filaP.dequeue().getNome()); // Deve ser o outro urgente
        System.out.println("Atendido: " + filaP.dequeue().getNome()); // Deve ser Maria ou Sofia

        System.out.println("\n>>> Fila após os primeiros atendimentos <<<\n");
        filaP.exibirFila();
    }
}