package org.hhnet.engine.core;

import java.util.*;
import java.util.function.Consumer;

public final class EventBus {
    private final Map<Class<?>, List<Consumer<?>>> subs = new HashMap<>();

    public synchronized <T> void on(Class<T> type, Consumer<T> cb) {
        subs.computeIfAbsent(type, k -> new ArrayList<>()).add(cb);
    }

    @SuppressWarnings("unchecked")
    public synchronized <T> void emit(T evt) {
        for (var cb : subs.getOrDefault(evt.getClass(), List.of())) ((Consumer<T>) cb).accept(evt);
    }
}
