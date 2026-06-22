public class Main {
    public static void main(String[] args) {
        //un producto en cada categoria ya hardcodeados
        ProductoAlimenticio alimento = new ProductoAlimenticio(
                1, "Leche entera", 1.50, "2026-12-31", 150
        );
        ProductoElectronico electronico = new ProductoElectronico(
                2, "Auriculares Bluetooth", 89.99, "Samsung", 12
        );

        //aca hace lo dle polimorfismo, cada obj ejecuta su propia version de mostrarInfo
        alimento.mostrarInfo();
        System.out.println();
        electronico.mostrarInfo();

        //devuelve una representacion del obj en texto
        System.out.println();
        System.out.println(alimento.toString());
        System.out.println(electronico.toString());

        

    }
}