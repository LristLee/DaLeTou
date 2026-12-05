package com.daletou.calcu;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.daletou.calcu.thread.MyFuture;

public class RedBall {
    private static final int TASKS_PER_WORKER = 8;
    private final int[] redBallCount = new int[35];

    public String getRedBall(int calcuCount) {
        int workers = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        try {
            return addAndSelect(collect(submit(calcuCount, executor, workers)));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Red ball calculation interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Red ball calculation failed", e.getCause());
        } finally {
            executor.shutdownNow();
        }
    }

    static List<Future<int[]>> submit(int calcuCount, ExecutorService executor, int workers) {
        int rounds = Math.max(0, calcuCount);
        int taskCount = Math.min(Math.max(1, rounds), workers * TASKS_PER_WORKER);
        int roundsPerTask = rounds / taskCount;
        int remainder = rounds % taskCount;
        List<Future<int[]>> tasks = new ArrayList<>(taskCount);
        for (int i = 0; i < taskCount; i++) {
            int taskRounds = roundsPerTask + (i < remainder ? 1 : 0);
            tasks.add(executor.submit(new MyFuture(taskRounds)));
        }
        return tasks;
    }

    static int[] collect(List<Future<int[]>> tasks) throws InterruptedException, ExecutionException {
        int[] counts = new int[35];
        for (Future<int[]> task : tasks) {
            int[] result = task.get();
            for (int i = 0; i < counts.length; i++) {
                counts[i] += result[i];
            }
        }
        return counts;
    }

    synchronized String addAndSelect(int[] counts) {
        for (int i = 0; i < redBallCount.length; i++) {
            redBallCount[i] += counts[i];
        }

        int[] selected = Sort.findLittle(redBallCount);
        Sort.sort(selected);
        StringBuilder result = new StringBuilder();
        for (int ball : selected) {
            result.append(ball).append(" , ");
        }
        return result.toString();
    }
}
