
public class recursion {
    
    public static void printn(int n){
        if(n==0){
            System.out.println("end");
            return;
        }
        System.out.println(n);
        n=n-1;
        printn(n);
    }

    public static void printname(String name,int n){
        if(n==0){
            return;
        }
        System.out.println(name);
        printname(name,n-1);
    }

    public static void print1n(int cnt,int n){
        if(n==0){
            return;
        }
        System.out.println(cnt);
        print1n(cnt+1,n-1);
    }
    

    public static void printn1(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printn1(n-1);
    }

    public static void sumn(int n,int sum){
        if(n==0){
            System.out.println(sum);
            return;
        }
        sumn(n-1, n+sum);
    }

    public static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        
        return n*fact(n-1);

    }

    public static void revarray(int arr[],int p1,int p2){
        if(p1>=p2){
            return;
        }
        int temp=arr[p1];
        arr[p1]=arr[p2];
        arr[p2]=temp;
        revarray(arr, p1+1, p2-1);
    }

    public static String reverse_string(String st,String temp,int p1){
        if(p1<0){
            return temp;
        }
        temp+=st.charAt(p1);
        return reverse_string(st,temp,p1-1);
        
    }

    public static int fib(int n){
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        // printn(9);
        // printname("pranay",13);
        // sumn(20,0);
        // int a=fact(5);
        // System.out.println(a);
        // int arr[]={1,2,3,4,5,6};
        // revarray(arr, 0, 5);
        // System.out.println(Arrays.toString(arr));
        String a="Hello";
        String c="";
        String b=reverse_string(a, c, a.length()-1);
        System.out.println(b);
    }
}
