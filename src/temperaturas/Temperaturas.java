package temperaturas;
public class Temperaturas {
    public static void main(String[] args) {
    //Definir cuidades
    String[] ciudades = {"Santo Domingo", "Cuenca"};
    
    //Definir los dias de la semana de lunes a domingo
    String[] DiasSemana = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
    
    //Definir el numero de semanas que se tomaran en cuenta
    int NumeroSemanas = 3;
    
    //Matriz 3D: [ciudad][día][semana]
    int [][][] temperaturas = {
        
        { // Santo Domingo
            {18, 13, 20},
            {23, 18, 16},      
            {24, 19, 20},
            {19, 23, 25},
            {14, 15, 22},
            {28, 25, 21},
            {17, 17, 24}
        },
        { // Cuenca
            {22, 15, 17},
            {14, 18, 16},
            {23, 21, 26},
            {18, 19, 20},
            {23, 22, 21},
            {13, 15, 19},
            {25, 26, 23}
        }
        };
    
    //Promedio de temperaturas
    for (int c = 0; c < ciudades.length; c++){
        System.out.println("Cuidad: " + ciudades[c]);
        for (int s = 0; s < NumeroSemanas; s++){
            int suma = 0; 
            for (int d = 0; d < DiasSemana.length; d++){
                suma += temperaturas [c][d][s];
            }
            double promedio = suma / DiasSemana.length;
            System.out.printf(" Semana %d = Promedio: %.2f °C%n", (s + 1), promedio);
        }
        System.out.println();
       }
    }
}

