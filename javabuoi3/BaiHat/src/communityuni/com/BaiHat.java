package communityuni.com;

public class BaiHat {

	public static void main(String[] args) {

		try {
			String path = "D:/music/bolero/longme.mp3";

			// Lấy longme.mp3
			String tenFile = path.substring(path.lastIndexOf("/") + 1);

			// Lấy longme
			String ten = tenFile.substring(0, tenFile.lastIndexOf("."));

			System.out.println("Ten file: " + tenFile);
			System.out.println("Ten bai hat: " + ten);

		} catch (Exception e) {
			System.out.println("Loi xu ly chuoi!");
		}
	}
}