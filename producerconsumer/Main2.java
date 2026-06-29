package producerconsumer;

public class Main2 {
    public static void main(String[] args) {
        Restaurant restaurant=new Restaurant();
        String[] arrayCook={"Somsa","Osh","Shashlik","Manti","Shashlik"};
        for (int i = 0; i < arrayCook.length; i++) {
            int index = i;
            new Thread(() -> {
                restaurant.producer(arrayCook[index]);
                try {
                    Thread.sleep(9);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
        for (int i = 0; i < arrayCook.length; i++) {
            int index = i;
            new Thread(() -> {
                restaurant.consumer();
                try {
                    Thread.sleep(9);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
    }
}
