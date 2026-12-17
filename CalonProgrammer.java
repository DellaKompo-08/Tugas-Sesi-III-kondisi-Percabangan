import java.util.Scanner;
public class CalonProgrammer {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan Nilai Coding : ");
        int c = sc.nextInt();
        System.out.print("Masukkan Nilai Interview: ");
        char i = sc.next().charAt(0);

        if(c >80) {
            System.out.println("Lolos");
        }
        else if (c >=60 & c<= 80) {
            System.out.println("Dipertimbangkan");
        }
        else {
            System.out.println("Gagal");
        }

        if(i == 'A' | i== 'B') {
            System.out.println("Lolos Interview");
        }
        else{
            System.out.println("Gagal Interview");
        }

        if(c>=60 && (i=='A' || i=='B')) {
            System.out.println("Selamat Kamu Berhasil Menjadi Calon Programmer");
        }
        else{
            System.out.println( "Maaf Kamu Belum Berhasil Menjadi Calon Programmer");
        }
        
    }
}
