import java.util.ArrayList;
import java.util.List;

public class Equipo {
    //Variables
    private String nombreEquipo;
    private String pais;
    private static int tiempoTotalEquipo;
    private List<Ciclista> ciclistas;

    //Constructor
     public Equipo(String nombreEquipo, String pais) {
        this.nombreEquipo = nombreEquipo;
        this.pais = pais;
        this.ciclistas = new ArrayList<>();
    }
    
    //Get y set
    public String getNombreEquipo (){
        return nombreEquipo;
    }

    public void setNombreEquipo (String nombreEquipo){
        this.nombreEquipo = nombreEquipo;
    }

    public String getPais () {
        return pais;
    }

    public void setPais (String pais){
        this.pais = pais;
    }

    public static int getTiempoTotalEquipo (){
        return tiempoTotalEquipo;
    }

    public static void setTiempoTotalEquipo ( int tiempoTotalEquipo){  //que pertenece a la CLASE Equipo, no a una instancia específica.
        Equipo.tiempoTotalEquipo = tiempoTotalEquipo;
    }

    public void añadirCiclista(Ciclista ciclista) {
        // Añade el ciclista a la lista
        this.ciclistas.add(ciclista);
        // Actualiza el tiempo total del equipo (variable estática)
        Equipo.tiempoTotalEquipo += ciclista.getTiempoAcumulado();
    }

    public void imprimirDatosEquipo() {
        System.out.println("Nombre del Equipo: " + this.nombreEquipo);
        System.out.println("País: " + this.pais);
        System.out.println("Tiempo Total del Equipo: " + Equipo.tiempoTotalEquipo + " minutos");
    }

    public void listarNombresCiclistas() {
        System.out.println("Nombres de los ciclistas del equipo : \n");   
        // Bucle 'for' tradicional
        for (int i = 0; i < this.ciclistas.size(); i++) {
            // Obtenemos el objeto Ciclista en la posición 'i'
            Ciclista ciclista = this.ciclistas.get(i);
        
            // Imprimimos el nombre de ese ciclista
            System.out.println(ciclista.getNombre());
        }
    }

    public void imprimirDatosCiclistaPorId(int id) {
    // Bucle para buscar el ciclista por su ID usando un índice
        for (int i = 0; i < this.ciclistas.size(); i++) {
        // Obtiene el ciclista en la posición 'i' de la lista
            Ciclista ciclista = this.ciclistas.get(i);
        
        // Compara el ID del ciclista con el ID buscado
            if (ciclista.getIdentificador() == id) {
            // Si lo encuentra, imprime los datos y sale del método
                ciclista.imprimirDatos();
                System.out.println(ciclista.imprimirTipo());
                return;
            }
        }
        // Si el bucle termina y no se encontró el ID
        System.out.println("No se encontró ningún ciclista con el ID: " + id);
    }
    
}


    

