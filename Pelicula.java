
/**
 * Clase Pelicula que guarda los datos de las peliculas añadidas.
 * 
 * @RubenCarrera 
 * @1.0
 */
public class Pelicula
{
    // ---Atributos (Variables de instancia) ---
    private String nombre; // Nombre de la pelicula
    private int duracionMinutos; // Cuanto dura la pelicula en minutos
    private boolean estrenadaEsteAno; // La pelicula fue estrenada este año
    
    /**
     * Crea una nueva película.
     * @param nombreP nombre de la pelicula
     * @param duracionEnMinutos cuanto dura la pelicula en minutos
     */
    public Pelicula(String nombreP, int duracionEnMinutos){
        nombre = nombreP;
        duracionMinutos = duracionEnMinutos;
        estrenadaEsteAno = true;
    }
    
    /**
     * Método para mostrar el nombre de la pelicula
     * @return devuelve el nombre de la pelicula
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * Método para mostrar la duracion en minutos de la pelicula
     * @return devuelve la duracion en minutos de la pelicula
     */
    public int getDuracionMinutos(){
        return duracionMinutos;
    }
    
    /**
     * Método para mostrar si la pelicula fue estrenada este año o no
     * @return devuelve un boolean en relacion al estreno de la pelicula
     * Si es true, la pelicula fue estrenada este año
     * Si es false, la pelicula fue estrenada otro año diferente
     */
    public boolean getEstrenadaEsteAno(){
        return estrenadaEsteAno;
    }
    
    /**
     * Método para cambiar el nombre de la pelicula
     * @param nuevoNombre nombre nuevo que se le quiere asignar a la pelicula
     */
    public void setNombre(String nuevoNombre){
        nombre = nuevoNombre;
    }
    
    /**
     * Método para añadir duracion a la pelicula
     * @param duracionAnadida cantidad de minutos que se le quieren añadir a la pelicula
     */
    public void versionExtendida(int duracionAnadida){
        duracionMinutos = duracionMinutos + duracionAnadida;
    }
    
    /**
     * Método para cambiar si la pelicula fue estrenada en este mismo año o no
     */
    public void cambioEstreno(){
        if (estrenadaEsteAno == true){
            estrenadaEsteAno = false;
        }else{
            estrenadaEsteAno = true;
        }
    }
    
    public void imprimirPelicula(){
        String estrenada = "Recien Estrenada";
        if (estrenadaEsteAno == false){
            estrenada = "Estrenada otro año";
        }
        
        System.out.println("Nombre: " + nombre + " | Duración: " + duracionMinutos + " minutos | " + estrenada );
    }
    
    public String getPelicula(){
        String estrenada = "Recien Estrenada";
        if (estrenadaEsteAno == false){
            estrenada = "Estrenada otro año";
        }
        String mensaje = ("Nombre: " + nombre + " | Duración: " + duracionMinutos + " minutos | " + estrenada);
        return mensaje;
    }
}