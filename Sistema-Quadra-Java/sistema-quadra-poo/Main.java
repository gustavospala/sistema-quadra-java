
public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Gustavo", "99999999");
        Horario horario = new Horario("18:00", 100);

        if(!horario.isOcupado()) {
            Aluguel aluguel = new Aluguel(cliente, horario);
            horario.ocupar();
            System.out.println("Aluguel realizado valor: " + aluguel.getValor());
        }
    }
}
