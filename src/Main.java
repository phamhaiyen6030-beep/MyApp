public class App {
    public static void main(String[] args) throws Exception {
        // Bài 4.1. Tính diện tích hình tròn khi biết bán kính.
        double radius = 5; // Bán kính hình tròn
        double circleArea;
        circleArea = Math.pow(radius, 2) * Math.PI;
        System.out.printf("Dien tich hinh tron co ban kinh bang %.2f la %.2f\n", radius, circleArea);

        // Bài 4.2. Tính tổng từ 1 đến n.
        int n = 10;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Tong cac so tu 1 den " + n + " la " + sum);
    }
}