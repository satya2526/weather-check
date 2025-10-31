import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

class WeatherApp {
    
    static class Weather {
        String city;
        String country;
        double temp;
        int humidity;
        String condition;
        
        Weather(String city, String country, double temp, int humidity, String condition) {
            this.city = city;
            this.country = country;
            this.temp = temp;
            this.humidity = humidity;
            this.condition = condition;
        }
        
        void show() {
            System.out.println("\n========================================");
            System.out.println("        WEATHER INFORMATION");
            System.out.println("========================================");
            System.out.println("City        : " + city + ", " + country);
            System.out.println("Temperature : " + temp + " C");
            System.out.println("Humidity    : " + humidity + "%");
            System.out.println("Condition   : " + condition);
            System.out.println("========================================\n");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Store weather data
        Map<String, Weather> data = new HashMap<String, Weather>();
        data.put("london", new Weather("London", "UK", 12.5, 76, "Cloudy"));
        data.put("newyork", new Weather("New York", "USA", 18.3, 65, "Clear"));
        data.put("tokyo", new Weather("Tokyo", "Japan", 22.1, 70, "Sunny"));
        data.put("paris", new Weather("Paris", "France", 15.7, 68, "Rainy"));
        data.put("delhi", new Weather("Delhi", "India", 28.5, 55, "Hazy"));
        data.put("sydney", new Weather("Sydney", "Australia", 24.3, 62, "Cloudy"));
        data.put("dubai", new Weather("Dubai", "UAE", 35.6, 45, "Sunny"));
        data.put("mumbai", new Weather("Mumbai", "India", 29.8, 78, "Humid"));
        
        System.out.println("\n========================================");
        System.out.println("     WEATHER APPLICATION");
        System.out.println("========================================");
        
        while (true) {
            System.out.println("\n1. Check Weather");
            System.out.println("2. Show Cities");
            System.out.println("3. Exit");
            System.out.print("\nChoice: ");
            
            String choice = sc.nextLine();
            
            if (choice.equals("1")) {
                System.out.print("\nEnter city: ");
                String city = sc.nextLine().toLowerCase().replaceAll(" ", "");
                
                if (data.containsKey(city)) {
                    data.get(city).show();
                } else {
                    System.out.println("\nCity not found! Try option 2 to see available cities.\n");
                }
            } 
            else if (choice.equals("2")) {
                System.out.println("\nAvailable Cities:");
                System.out.println("London, New York, Tokyo, Paris");
                System.out.println("Delhi, Sydney, Dubai, Mumbai\n");
            } 
            else if (choice.equals("3")) {
                System.out.println("\nThank you!\n");
                break;
            } 
            else {
                System.out.println("\nInvalid choice!\n");
            }
        }
        
        sc.close();
    }
}
