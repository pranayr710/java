// public class patterns {
//     public static void main(String[] args) {
//         for(int i=4;i>0;i--){
//             for(int j=i;j>0;j--){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }



// public class patterns{
//     public static void main(String[] args) {
//         int n=5;
//         for(int i=0;i<5;i++){
//             for(int j=0;j<n-i;j++){
//                 System.out.print(" ");
//             }
//             for(int k=(2*i)+1;k>0;k--){
//                 System.out.print("*");
//             }
//             for(int j=n-i;j>0;j--){
//                 System.out.print(" ");
//             }
//             System.out.println();
//         }
//     }
// }


// public class patterns{
//     public static void main(String[] args) {
//         int a=5;
//         for(int i=0;i<5;i++){
//             for(int j=0;j<a-i;j++){
//                 System.out.print(" ");
//             }
//             for(int k=(2*i)+1;k>0;k--){
//                 System.out.print("*");
//             }
//             for(int j=a-i;j>0;j--){
//                 System.out.print(" ");
//             }
//             System.out.println();
//         }
    
//         int n=5;
//         for(int i=0;i<5;i++){
//             for(int j=0;j<i+1;j++){
//                 System.out.print(" ");
//             }
//             for(int k=(2*n)-1;k>0;k--){
//                 System.out.print("*");
//             }
//             for(int j=n-i;j>0;j--){
//                 System.out.print(" ");
//             }
//             System.out.println();
//             n--;
//         }
//     }
// }




// public class patterns {
//     public static void main(String[] args) {
//         int st=0;
//         for(int i=0;i<5;i++){
//             if(i%2==0){
//                 st=1;
//             }
//             for(int j=0;j<=i;j++){
//                 System.out.print(st);
//                 st=1-st;
//             }
//             System.out.println();
//         }
//     }
// }


// public class patterns{
//     public static void main(String[] args) {
//         int cnt=1;
//         for(int i=0;i<5;i++){
//             for(int j=0;j<=i;j++){
//                 System.out.print(cnt++ + " ");
//             }
//             System.out.println();
//         }
//     }
// }




// class Solution {
//     // Function to print hollow square pattern
//     public void pattern21(int n) {
//         // Outer loop for rows
//         for (int i = 0; i < n; i++) {
//             // Inner loop for columns
//             for (int j = 0; j < n; j++) {
//                 // Print star if it's a border cell
//                 if (i == 0 || j == 0 || i == n - 1 || j == n - 1)
//                     System.out.print("*");
//                 // Print space otherwise
//                 else
//                     System.out.print(" ");
//             }
//             // Move to next line after each row
//             System.out.println();
//         }
//     }
// }

<<<<<<< HEAD
public class patterns {
    public static void main(String[] args) {
        // Create solution object
        Solution sol = new Solution();
        // Define N
        int N = 5;
        // Call pattern function
        sol.pattern21(N);
    }
}


class patterns {
=======
// public class patterns {
//     public static void main(String[] args) {
//         // Create solution object
//         Solution sol = new Solution();
//         // Define N
//         int N = 5;
//         // Call pattern function
//         sol.pattern21(N);
//     }
// }



class Solution {
>>>>>>> e9a4c4b (initialcommit)
    // Function to print concentric square number pattern
    public void pattern22(int n) {
        // Outer loop for rows
        for (int i = 0; i < 2 * n - 1; i++) {
            // Inner loop for columns
            for (int j = 0; j < 2 * n - 1; j++) {
                // Calculate distance from top
                int top = i;
                // Calculate distance from left
                int left = j;
                // Calculate distance from bottom
                int bottom = (2 * n - 2) - i;
                // Calculate distance from right
                int right = (2 * n - 2) - j;

                // Take the minimum of all four distances
                int minDist = Math.min(Math.min(top, bottom), Math.min(left, right));

                // Print number (starts with n at border, decreases inside)
                System.out.print((n - minDist) + " ");
            }
            // Move to the next row
            System.out.println();
        }
    }
}

<<<<<<< HEAD
=======
>>>>>>> e9a4c4b (initialcommit)
    public static void main(String[] args) {
        // Create object of Solution class
        Solution sol = new Solution();

        // Define size of pattern
        int N = 5;

        // Call pattern function
        sol.pattern22(N);
    }
}
<<<<<<< HEAD
=======

>>>>>>> e9a4c4b (initialcommit)
