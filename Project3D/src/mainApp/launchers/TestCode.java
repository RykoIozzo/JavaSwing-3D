package mainApp.launchers;

import java.util.ArrayList;
import java.util.HashMap;

public class TestCode {

    public static void main(String[] args){
       int sum = 0;
       int n = 22;

        for( int i = 1; i <= n; i++ ) {
            for( int j = 1; j <= i * i; j++ ) {
                if( j % i == 0) {
                    for( int k = 0; k < j; k++ ) {
                        sum++;
                    }
                }
            }
        }

        System.out.println(sum);
    }

}
