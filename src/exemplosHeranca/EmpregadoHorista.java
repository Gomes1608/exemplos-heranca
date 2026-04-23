package exemplosHeranca;

public class EmpregadoHorista extends Empregado{
    int totalDeHoras;
    double valorDaHora;

    public EmpregadoHorista(long matricula, String nome, int totalDeHoras, double valorDaHora) {
        super(matricula, nome);
        this.totalDeHoras = totalDeHoras;
        this.valorDaHora = valorDaHora;
    }

    public double calcularSalario(){
        return totalDeHoras*valorDaHora;
    }
}
