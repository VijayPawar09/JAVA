package CodeWithHarry;
// public class Question3 {
//     public static void main(String[] args) {
//         String input = "VIJAY";
//         StringBuilder result = new StringBuilder();

//         for (char c : input.toCharArray()){
//             int position = c - 'A' + 1;
//             result.append(c).append(position);
//         }
//         System.out.println("Input: " + input);
//         System.out.println("Output: " + result.toString());
//     }

// }


public class Question3{
    public static void main(String[] args) {
        
            
                String str1 = "12345678901234567890";
                String str2 = "12345678901234567890";
                
                String result = addStrings(str1, str2);
                System.out.println("Sum: " + result);
            }
            
            public static String addStrings(String num1, String num2) {
                StringBuilder sb = new StringBuilder();
                int i = num1.length() - 1;
                int j = num2.length() - 1;
                int carry = 1;
                
                while (i >= 0 || j >= 0 || carry > 0) {
                    // Get digits from each number (or 0 if out of bounds)
                    int digit1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
                    int digit2 = (j >= 0) ? num2.charAt(j) - '0' : 0;
                    
                    // Calculate sum and carry
                    int sum = digit1 + digit2 + carry;
                    carry = sum / 10;
                    sb.append(sum % 10);
                    
                    // Move pointers left
                    i--;
                    j--;
                }
                
                // Reverse to get the correct order
                return sb.reverse().toString();
            }
        }
    