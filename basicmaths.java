public class basicmaths {
    
    public static int countdig(int num){
        int cnt=0;
        while(num>0){
            num=num/10;
            cnt++;
        }
        return  cnt;
    }

    public static int reversenum(int num){
        int number=0;
        while(num!=0){
            number=number*10;
            number+=(num%10);
            num=num/10;
        }
        return number;
    }


    public static boolean palim(int num){
        int a=reversenum(num);
        if(a==num){
            return true;
        }
        return false;
    }

    public static int amstrongnum(int num){
        int dig=countdig(num);
        int ts=0;
        while(num>0){
            int sum=(int)Math.pow((num%10), dig);
            ts+=sum;
            num=num/10;
        }
        return ts;
    }

    public static int divisor(int num){
        int cnt=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                System.out.println(i+" is a divisor of"+num);
                cnt++;
            }
        }
        return cnt;
    }

    public static boolean isprime(int num){
        if(num<2){
            return  false;
        }
        int a = divisor(num);
        if(a>2){
            return false;
        }
        return true;
    }


    // public static int gcd(int num1,int num2){
    //     int min=Math.min(num1, num1);
    //     int gcd=1;
    //     for(int i=min;i>0;i--){
    //         if((num1%i==0) && (num2%i==0)){
    //             gcd=i;
    //             break;
    //         }
    //     }
    //     return gcd;
    // }


    // gcd(a,b)=gcd(a%b,b) where a>b
    public static void gcd1(int num1,int num2){
        while(num1>0 && num2>0){
            if(num1>num2){
                num1=num1%num2;
            }
            else{
                num2=num2%num1;
            }
            if(num1==0){
                System.out.println(num2);
            }
            else{
                System.out.println(num1);
            }
        }
    }


    public static void main(String[] args) {
        int a =countdig(987645102);
        // System.out.println(a);
        System.out.println(reversenum(12345));
        
        System.out.println(palim(1221));
        int n=123;
        int b=amstrongnum(n);
        if(b==n){
            System.out.println("amstrong");
        }
        else{
            System.out.println("not an amstrong");
        }
        divisor(15);
        System.out.println(isprime(6));

        gcd1(10, 20);

    }
}
