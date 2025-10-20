public class Main{
    public static void main(String[] argc) {
        Car[] cars = {
            new Car(1, "Ford", "Fiesta", 2015, "Green", 30000, "AD234SX"),
            new Car(2, "BMW", "X5", 2020, "Red", 45000, "AF256QW"),
            new Car(3, "Audi", "A5", 2019, "Green", 33000, "DF234PE"),
            new Car(4, "BMW", "Siries", 2024, "Red", 56000, "SO777SO")
        };
        Car[] res1 = getCarByBreng(cars, "BMW");
        for (Car car : res1) {
            System.out.println(car.getMarka()+ " " + car.getModel() + " " + car.getGod());
        }

        Car[] res2 = getCarByBrengAndYearOperation(cars, "BMW", 2);
        System.out.println("\n");
        for (Car car : res2) {
            System.out.println(car.getMarka()+ " " + car.getModel() + " " + car.getGod() + " ( "+ (2025 - car.getGod()) + " лет)");
        }  
    }
    public static Car[] getCarByBreng(Car[] cars, String breng) {
        int cnt = 0;
        for (int i = 0; i < cars.length; i++){
            Car car = cars[i];
            if (car.getMarka().equals(breng)) cnt++;     
        }
        Car[] res = new Car[cnt];
        int z = 0;
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if ( car.getMarka().equals(breng)){
                res[z] = car;
                z = z + 1;
            }
        }
        return res;
    }
    public static Car[] getCarByBrengAndYearOperation(Car[] cars, String breng, int years) {
        int cnt = 0;
        int tekuciyGod = 2025;
        for (int i = 0; i < cars.length; i++){
            Car car = cars[i];
            if (car.getMarka().equals(breng) && (tekuciyGod - car.getGod()) > years) cnt++;     
        }
        Car[] res = new Car[cnt];
        int z = 0;
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if (car.getMarka().equals(breng) && (tekuciyGod - car.getGod()) > years){
                res[z] = car;
                z = z + 1;
            }
        }
        return res;
    }
}

