package AVALIAÇAO01;

public class ATIVIDADE01 {
    public static void main(String[] args) {
        System.out.println("Essa é a Atividade01");

        System.out.println("______________________________________________________________");

        // Informe as 8 notas da aluna Ana

        double nota1 = 7.0;
        double nota2 = 5.0;
        double nota3 = 8.0;
        double nota4 = 6.0;
        double nota5 = 7.0;
        double nota6 = 9.0;
        double nota7 = 9.0;
        double nota8 = 9.0;

        double resultadomediaBimestre1 = (nota1 + nota2) / 2;
        double resultadomediaBimestre2 = (nota3 + nota4) / 2;
        double resultadoSemestre1 = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("1ºBimestre: " + resultadomediaBimestre1);
        System.out.println("2°Bimestre: " + resultadomediaBimestre2);
        System.out.println("1°Semestre: " + resultadoSemestre1);

        System.out.println("______________________________________________________________________");


        double resultadomediaBimestre3 = (nota5 + nota6) / 2;
        double resultadomediaBimestre4 = (nota7 + nota8) / 2;
        double resultadomediaSemestre2 = (nota5 + nota6 + nota7 + nota8) / 4;

        System.out.println("3ºBimestre: " + resultadomediaBimestre3);
        System.out.println("4ºBimestre: " + resultadomediaBimestre4);
        System.out.println("2°Semestre: " + resultadomediaSemestre2);

        System.out.println("_________________________________________________________________________");


        double mediaFinal = (nota1 + nota2 + nota3 + nota4 + nota5 + nota6 + nota7 + nota8) / 8;

        System.out.println("Media Final:" + mediaFinal);


    }
}



