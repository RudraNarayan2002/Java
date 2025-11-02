public class hammingDistance {
    public static void main(String[] args) {
        System.out.println(hammingDistance(1,3));
    }

    public static int hammingDistance(int x, int y) {
        int[] bin1 = new int[20];
        int[] bin2 = new int[20];

        int temp1 = x;
        int temp2 = y;

        int i = 0;
        int j = 0;

        int count = 0;

        int qou1 = 0;
        int qou2 = 0;

        while (temp1 > 0) {
            qou1 = temp1 % 2;
            bin1[i] = qou1;
            temp1 /= 2;
            i++;
        }

        while (temp2 > 0) {
            qou2 = temp2 % 2;
            bin1[j] = qou2;
            temp2 /= 2;
            j++;
        }

        for (int k = 0; k < bin1.length; k++) {
            if (bin1[k] != bin2[k]) count++;
        }

        return count;
    }
}
