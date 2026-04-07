package Practice;

public class TenPercentOff
{
    public static void main(String args[])
    {
        int price = 100;
        int price2 = 200;
        tenPercentOff(price);
        tenPercentOff(price2);
    }
    public static void tenPercentOff(int p) {
        double newPrice = p * .10;
        System.out.println("Ten percent off");
        System.out.println("New price is " + newPrice);

    }
}
// i dont get this one
