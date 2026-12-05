/**
 * Project Name:DoubleColour
 * File Name:MyFuture.java
 * Package Name:com.doublecolor.calcu.thread
 * Date:2019年10月20日下午6:00:11
 * Copyright (c) 2019, LristLee All Rights Reserved.
 *
 */

package com.daletou.calcu.thread;

import java.util.SplittableRandom;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/**
 * ClassName:MyFuture Function: TODO ADD FUNCTION Reason: TODO ADD REASON Date: 2019年10月20日 下午6:00:11
 *
 * @author LristLee
 * @version
 * @see
 */
public class MyFuture implements Callable<int[]> {
    private final int calcuCount;
    
    private final int[] redBallCount = new int[35];
    
    public MyFuture(int calcuCount) {
        this.calcuCount = calcuCount;
    }
    
    @Override
    public int[] call() {
        SplittableRandom random = new SplittableRandom();
        for (int round = 0; round < calcuCount; round++) {
            if ((round & 0xffff) == 0 && Thread.currentThread().isInterrupted()) {
                throw new CancellationException();
            }
            // 35 个号码的出现状态可以用一个 long 记录，每轮抽满 6 个不同号码。
            long drawn = 0;
            for (int picked = 0; picked < 6; picked++) {
                int ball;
                long bit;
                do {
                    ball = Math.abs(random.nextInt() % 35);
                    bit = 1L << ball;
                } while ((drawn & bit) != 0);
                drawn |= bit;
                redBallCount[ball]++;
            }
        }
        return redBallCount;
    }
    
}
