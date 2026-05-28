package communityuni.com;

import java.util.Random;
import java.util.Scanner;

public class GameDoanSo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		String choiTiep;

		do {
			int soMay = rand.nextInt(101); // 0 -> 100
			int soLanDoan = 0;
			boolean thang = false;

			System.out.println("\n=== GAME DOAN SO (0 -> 100) ===");
			System.out.println("Ban co toi da 7 lan doan!");

			while (soLanDoan < 7) {
				int doan = -1;

				try {
					System.out.print("Lan " + (soLanDoan + 1) + " - Nhap so: ");
					doan = sc.nextInt();
					soLanDoan++;
				} catch (Exception e) {
					System.out.println("Vui long nhap so hop le!");
					sc.nextLine(); // xóa dữ liệu sai
					continue;
				}

				if (doan == soMay) {
					System.out.println("CHUC MUNG! Ban da doan dung so: " + soMay);
					thang = true;
					break;
				} else if (doan < soMay) {
					System.out.println("So can tim LON HON!");
				} else {
				}

					System.out.println("So can tim NHO HON!");
				System.out.println("Con lai: " + (7 - soLanDoan) + " lan");
			}

			if (!thang) {
				System.out.println("GAME OVER! So dung la: " + soMay);
			}

			System.out.print("Ban co muon choi tiep khong? (y/n): ");
			choiTiep = sc.next();

		} while (choiTiep.equalsIgnoreCase("y"));

		System.out.println("Cam on ban da choi!");
		sc.close();
	}
}