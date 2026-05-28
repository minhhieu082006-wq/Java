package communityuni.com;

import java.util.Scanner;
import java.util.Arrays;

public class baitap1 {

	// kiểm tra số nguyên tố
	public static boolean laSoNguyenTo(int n) {
		if (n < 2) return false;
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) return false;
		}
		return true;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Nhap so phan tu N: ");
			int n = sc.nextInt();

			int[] a = new int[n];

			// nhập mảng
			for (int i = 0; i < n; i++) {
				System.out.print("a[" + i + "] = ");
				a[i] = sc.nextInt();
			}

			// xuất mảng
			System.out.println("\nMang vua nhap: " + Arrays.toString(a));

			// tính tổng
			int tong = 0;
			for (int x : a) {
				tong += x;
			}
			System.out.println("Tong mang: " + tong);

			// nhập K
			System.out.print("Nhap K: ");
			int k = sc.nextInt();

			int dem = 0;
			for (int x : a) {
				if (x == k) dem++;
			}
			System.out.println("So lan xuat hien cua " + k + ": " + dem);

			// tìm max, min
			int max = a[0], min = a[0];
			for (int x : a) {
				if (x > max) max = x;
				if (x < min) min = x;
			}
			System.out.println("Max: " + max);
			System.out.println("Min: " + min);

			// số nguyên tố
			System.out.print("Cac so nguyen to: ");
			for (int x : a) {
				if (laSoNguyenTo(x)) {
					System.out.print(x + " ");
				}
			}

			// sắp xếp tăng dần
			int[] tang = a.clone();
			Arrays.sort(tang);
			System.out.println("\nTang dan: " + Arrays.toString(tang));

			// sắp xếp giảm dần
			int[] giam = a.clone();
			Arrays.sort(giam);
			System.out.print("Giam dan: [");
			for (int i = giam.length - 1; i >= 0; i--) {
				System.out.print(giam[i]);
				if (i > 0) System.out.print(", ");
			}
			System.out.println("]");

		} catch (Exception e) {
			System.out.println("Loi nhap du lieu!");
		}

		sc.close();
	}
}