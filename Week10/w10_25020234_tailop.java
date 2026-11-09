import java.util.Scanner;

class timMaxMin {
    static int[] timMaxMin(int[] a, int l, int r) {
        if (l==r) {
            return new int[] {a[l], a[r]};
        }
        if (r==l+1) {
            if (a[l]>a[r]) {
                return new int[] {a[l], a[r]};
            } else {
                return new int[] {a[r], a[l]};
            }
        }
        // Chia thanh 2 nua
        int mid = (l+r)/2;
        int[] left = timMaxMin(a,l,mid);
        int[] right = timMaxMin(a,mid+1,r);

        // Tri
        int mx = Math.max(left[0], right[0]);
        int mn = Math.min(left[1], right[1]);

        return new int[] {mx, mn};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Nhap " + n + " so nguyen: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int[] kq = timMaxMin(a, 0, n - 1);
        System.out.println("Max = " + kq[0]);
        System.out.println("Min = " + kq[1]);
        sc.close();
    }
}