import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        // inputs
        /*
        * name
        * age
        * weight by kilo
        * height by m
        * */
        // outputs
        /*
        * name and age
        * weight and height
        * BMI two number after comma
        * */
        Scanner userInput = new Scanner(System.in);
        String choice;
        boolean isRunning = true;

        while(isRunning ){
            BMI();
            IO.print("Do you want to check another person? (yes/no): ");
            choice = userInput.next();
            choice = choice.toLowerCase();
            userInput.nextLine();
            if(choice.equals("no")){
                isRunning = false;
                IO.println("Thank you for using our app. Goodbye!");
            }
        }

    }
    public static void BMI(){
        Scanner userInput = new Scanner(System.in);
        IO.print("Enter your name: ");
        String name = userInput.nextLine();
        IO.print("Enter your age: ");
        short age = userInput.nextShort();
        IO.print("Enter your weight by kilo: ");
        float weight = userInput.nextFloat();
        IO.print("Enter your height by meter: ");
        float height = userInput.nextFloat();
        float BMI = calcBMI(weight,height);
        resultView(name,age,weight,height,BMI);
    }
    public static void resultView(String name,short age,float weight,float height,float BMI){
        String[] report = classification(BMI);
        IO.println("====================================");
        System.out.printf("name: %s%n",name);
        System.out.printf("age: %d%n",age);
        System.out.printf("weight: %.2fkg%n",weight);
        System.out.printf("height: %.2fm%n",height);
        System.out.printf("BMI: %.2fkg/m^2%n",BMI);
        IO.println("====================================");
        IO.println("[ HEALTH ASSESSMENT ]");
        System.out.printf("-> Result Classification: %s%n",report[0]);
        IO.println("[ HEALTH ADVICE ]");
        System.out.printf("-> %s%n",report[1]);
        IO.println("====================================");
    }
    public static float calcBMI(float weight, float height){
        return (weight) / (height * height);
    }
    public static String[] classification(float bmi){
        String advice;
        if(bmi < 18.5){
            advice = "Increase your daily calories with nutrient-dense foods and start strength training to build muscle mass safely";
            return setHealthReport(new String[] {
                    "Underweight",
                    advice
            });
        }else if(bmi <= 24.99){
            advice = "Great job! Maintain your ideal weight by continuing a balanced diet and staying active with regular exercise.";
            return setHealthReport(new String[] {
                    "Normal Weight",
                    advice
            });
        }
        else if(bmi <= 29.99){
            advice = "Consider reducing daily sugar intake, controlling your food portions, and adding 30 minutes of cardio to your routine";
            return setHealthReport(new String[] {
                    "Overweight",
                    advice
            });
        }
        else if(bmi <= 34.99){
            advice = "Start a structured calorie-deficit diet and engage in moderate activities like brisk walking to lower your weight safely.";
            return setHealthReport(new String[] {
                    "Obese Class 1",
                    advice
            });
        }
        else if(bmi <= 39.99){
            advice = "Focus on sustainable lifestyle changes and consult a nutritionist to design a personalized healthy meal plan.";
            return setHealthReport(new String[] {
                    "Obese Class 2",
                    advice
            });
        }
        else {
            advice = "Seek professional medical guidance from a doctor or specialist to support and manage your weight loss journey safely.";
            return setHealthReport(new String[] {
                    "Severe Obesity / Class 3",
                    advice
            });
        }
    }
    public static String[] setHealthReport(String[] args){
        String[] HealthReport = new String[2];
        HealthReport[0] = args[0];
        HealthReport[1] = args[1];
        return HealthReport;
    }
}