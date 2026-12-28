package com.orangopontotango.scrollbindings;

import java.util.LinkedList;

public class DebugEntryCps {
    private static final long WINDOW_MS = 1000;

    private static final LinkedList<Long> leftClicks = new LinkedList<>();
    private static final LinkedList<Long> rightClicks = new LinkedList<>();
    private static final LinkedList<Long> scrollUps = new LinkedList<>();
    private static final LinkedList<Long> scrollDowns = new LinkedList<>();

    public static void recordLeftClick() {
        leftClicks.add(System.currentTimeMillis());
    }

    public static void recordRightClick() {
        rightClicks.add(System.currentTimeMillis());
    }

    public static void recordScrollUp() {
        scrollUps.add(System.currentTimeMillis());
    }

    public static void recordScrollDown() {
        scrollDowns.add(System.currentTimeMillis());
    }
}
