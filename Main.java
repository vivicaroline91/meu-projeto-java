public class Main {
    public static void main(String[] args) {
        Task task1 = new Task("Estudar Java", "Revisar conceitos básicos e POO");
        Task task2 = new Task("Fazer desafio DIO", "Criar projeto e enviar para GitHub");

        System.out.println(task1);
        System.out.println(task2);

        task1.markDone();

        System.out.println("Depois de marcar a primeira tarefa como feita:");
        System.out.println(task1);
    }
}