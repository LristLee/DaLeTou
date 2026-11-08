/**
 * Project Name:DoubleColour File Name:Test.java Package Name:com.doublecolor.test Date:2019��10��8������6:19:10 Copyright
 * (c) 2019, LristLee All Rights Reserved.
 */

package com.daletou.test;

import com.daletou.calcu.DaLeTou;

import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

/**
 * ClassName:Test Function: TODO ADD FUNCTION Reason: TODO ADD REASON Date: 2019��10��8�� ����6:19:10
 *
 * @author LristLee
 */
public class Test {
    private static final DaLeTou dc = new DaLeTou();
    
    private static final Set<Integer> redSet = new HashSet<>();
    
    private static final Set<Integer> blueSet = new HashSet<>();
    
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        printResult(1);
//        printResult(1990040141);
//        printResult(1991041441);
//        printResult(2023070452);
//        printResult(1963100690);
        // printResult(2022071712);
//        printResult(2026102485);
        finalPrint();
        long endTime = System.currentTimeMillis();
        System.out.println(endTime - startTime + "ms");
    }
    
    private static void printResult(int calcuCount) {
        String res = dc.getDaLeTouBall(calcuCount);
        String[] array = res.split(",");
        redSet.add(Integer.parseInt(array[0].trim()));
        redSet.add(Integer.parseInt(array[1].trim()));
        redSet.add(Integer.parseInt(array[2].trim()));
        redSet.add(Integer.parseInt(array[3].trim()));
        redSet.add(Integer.parseInt(array[4].trim()));
        blueSet.add(Integer.parseInt(array[5].trim()));
        blueSet.add(Integer.parseInt(array[6].trim()));
        System.out.println(res);
    }
    
    private static void finalPrint() {
        StringJoiner sjr = new StringJoiner(",");
        StringJoiner sjrl = new StringJoiner(",");
        for (int i = 1; i <= 35; i++) {
            if (redSet.contains(i)) {
                sjr.add(String.valueOf(i));
            }
            else {
                sjrl.add(String.valueOf(i));
            }
        }
        System.out.println("Total red bolls:" + sjr);
        System.out.println("Lost red bolls:" + sjrl);
        
        StringJoiner sjb = new StringJoiner(",");
        StringJoiner sjbl = new StringJoiner(",");
        for (int i = 1; i <= 12; i++) {
            if (blueSet.contains(i)) {
                sjb.add(String.valueOf(i));
            }
            else {
                sjbl.add(String.valueOf(i));
            }
        }
        System.out.println("Total blue bolls:" + sjb);
        System.out.println("Lost blue bolls:" + sjbl);
    }
}
