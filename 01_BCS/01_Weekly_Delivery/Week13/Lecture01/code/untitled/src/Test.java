public class Test {

    static void main(String[] args) {
        StoreManager storeManager=new StoreManager();
        storeManager.displayProducts();
        //storeManager.addProduct();

        System.out.println(storeManager.searchByID("006"));

    }
}
