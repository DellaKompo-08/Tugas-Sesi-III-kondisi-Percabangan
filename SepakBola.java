import java.util.Scanner;
public class SepakBola {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Nomor Punggung: ");
        int n = input.nextInt();
        System.out.println("Posisi Pemain Nomor " + n + ":");

    if(n % 2 ==0){
        System.out.println("target attacker");
        if (n >=50 && n<=100){
            System.out.println("berhak dipilih menjadi captain team");
        }
    }
    else {
        System.out.println("Defender");
        if(n >90) {
            System.out.println("Playmaker");
        }
        if (n %3 == 0 && n%5 == 0) {
            System.out.println("Keeper");
        }
    }
}
}

