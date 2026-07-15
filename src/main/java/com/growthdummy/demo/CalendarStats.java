package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 1). */
public final class CalendarStats {

    private CalendarStats() {
    }

    public static int count(List<Calendar> items) {
        return items == null ? 0 : items.size();
    }
}
