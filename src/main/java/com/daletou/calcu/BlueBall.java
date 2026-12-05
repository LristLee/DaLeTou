package com.daletou.calcu;

import java.util.SplittableRandom;
import java.util.concurrent.CancellationException;

public class BlueBall {
    public String getBlueBall(int count) {
        // 生成随机蓝球
        SplittableRandom random = new SplittableRandom();
        int[] bb = new int[12];
        while (count > 0) {
            if (Thread.currentThread().isInterrupted()) {
                throw new CancellationException();
            }
            int batchSize = Math.min(count, 1 << 16);
            for (int i = 0; i < batchSize; i++) {
                bb[Math.abs(random.nextInt() % 12)]++;
            }
            count -= batchSize;
        }
        
        // 找出出现次数最少的蓝球
        int minBlueBallCount = -1;
        int minBlueBallNum = -1;
        int secondBlueBallCount = -1;
        int secondBlueBallNum = -1;
        for (int i = 0; i < bb.length; i++) {
            if (-1 == minBlueBallCount) {
                minBlueBallCount = bb[i];
                minBlueBallNum = i + 1;
            }
            else if (bb[i] < minBlueBallCount) {
                secondBlueBallCount = minBlueBallCount;
                secondBlueBallNum = minBlueBallNum;
                minBlueBallCount = bb[i];
                minBlueBallNum = i + 1;
            }
            else {
                if (-1 == secondBlueBallCount) {
                    secondBlueBallCount = bb[i];
                    secondBlueBallNum = i + 1;
                }
                else if (bb[i] < secondBlueBallCount) {
                    secondBlueBallCount = bb[i];
                    secondBlueBallNum = i + 1;
                }
            }
        }
        
        return minBlueBallNum < secondBlueBallNum ? minBlueBallNum + " , " + secondBlueBallNum
            : secondBlueBallNum + " , " + minBlueBallNum;
    }
}
