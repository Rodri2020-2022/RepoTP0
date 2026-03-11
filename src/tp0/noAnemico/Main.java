package tp0.noAnemico;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Tiempo tiempo = new Tiempo();
        //Desde main se llama a los metodos para su ejecución
        tiempo.formatCorto();
        tiempo.formatLargo();
    }
}

