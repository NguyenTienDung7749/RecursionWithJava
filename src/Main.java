import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập N: ");
        int n = sc.nextInt();
        int result = 0; // int result = bai(1->14)(n) là lệnh đầy đủ để check hàm tương ứng
        System.out.println("Kết Quả Là : " + result);
    }
    // Bài 1 đến 9 cùng 1 form. Vì đề bài cô đã viết dạng tổng quát ở cuối phép tính biểu diễn qua n nên cứ thế mà triển
    // 1 + 2 + 3 + ....... + N
    static int bai1(int n){
        if (n == 1) { return 1; }
        return n + bai1(n-1);
    }
    // 1+1/2+1/3+ ... +1/n
    static double bai2(int n) {
        if (n == 1) { return 1;}
        return 1.0/n + bai2(n-1);
    }
    // 1^2+2^2+3^2+ ... +(n-1)^2+n^2
    static int bai3(int n){
        if (n==1) {return 1;};
        return n*n + bai3(n-1);
    }
    // 1/2+1/4+ ... + 1/2n
    static double bai4(int n){
        if (n == 1) { return 1.0/2; }
        return 1.0/(2*n) + bai4(n-1);
    }
    // 1+1/3+1/5+ ... +1/(2n+1)
    static double bai5(int n) {
        if (n == 1) { return 1; }
        return 1.0/((2*n)+1) + bai5(n-1);
    }
    // 1/(1*2)+1/(2*3)+1/(n*(n-1))
    static double bai6(int n){
        if (n == 1) { return 1.0 / (1 * 2);}
        return 1.0 / (n * (n + 1)) + bai6(n - 1);
    }
    // 1/2+2/3+3/4+ ... +n/(n+1)
    static double bai7(int n){
        if(n == 1){ return 1.0 / 2; }
        return (double)n / (n + 1) + bai7(n - 1);
    }
    // 1/2+3/4+ 5/6 + ... + (2n+1)/(2n+2)
    static double bai8(int n){
        if(n == 1){ return 1.0 / 2;}
        return (double)(2*n + 1) / (2*n + 2) + bai8(n - 1);
    }
    // 1*2*3* ... * n
    static int bai9(int n){
        if(n == 1){ return 1;}
        return n * bai9(n - 1);
    }
    // T(x,n) = x^n
    // 2 số hạng thì chơi hàm 2 tham số
    static int bai10(int x, int n){
        if(n == 1){ return x;}
        return x * bai10(x, n - 1);
    }
    // 1+1.2+1.2.3+ .... + 1.2.3 .... n
    // giải thích code
    // dùng long vì kết quả sẽ rất khủng long int ko chứa được
    // ta sẽ nhìn ra những số hạng trong phép tính giống hệt kết quả cuối cùng của phép tính bài 9 (( coi 1 * 2 *....) là 1 số hạng trong phép cộng này)
    // ta sẽ tái sử dụng method bài 9 đã tạo với base case y hệt bài 9
    // về cơ bản return bai9(n) + bai11(n-1); có nghĩa là ta có bai9(n) là số đầu tiên push vô stack frame của memory để chờ tính và sẽ chạy tiếp method bai11 với số hạng n nhỏ đi 1. nó sẽ lập lại câu lệnh return cuối với bai9(n -1) và cứ thế đến khi chạm base case n == 1 ( nhớ rõ điều kiện là tham số n =1 . Có nghĩa là n thực tế của bai11(n-1) là n = 2. nó return 1 là + 1 đó
    // cái kết là pop ra và tính 1 + 1*2 + 1...............
    // tất cả dạng bài đệ quy tính toán này đều có điểm chung số hạng n tiếp theo trong phép tính sẽ biểu diễn trừ đi 1 giá trị giống nhau để ra được số tiếp theo ( trừ số như 1/2 1/3 1/4 = 1/(n-1) cho đến chạm 1/2. Không phải là phép tính toán thực tế . miêu tả transformer biến hình )
    static long bai11(int n){
        if(n==1) { return 1; }
        return bai9(n) + bai11(n-1);
    }
    // x+x^2+x^3 + ... + x^n
    // Áp dụng y hệt bài 11 tái sử dụng cháu bài 10 (x mũ n)
    // phải có base case riêng vì hàm nào dùng base case hàm đó. không là ăn stackoverflow vào mỏ. base case bai10 không dành cho 12. mà ta lại có method bai12 đệ quy chứa bai10 . basecase của 10 không thể tác động đến 12
    static long bai12(int x, int n){
        if (n == 1)  { return x; }
        return bai10(x, n) + bai12(x, n-1);
    }
    // x^2+x^4 + .... + x^2n
    //Note: đề bài thứ 13 hơi không rõ ràng lắm về việc số mũ tăng theo cấp số cộng hay nhân
    // TH1: Cấp số nhân : sẽ là x^2 + x^4 + x^8 + x^16 +........ x^(n*2) -- số mũ là n nhân 2
    // TH2: Cấp số cộng : Sẽ là x^2 + x^4 + x^6 + x^8 +........  x^(2*(n+1)) số mũ là 2 nhân với n tăng dần từ 1 đến n
    // Ta tính luôn 2 trường hợp vì nó đều tính bằng đệ quy được . sử dụng lại method bai10
    // TH1: Cấp số nhân
    static long bai13a(int x, int n){
        if (n == 2)  { return x*x; }
        return bai10(x, n) + bai13a(x, n/2);
    } // đầu vào n là 2 4 8 16 32 (2*2 liên tọi)
    //TH2: Cấp số cộng
    static long bai13b(int x, int n){
        if (n == 2) { return x*x; }
        return bai10(x, n) + bai13b(x, n-2);
    } // đầu vào n là 2 4 6 8 10 ( 2 * (1->....))
    // x+x^3+x^5 + .... +x^(2n+1)
    static long bai14(int x, int n){
        if(n==1) { return x; }
        return bai10(x,n) + bai14(x,n-2);
    } // trong main dùng hàm bbai14 này thêm điều kiện if n nhập vào chia 2 dư 1 ( số lẻ mới lấy ) ( sai bắt nhập lại input ( dùng vòng lặp tạo console app đơn giản)
    // dùng hàm bai13 cũng vậy. số chẵn mới lấy
}
