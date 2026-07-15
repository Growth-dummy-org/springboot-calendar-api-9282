package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CalendarService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Calendar> items = new ArrayList<>();
    private long seq = 0;

    public List<Calendar> findAll() {
        return items;
    }

    public Calendar create(String name) {
        Calendar item = new Calendar(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Calendar item) {
        System.out.println("created calendar " + item.getId());
    }
}
