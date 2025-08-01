package com.puma.honda.search;

import com.puma.honda.model.Puma;
import com.puma.honda.model.Honda;

import java.util.*;
import java.util.function.Predicate;

public class FilterService {
    public static List<Object> filter(List<Puma> pumas, List<Honda> hondas, int option, String color, String type) {
        List<Object> combined = new ArrayList<>();

        Predicate<Puma> pumaFilter = p -> true;
        Predicate<Honda> hondaFilter = h -> true;

        switch (option) {
            case 1:
                pumaFilter = p -> p.getColor().equalsIgnoreCase(color) && p.getType().equalsIgnoreCase(type);
                hondaFilter = h -> h.getColor().equalsIgnoreCase(color) || h.getType().equalsIgnoreCase(type);
                break;
            case 2:
                pumaFilter = p -> p.getColor().equalsIgnoreCase(color);
                hondaFilter = h -> h.getColor().equalsIgnoreCase(color);
                break;
            case 3:
                pumaFilter = p -> p.getType().equalsIgnoreCase(type);
                hondaFilter = h -> h.getType().equalsIgnoreCase(type);
                break;
        }

        SearchTask<Puma> pumaTask = new SearchTask<>(pumas, pumaFilter);
        SearchTask<Honda> hondaTask = new SearchTask<>(hondas, hondaFilter);

        Thread t1 = new Thread(pumaTask);
        Thread t2 = new Thread(hondaTask);
        t1.start(); t2.start();
        try { t1.join(); t2.join(); } catch (InterruptedException e) { e.printStackTrace(); }

        combined.addAll(pumaTask.getResult());
        combined.addAll(hondaTask.getResult());

        return combined;
    }
}