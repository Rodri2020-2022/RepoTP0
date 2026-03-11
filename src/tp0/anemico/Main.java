package tp0.anemico;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Tiempo tiempo = new Tiempo();

        //La logica de negocio opera desde el programa principal, pero antes hay que obtener el dato del tiempo

        //En estas lineas de código, se imprime en pantalla el tiempo obtenido en un formato de:
        // nombre del dia de la semana, numero del dia, el mes al que pertenece y el año, todo en una oracion
        System.out.println(
                tiempo.getTiempo().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
                        .withLocale(new Locale("es","ES")))
        );

        //Y aqui se imprime en pantalla el tiempo en un formato corto de dia, mes y año separados entre barras "/"
        System.out.println(
                tiempo.getTiempo().format(DateTimeFormatter.ofPattern("dd/MM/yy"))
        );

    }
}
