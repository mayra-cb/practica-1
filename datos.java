public class primero {
    public static void main(String[] args) {
        
        String nombre = "Toyota";
        String color = "Rojo";
        int año = 2025;
        int tamaño = 16; // uso int porque el constructor espera int
        System.out.println("nombre: " + nombre);
        System.out.println("color: " + color);
        System.out.println("año: " + año);
        System.out.println("tamaño: " + tamaño);

        datos carro = new datos(nombre, color, año, tamaño);

        System.out.println("nombre: " + carro.getnombre());
        System.out.println("color: " + carro.getcolor());
        System.out.println("año: " + carro.getaño());
        System.out.println("tamaño: " + carro.gettamaño());
    }
}