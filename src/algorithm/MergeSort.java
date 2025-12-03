package algorithm;

import java.io.*;

public class MergeSort {
    public static int MaxN = 500;
    public static int[] arr = new int[MaxN];
    public static int[] help = new int[MaxN];

    public static int n;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while(in.nextToken() != StreamTokenizer.TT_EOF){
            n = (int)in.nval;
            for(int i = 0;i < n;i++){
                in.nextToken();
                arr[i] = (int)in.nval;
            }
            mergesort2();
            out.print(arr[0]);
            for(int i = 1;i < n;i++){
                out.print(" " + arr[i]);
            }
            out.println();
        }
        out.flush();
        out.close();
    }

    public static void mergesort1(int l,int  r){//递归处理方法
        if(l == r){
            return ;
        }
        int m = (l + r) / 2;
        mergesort1(l,m);
        mergesort1(m+1,r);
        merge(l,m,r);
    }

    public static void mergesort2(){//非递归处理方法
        for(int l,m,r,step = 1;step < n;step <<= 1){
            l = 0;
            while(l < n){
                m = l + step - 1;
                if(m + 1 >= n){break;}
                r = Math.min(l + (step << 1) - 1,n - 1);
                //l...m m+1...r
                //              l...m m+1...r
                merge(l,m,r);
                l = r + 1;
            }
        }
    }

    //merge的核心是将两个不同分段的数组按一定次序排列到help数组，再返回原数组
    public static void merge(int l,int m,int r){
        int i = l;
        int a = l;
        int b = m + 1;
        while(a <= m && b <= r){
            help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
        }
        while(a <= m){
            help[i++] = arr[a++];
        }
        while(b <= r){
            help[i++] = arr[b++];
        }
        for(i = l;i <= r;i++){
            arr[i] = help[i];
        }
    }
}
