import java.util.Scanner;
import java.util.Arrays;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("Hello, World!");
        System.out.println("1.Tambah Angka\n" +
        "2.Tampilkan Rata-Rata\n "+
        "3.Tampilkan Nilai Maksimum\n"+
        "4.Tampilkan Nilai Minimum\n"+
        "5.Tampilkan Median\n"+
        "6.Tampilkan Daftar (Sorted)");
        int input = scan.nextInt();
        switch(input){
            case 1 : 
                System.out.println("Angka 1 : ");
                Integer angka1 = scan.nextInt();
                System.out.println(angka1);
                System.out.println("Angka 2 : ");                
                Integer angka2 = scan.nextInt();
                try {
                    
                } catch (Exception e){

                }
                // if (angka1 == null || angka2 == null){                
                // } else {
                //     int total = angka1 + angka2;
                // }                                
                break;
            case 2 : 
                System.out.println("Hello, World!");
                int i = -1;
                while(i !=0){

                }                
                break;
            case 3 : 
                break;
            case 4 : 
                break;
            case 5 : 
                break; 
            case 6 : 
                break;
            case 0 : 
                System.exit(0);
        }
        
    }
}
