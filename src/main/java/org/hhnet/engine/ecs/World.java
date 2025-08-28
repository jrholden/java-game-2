package org.hhnet.engine.ecs;

import java.util.*;

public final class World {
    private final Map<Class<? extends Component>, ComponentStore<? extends Component>> stores = new HashMap<>();
    // Track live entities (optional but handy)
    private final Set<Integer> live = new HashSet<>();

    /**
     * Create a new entity and register it as live.
     */
    public Entity create() {
        Entity e = new Entity();
        live.add(e.id());
        return e;
    }

    /**
     * Remove an entity and all of its components.
     */
    public void destroy(Entity e) {
        int id = e.id();
        if (!live.remove(id)) return;
        for (ComponentStore<?> s : stores.values()) {
            s.remove(id);
        }
    }

    /**
     * Add/replace a component for an entity.
     */
    @SuppressWarnings("unchecked")
    public <T extends Component> void add(Entity e, T component) {
        requireLive(e);
        ComponentStore<T> store = (ComponentStore<T>)store(component.getClass());
        store.set(e.id(), component);
    }

    /**
     * Remove a component of the given type from an entity.
     */
    public <T extends Component> void remove(Entity e, Class<T> type) {
        var s = storeIfPresent(type);
        if (s != null) s.remove(e.id());
    }

    /**
     * Does the entity have a component of the given type?
     */
    public <T extends Component> boolean has(Entity e, Class<T> type) {
        var s = storeIfPresent(type);
        return s != null && s.contains(e.id());
    }

    /**
     * Get a component of the given type from an entity, or null.
     */
    public <T extends Component> T get(Entity e, Class<T> type) {
        var s = storeIfPresent(type);
        return (s == null) ? null : s.get(e.id());
    }

    /**
     * Read-only view mapping entityId -> component for a specific type.
     * Safe to iterate each frame; do not modify returned map.
     */
    public <T extends Component> Map<Integer, T> view(Class<T> type) {
        return Collections.unmodifiableMap(store(type).backing());
    }

    /**
     * Iterate all entities that have a component of the given type.
     */
    public <T extends Component> void forEach(Class<T> type, java.util.function.BiConsumer<Entity, T> fn) {
        var map = store(type).backing();
        for (var entry : map.entrySet()) {
            fn.accept(new EntityProxy(entry.getKey()), entry.getValue());
        }
    }

    /**
     * Remove everything.
     */
    public void clear() {
        stores.clear();
        live.clear();
    }
    // ---------- internals ----------

    private void requireLive(Entity e) {
        if (!live.contains(e.id())) {
            throw new IllegalStateException("Entity " + e + " is not live in this World");
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends Component> ComponentStore<T> store(Class<T> type) {
        return (ComponentStore<T>) stores.computeIfAbsent(type, k -> new ComponentStore<T>());
    }

    @SuppressWarnings("unchecked")
    private <T extends Component> ComponentStore<T> storeIfPresent(Class<T> type) {
        return (ComponentStore<T>) stores.get(type);
    }


    /**
     * Lightweight wrapper to avoid exposing Entity constructor when iterating views.
     */
    private static final class EntityProxy extends Entity {
        private final int id;

        EntityProxy(int id) {
            this.id = id;
        }

        @Override
        public int id() {
            return id;
        }
    }
}
