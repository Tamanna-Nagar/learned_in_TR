public class Conversions {

    // Automatic Type Conversion
    public void implicitConversion()
    {
        // byte -> short -> int -> long -> float -> double
        byte x = 10;
        int i = x; // int to long : assigning lower data type value to higher data type
        long l = i; // int to long : assigning lower data type value to higher data type
        System.out.println(l); // 100
    }

    // Explicit Type Conversion / Down Casting
    public void explicitConversion()
    {
        // double -> float -> long -> int -> char -> short -> byte
        double d = 256.04;
        long l = (long)d; // double to long : assigning higher data type value to lower data type
        int i = (int)l; // long to int : assigning higher data type value to lower data type
        System.out.println(i); // 100

        int value = 128;
        byte b = (byte)value;
        System.out.println(b); // -128 (overflow) : byte range is -128 to 127. It will start with -128 again after 127. So 127+1 = -128 , 127+2 = -127 and so on.
        // long w = d; implicit casting : will throw a compile time error
    }

    public void promotionDuringExpression()
    {
        // In an Expression : if it crosses it's range then it will be promoted to next higher data type
        // In an Expression : if any one of the operand is of higher data type then other will be promoted to higher data type.
        // byte and short will be promoted to int. By using int variable.
        byte a = 127;
        byte b = 1;
        //byte c = a+b; throw an error
        int c = a+b; // Promotion during an Expression : 127+1 = 128
        System.out.println(c); // 128
        byte d = (byte)(a+b); // explicit casting during an expression : -128

        double e = 10.5d;
        //int f = c + e; // throw an error:  int + double = double : 138.5
        double f = c + e; // int + double = double : 138.5 (Promotion during an Expression)
        System.out.println(f); // 138.5
        int g = (int)(c + e); // explicit casting during an expression : 138
    }

    public static void main(String[] args)
    {
        Conversions c = new Conversions();
        c.implicitConversion();
        c.explicitConversion();
        c.promotionDuringExpression();
    }
}

// lower data type to higher data type is automatic conversion
// higher data type to lower data type is explicit conversion

