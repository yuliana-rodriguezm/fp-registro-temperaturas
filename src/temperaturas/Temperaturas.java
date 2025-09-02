package temperaturas;
public class Temperaturas {
    public static void main(String[] args) {
    //Definir cuidades
    String[] ciudades = {"Santo Domingo", "Cuenca"};
    
    //Definir los dias de la semana de lunes a domingo
    String[] DiasSemana = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
    
    //Definir el numero de semanas que se tomaran en cuenta
    int NumeroSemanas = 3;
    
    //Matriz 3D: [ciudad][DíasSemana][NúmeroSemanas]
    double [][][] temperaturas = new double[ciudades.length][DiasSemana.length][NumeroSemanas];
    
    //Asignar valores
    for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < NumeroSemanas; s++) {
                for (int d = 0; d < DiasSemana.length; d++) {
                    //Aignamos temperaturas random 
                    temperaturas[c][d][s] = 15 + Math.random() * 25;
                }
            }
        }
    //Promedio de temperaturas
    for (int c = 0; c< ciudades.length; c++){
        System.out.println("Cuidad: " + ciudades[c]);
        for (int s = 0; s < NumeroSemanas; s++){
            double suma = 0; 
            for (int d = 0; d< DiasSemana.length; d++){
                suma += temperaturas [c][d][s];
            }
            double promedio = suma / DiasSemana.length;
            System.out.printf("Semana %d → Promedio: %.2f °C%n", (s + 1), promedio);
        }
        System.out.println();
       }
    }
}
            
  
