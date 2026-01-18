public class FoodsDemo {

    public static void main(String[] args) {

        // Ambil instance pertama
        Foods food1 = Foods.getFoods();
        food1.doSomething();

        // Ambil instance kedua
        Foods food2 = Foods.getFoods();
        food2.doSomething();

        // Cek apakah sama
        System.out.println(food1 == food2); // true
    }
}
