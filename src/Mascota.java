public class Mascota {
    private String nombre;
    private String tipo;
    private int edad;
    private double peso;

    public Mascota(String nombre, String tipo, int edad, double peso) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
        this.peso = peso;
    }

    public void comer() {
        System.out.println(nombre + " esta comiendo.");
    }

    public void banarse() {
        System.out.println(nombre + " se esta banando.");
    }
    public void mostrarInfo() {
        System.out.println("Nombre : " + nombre);
        System.out.println("Tipo : " + tipo);
        System.out.println("Edad :" + edad);
        System.out.println("Peso:" + peso);
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }




}
