
public class Aluguel {
    private Cliente cliente;
    private Horario horario;

    public Aluguel(Cliente cliente, Horario horario) {
        this.cliente = cliente;
        this.horario = horario;
    }

    public double getValor() {
        return horario.getValor();
    }
}
