
class Solution {
    public ArrayList<Integer> nextPalindrome(int[] arr) {
        int n = arr.length;

        int[] a = arr.clone();

        // Step 1: Mirror left half to right half
        for (int i = 0; i < n / 2; i++) {
            a[n - 1 - i] = a[i];
        }

        // Step 2: Compare mirrored number with original
        boolean greater = false;

        for (int i = 0; i < n; i++) {
            if (a[i] > arr[i]) {
                greater = true;
                break;
            }
            if (a[i] < arr[i]) {
                break;
            }
        }

        // Step 3: If not greater, increment middle
        if (!greater) {
            int i = (n - 1) / 2;
            int j = n / 2;

            while (i >= 0 && a[i] == 9) {
                a[i] = 0;
                a[j] = 0;
                i--;
                j++;
            }

            if (i >= 0) {
                a[i]++;
                a[j] = a[i];
            } else {
                // All digits were 9
                a = new int[n + 1];
                a[0] = 1;
                a[n] = 1;
            }
        }

        // Step 4: Convert array to ArrayList
        ArrayList<Integer> result = new ArrayList<>();

        for (int digit : a) {
            result.add(digit);
        }

        return result;
    }
}
