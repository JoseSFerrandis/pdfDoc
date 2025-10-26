import java.util.ArrayList;
import java.util.List;

public class Datos {
    public static List<Students> data = new ArrayList<>();

    public static void setDatos(){
        data.add(new Students( "Juanito","Ingenieria",6.7));
        data.add(new Students("Jaimito","Informática",8.3));
        data.add(new Students("Menganito","Química",9.2));
        data.add(new Students("Fulanito","Historia",7.3));
        data.add(new Students("Jorgito","Arte Moderno",5.2));
    }


}
