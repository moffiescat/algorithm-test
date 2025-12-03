package SAP_test;

import java.util.Scanner;
import java.lang.Math.*;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int family = input.nextInt();
        int[] relation = new int[family];
        relation[0]=0;
        int[] generation = new int[family];
        generation[0] = 0;//第一个人是初代
        int[] detect = new int[family];
        detect[0]=1;

        int answer = family-1;
        while(answer!=0){
            for(int check=1;check<family;check++){
                if((detect[check]==0)&&(detect[relation[check]-1]==1)){
                    generation[check]=generation[relation[check]-1]+1;
                    detect[check]=1;
                    answer--;
                }
            }
        }

        int result = 0;
        int gen = 0;
        for(int check_number = family;check_number!=0;) {
            int mid = 0;
            for (int check = 0; check < family; check++) {
                if (generation[check] == gen) {
                    mid++;
                    check_number--;
                }
            }
            gen++;
            if(mid>=result){
                result=mid;
            }
        }
        System.out.print(result-1);
    }
}
