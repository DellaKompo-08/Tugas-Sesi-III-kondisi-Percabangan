import java.util.Scanner;
public class Wahana {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Masukkan Umur (Tahun) :");
        int u = input.nextInt();
        System.out.print("Masukkan Tinggi (Cm) :");
        int t = input.nextInt();

        if (u<1) {
            System.out.println("Dilarang Masuk");
        }
        else {
            int tarif;

            if (u<3) {
                tarif = 30000;
                if(u >=2 && t >70) {
                    tarif +=10000;
                }
            }
            else if (u < 7) {
                tarif = 40000;
                if(u >=4 & t >120) {
                    tarif +=15000;
                }
            }
            else if (u <10) {
                tarif = 50000;
                if (u >= 8 && t >150) {
                    tarif +=20000;
                }
            }
            else {
                tarif =80000;
            }
        System.out.println("Tarif :Rp" + tarif);

        }

    }
}
