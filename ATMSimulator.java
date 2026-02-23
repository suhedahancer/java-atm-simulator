package atmsimulator;
import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double bakiye = 1000.0;
        
        while (true) {
            System.out.println("\n--- ATM Simülatörü ---");
            System.out.println("1. Bakiye Görüntüle");
            System.out.println("2. Para Yatır");
            System.out.println("3. Para Çek");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminizi yapın: ");
            
            int secim = scanner.nextInt();
            
            switch (secim) {
                case 1:
                    System.out.println("Mevcut Bakiyeniz: " + bakiye + " TL");
                    break;
                case 2:
                    System.out.print("Yatırmak istediğiniz miktarı girin: ");
                    double yatirilan = scanner.nextDouble();
                    if (yatirilan > 0) {
                        bakiye += yatirilan;
                        System.out.println(yatirilan + " TL yatırıldı. Güncel bakiye: " + bakiye + " TL");
                    } else {
                        System.out.println("Geçersiz miktar!");
                    }
                    break;
                case 3:
                    System.out.print("Çekmek istediğiniz miktarı girin: ");
                    double cekilen = scanner.nextDouble();
                    if (cekilen > 0 && cekilen <= bakiye) {
                        bakiye -= cekilen;
                        System.out.println(cekilen + " TL çekildi. Güncel bakiye: " + bakiye + " TL");
                    } else {
                        System.out.println("Yetersiz bakiye veya geçersiz miktar!");
                    }
                    break;
                case 4:
                    System.out.println("Çıkış yapılıyor... Teşekkür ederiz!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Geçersiz seçim! Tekrar deneyin.");
            }
        }
    }
}
