public class datos {
    private String nombre;
    private String color;
    private int año;
    private int tamaño;

    public datos(String nombre, String color, int año, int tamaño) {
        this.nombre = nombre;
        this.color = color;
        this.año = año;
        this.tamaño = tamaño;
    }

    public datos() {
    }

    public String getnombre() {
        return nombre;
    }

    public void setnombre(String nombre) {
        this.nombre = nombre;
    }

    public String getcolor() {
        return color;
    }

    public void setcolor(String color) {
        this.color = color;
    }

    public int getaño() {
        return año;
    }

    public void setaño(int año) {
        this.año = año;
    }

    public int gettamaño() {
        return tamaño;
    }

    public void settamaño(int tamaño) {
        this.tamaño = tamaño;
    }
}