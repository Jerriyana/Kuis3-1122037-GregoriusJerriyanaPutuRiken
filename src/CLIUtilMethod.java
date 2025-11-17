import java.util.Scanner;

class CLIUtil {
    private static Scanner scanner = new Scanner(System.in);
    
    public static Number getNumber() throws InvalidInputException {
        try {
            String input = scanner.nextLine().trim();
                        
            if (input.contains(".")) {
                return Double.parseDouble(input);
            } else {
                return Integer.parseInt(input);
            }
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Input bukan angka valid!");
        }
    }                
}
