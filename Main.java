public class Main {
    public static void main(String[] argc) {
        Car[] cars = {
            new Car(1, "Ford", "Fiesta", 2015, "Green", 30000, "AD234SX"),
            new Car(2, "BMW", "X5", 2020, "Red", 45000, "AF256QW")
        };
        Car[] res = getCarByBreng(cars, "BMW");
        for (Car car : res) {
            System.out.println(car.getMarka()+ " " + car.getModel() + " " + car.getGod());
        }  
    }
    public static Car[] getCarByBreng(Car[] cars, String breng) {
        int cnt = 0;
        for (int i = 0; i < cars.length; i++){
            Car car = cars[i];
            if (car.getMarka().equals(breng)) cnt++;     
        }
        Car[] res = new Car[cnt];
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            int z = 0;
            if ( car.getMarka().equals(breng)){
                res[z] = car;
                z = z + 1;
            }
        }
        return res;
    }
}

