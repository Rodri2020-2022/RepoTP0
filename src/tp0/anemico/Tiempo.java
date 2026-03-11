package tp0.anemico;
import java.time.LocalDateTime;

public class Tiempo {
    private LocalDateTime tiempo;

    public Tiempo() {
        this.tiempo = LocalDateTime.now();
    }

    //Getter. Metodo para permitir el acceso al dato del tiempo
    public LocalDateTime getTiempo(){
        return this.tiempo;
    }
}