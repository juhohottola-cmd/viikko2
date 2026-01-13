package viikon2tehtavat;

import java.util.Scanner; 
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        Scanner sc = new Scanner(System.in);

        Car newCar = null;

        System.out.print("Anna auton merkki: ");
        String brand = sc.nextLine();
        System.out.print("Anna auton malli: ");
        String model = sc.nextLine();
        newCar = new Car(brand, model, 0);
        
        boolean exit = false;
        while(!exit) {
            System.out.println("1) Näytä auton tila");
            System.out.println("2) Muokkaa auton merkkiä ja mallia");
            System.out.println("3) Kiihdytä autoa");
            System.out.println("4) Hidasta autoa");
            System.out.println("0) Lopeta ohjelma");

            if(sc.hasNext()) {
                int i = 0;
                String stringInput = sc.nextLine();
                i = Integer.parseInt(stringInput);

                switch(i) {
                    case 2:
                        System.out.print("Anna uusi auton merkki: ");
                        String newBrand = sc.nextLine();
                        System.out.print("Anna uusi auton malli: ");
                        String newModel = sc.nextLine();
                        int speed = 0;
                        newCar = new Car(newBrand, newModel, speed);
                        break;
                    case 1:
                        newCar.printSpecs();
                        break;
                    case 3:
                        System.out.print("Kuinka monta km/h haluat kiihdyttää? ");
                        int newSpeed = Integer.parseInt(sc.nextLine());
                        if(newSpeed < 0) {
                            System.out.print("Nopeuden täytyy olla positiivinen luku" + "\n");
                        }
                        else {
                        newCar.accelerate(newCar.getSpeed() + newSpeed);
                        }
                        break;
                    case 4:
                        System.out.print("Kuinka monta km/h haluat hidastaa? ");
                        int lowSpeed = Integer.parseInt(sc.nextLine());
                        if(lowSpeed < 0) {
                            System.out.print("Nopeuden täytyy olla positiivinen luku" + "\n");
                        }
                        else {
                        newCar.accelerate(newCar.getSpeed() - lowSpeed);
                        }
                        break;
                    case 0:
                        System.out.print("Kiitos ohjelman käytöstä.");
                        exit = true;
                        break;
                    default:
                        System.out.print("Syöte oli väärä" + "\n");
                        break;
            
                }
            }

        }
        sc.close();
    }
}
