/**
 * Project Name:DoubleColour
 * File Name:MyFuture.java
 * Package Name:com.doublecolor.calcu.thread
 * Date:2019年10月20日下午6:00:11
 * Copyright (c) 2019, LristLee All Rights Reserved.
 *
 */

package com.daletou.calcu.thread;

import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/**
 * ClassName:MyFuture Function: TODO ADD FUNCTION Reason: TODO ADD REASON Date: 2019年10月20日 下午6:00:11
 *
 * @author LristLee
 * @version
 * @see
 */
public class MyFuture implements Callable<int[]> {
    private int calcuCount;
    
    private int[] redBallCount = new int[35];
    
    private Set<Integer> redSet = new TreeSet<Integer>();
    
    public MyFuture(int calcuCount) {
        this.calcuCount = calcuCount;
    }
    
    @Override
    public int[] call() {
        // 随机红球
        int tempRedCalcuCount = calcuCount;
        Random random = new Random();
        // System.out.println("线程：" + Thread.currentThread().getId() + "开始执行");
        // long startTime = System.currentTimeMillis();
        while (tempRedCalcuCount > 0) {
            while (redSet.size() <= 5) {
                redSet.add(Math.abs(random.nextInt() % 35) + 1);
            }
            for (Integer e : redSet) {
                redBallCount[e - 1]++;
            }
            redSet.clear();
            tempRedCalcuCount--;
        }
        // System.out.println(
        // "线程：" + Thread.currentThread().getId() + "执行结束，耗时：" + (System.currentTimeMillis() - startTime) + "ms");
        
        return redBallCount;
    }
    
}
