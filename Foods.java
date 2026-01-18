/**
 * Singleton Pattern
 * Class Foods memastikan hanya satu instance yang dibuat
 */
public class Foods {

    // Menyimpan satu-satunya instance Foods
    private static Foods foods;

    // Constructor dibuat private agar tidak bisa diinstansiasi dari luar
    private Foods() {
        System.out.println("Foods instance dibuat");
    }

    // Method untuk mengambil instance Foods
    public static Foods getFoods() {
        if (foods == null) {
            foods = new Foods();
        }
        return foods;
    }

    // Contoh aksi dari class Foods
    public void doSomething() {
        System.out.println("Foods sedang melakukan sesuatu...");
    }
}
