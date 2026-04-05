import java.util.*;

public class Crc{
    
    // Perform XOR between two binary strings
    static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < b.length(); i++) {
            result.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        return result.toString();
    }

    // Function to perform Mod-2 Division
    static String mod2div(String dividend, String divisor) {
        int pick = divisor.length();
        String tmp = dividend.substring(0, pick);

        while (pick < dividend.length()) {
            if (tmp.charAt(0) == '1')
                tmp = xor(divisor, tmp) + dividend.charAt(pick);
            else
                tmp = xor("0".repeat(pick), tmp) + dividend.charAt(pick);
            pick += 1;
        }

        // For last n bits
        if (tmp.charAt(0) == '1')
            tmp = xor(divisor, tmp);
        else
            tmp = xor("0".repeat(pick), tmp);

        return tmp;
    }

    // Encode data using CRC
    static void encodeData(String data, String key) {
        int l_key = key.length();

        // Append zeros to data
        String appendedData = data + "0".repeat(l_key - 1);
        System.out.println("Appended Data: " + appendedData);

        // Divide data by key (generator polynomial)
        String remainder = mod2div(appendedData, key);
        System.out.println("Remainder: " + remainder);

        // Final Codeword = Original data + Remainder
        String codeword = data + remainder;
        System.out.println("Codeword (Transmitted): " + codeword);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Data Bits: ");
        String data = sc.next();

        System.out.print("Enter Generator (Key): ");
        String key = sc.next();

        encodeData(data, key);

        sc.close();
    }
}
