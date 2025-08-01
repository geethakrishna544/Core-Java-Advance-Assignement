package com.puma.honda.search;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class SearchTask<T> implements Runnable {
    private final List<T> data;
    private final Predicate<T> filter;
    private List<T> result;

    public SearchTask(List<T> data, Predicate<T> filter) {
        this.data = data;
        this.filter = filter;
    }

    @Override
    public void run() {
        result = data.stream().filter(filter).collect(Collectors.toList());
    }

    public List<T> getResult() {
        return result;
    }
}