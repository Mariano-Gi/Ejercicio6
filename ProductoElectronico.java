public class ProductoElectronico extends Producto {
    private String marca;
    private int mesesGarantia;

    public ProductoElectronico(int id, String nombre, double precio,
                               String marca, int mesesGarantia) {
        super(id, nombre, precio);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia;
    }

    public String getMarca() { return marca; }
    public int getMesesGarantia() { return mesesGarantia; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setMesesGarantia(int mesesGarantia) { this.mesesGarantia = mesesGarantia; }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Producto Electrónico ===");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Marca: " + marca);
        System.out.println("Garantía: " + mesesGarantia + " meses");
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        ProductoElectronico other = (ProductoElectronico) obj;
        return mesesGarantia == other.mesesGarantia &&
                marca.equals(other.marca);
    }

    @Override
    public String toString() {
        return "ProductoElectronico{" + super.toString() +
                ", marca='" + marca +
                "', Garantia=" + mesesGarantia + "}";
    }
}