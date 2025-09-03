package id.co.bcadigital.service;

import id.co.bcadigital.model.Sheet;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class SheetService {

    private final ConcurrentHashMap<Integer, Sheet> sheetConcurrentHashMap = new ConcurrentHashMap<>();
    private final AtomicInteger key = new AtomicInteger(1);

    public void put(Sheet sheet) {
        int assignedKey = key.getAndIncrement();
        sheetConcurrentHashMap.put(assignedKey, sheet);
    }

    public void printAll() {
        if (sheetConcurrentHashMap.isEmpty()) {
            System.out.println("Sheet kosong");
        } else {
            sheetConcurrentHashMap.forEach((key, value) -> System.out.println("Nomor: " + key + ", Data: " + value));
        }
    }

}
