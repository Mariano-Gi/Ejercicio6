public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private int calorias;

    public ProductoAlimenticio(int id, String nombre, double precio,
                               String fechaVencimiento, int calorias) {
        super(id, nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
        this.calorias = calorias;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public int getCalorias() { return calorias; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public void setCalorias(int calorias) { this.calorias = calorias; }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Producto Alimenticio ===");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Fecha de vencimiento: " + fechaVencimiento);
        System.out.println("Calorías: " + calorias);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        ProductoAlimenticio other = (ProductoAlimenticio) obj;
        return calorias == other.calorias &&
                fechaVencimiento.equals(other.fechaVencimiento);
    }

    @Override
    public String toString() {
        return "Producto Alimenticio{" + super.toString() +
                ", Fecha de Vencimiento='" + fechaVencimiento +
                "', calorias=" + calorias + "}";
    }
}