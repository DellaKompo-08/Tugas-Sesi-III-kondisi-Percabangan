import java.util.Scanner;
public class SindikatMafia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Umur: ");
        int u = input.nextInt();
        input.nextLine();
        System.out.print("Tempat Tinggal: ");
        String tT = input.nextLine();
        System.out.print("Tabungan: ");
        long tB = input.nextLong();

        if(u > 40 &&
        ( tT.equalsIgnoreCase("Nevada")||tT.equalsIgnoreCase("New York")||tT.equalsIgnoreCase("Havana")) && tB >10000000 ) {
            System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan Don");
        }
        else if(u >= 25 & u<= 40 &&
        ( tT.equalsIgnoreCase("New Jersey")||tT.equalsIgnoreCase("Manhattan")||tT.equalsIgnoreCase("Nevada")) && tB >=1000000 & tB <=2000000 ) {
            System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan Underboss");
        }
        else if(u >= 18 & u<= 24 &&
        ( tT.equalsIgnoreCase("California")||tT.equalsIgnoreCase("Detroit")||tT.equalsIgnoreCase("Boston")) && tB <1000000 ) {
            System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan Capo");
        }
        else {
            System.out.println(nama + " tidak mencurigakan");
        }
    }

}
