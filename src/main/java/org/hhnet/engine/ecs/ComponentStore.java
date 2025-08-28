package org.hhnet.engine.ecs;

import java.util.*;

final class ComponentStore<T extends Component> {
    private final Map<Integer, T> map = new HashMap<>();

    void set(int e, T c) {
        map.put(e, c);
    }

    T get(int e) {
        return map.get(e);
    }

    boolean has(int e) {
        return map.containsKey(e);
    }

    void remove(int e) {
        map.remove(e);
    }        
    boolean contains(int id) {
        return map.containsKey(id);
    }

    Map<Integer, T> backing() {
        return map;
    }

    Collection<Map.Entry<Integer, T>> entries() {
        return map.entrySet();
    }
}
