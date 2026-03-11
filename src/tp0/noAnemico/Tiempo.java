package tp0.noAnemico;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Tiempo {
    private LocalDateTime tiempo;

    public Tiempo() {
        this.tiempo = LocalDateTime.now();
    }

    //La logica de negocio se encuentra establecido en el propio objeto

    //Metodo para mostrar en pantalla el tiempo en un formato largo con: nombre del dia de la semana,
    // numero del dia, el mes al que pertenece y el año, todo en una oracion
    public void formatLargo() {
        System.out.println(
                this.tiempo.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
                        .withLocale(new Locale("es","ES")))
        );
    }

    //Metodo para mostrar en pantalla el tiempo en un formato corto de dia, mes y año separados entre barras "/"
    public void formatCorto() {
        System.out.println(this.tiempo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
}
