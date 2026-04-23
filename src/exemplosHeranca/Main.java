package exemplosHeranca;

public class Main {
    public static void main(String[] args) {
        Empregado [] empregados = new Empregado[4];
        empregados[0]= new EmpregadoComissionado(1234,"empregado 1",100,20);
        empregados[1] = new EmpregadoHorista(2345,"empregado 2",500,20);
        empregados[2]= new EmpregadoComissionado(3456,"empregado 3",100000,50);
        empregados[3] = new EmpregadoHorista(4567,"empregado 4",200,50);

        //for tradicional
        for (int i = 0; i < empregados.length; i++) {
            System.out.println(empregados[i].matricula);
            System.out.println(empregados[i].nome);
            System.out.println("----------");
        }

        //for generico
        for (Empregado e : empregados){
            System.out.println(e.matricula);
            System.out.println(e.nome);
            System.out.println(e.calcularSalario());
            System.out.println("----------");
        }




    }
}
