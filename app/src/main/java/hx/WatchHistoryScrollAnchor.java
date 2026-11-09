package hx;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;

/** Preserves the visible watch-history row when the native fragment replaces its list. */
public final class WatchHistoryScrollAnchor {
    private WatchHistoryScrollAnchor() {}

    /**
     * Replacement for the fragment's BaseQuickAdapter.n1(Collection) call. Capture the
     * visible row, perform the original data replacement, then restore that same row and
     * pixel offset if the refresh reordered the list while the user was idle.
     */
    public static void replaceData(Object fragment, Object adapter, Object rows) {
        Anchor anchor = capture(fragment, adapter);
        invokeAdapterReplace(adapter, rows);
        if (anchor == null || isScrolling(anchor.recycler)) return;
        Object layout = call(anchor.recycler, "getLayoutManager");
        if (layout == null) return;
        int target = findPosition(asList(rows), anchor.key);
        if (target < 0) target = anchor.position;
        int count = asList(rows) == null ? 0 : asList(rows).size();
        if (count <= 0) return;
        target = Math.max(0, Math.min(target, count - 1));
        if (!call(layout, "scrollToPositionWithOffset", Integer.valueOf(target), Integer.valueOf(anchor.offset)))
            call(anchor.recycler, "scrollToPosition", Integer.valueOf(target));
    }

    /** Stable identity for regression tests and list-refresh anchoring. */
    public static String stableItemKey(Object item) {
        if (item == null) return "";
        Object historical = call(item, "getHistorical");
        if (historical != null) item = historical;
        Object record = firstNonNull(call(item, "getStreamVideo"), call(item, "getUgcVideo"),
                call(item, "getVideo"), call(item, "getAudio"));
        if (record != null) item = record;
        String subject = text(item, "getSubjectId");
        String id = text(item, "getId");
        String season = text(item, "getSe");
        String episode = text(item, "getEp");
        String title = text(item, "getTitle");
        if (subject.length() == 0 && id.length() == 0 && title.length() == 0) return "";
        return subject + '|' + id + '|' + season + '|' + episode + '|' + title;
    }

    /** Returns the matching row index or -1 when a refresh removed the anchor item. */
    public static int findPosition(List<?> rows, String key) {
        if (rows == null || key == null || key.length() == 0) return -1;
        for (int i = 0; i < rows.size(); i++) {
            if (key.equals(stableItemKey(rows.get(i)))) return i;
        }
        return -1;
    }

    private static Anchor capture(Object fragment, Object adapter) {
        Object recycler = findRecyclerView(fragment);
        if (recycler == null) return null;
        Object layout = call(recycler, "getLayoutManager");
        Object data = call(layout, "findFirstVisibleItemPosition");
        if (!(data instanceof Number)) return null;
        int position = ((Number) data).intValue();
        if (position < 0) return null;
        Object child = call(layout, "findViewByPosition", Integer.valueOf(position));
        Object topValue = call(child, "getTop");
        Object padValue = call(recycler, "getPaddingTop");
        if (!(topValue instanceof Number) || !(padValue instanceof Number)) return null;
        List<?> oldRows = asList(call(adapter, "getData"));
        String key = oldRows != null && position < oldRows.size()
                ? stableItemKey(oldRows.get(position)) : "";
        return new Anchor(recycler, position,
                ((Number) topValue).intValue() - ((Number) padValue).intValue(), key);
    }

    private static boolean isScrolling(Object recycler) {
        Object state = call(recycler, "getScrollState");
        return state instanceof Number && ((Number) state).intValue() != 0;
    }

    private static Object findRecyclerView(Object fragment) {
        if (fragment == null) return null;
        Object binding = null;
        for (Class<?> c = fragment.getClass(); c != null && binding == null; c = c.getSuperclass()) {
            try {
                Method method = c.getDeclaredMethod("getMViewBinding");
                method.setAccessible(true);
                binding = method.invoke(fragment);
            } catch (Throwable ignored) {}
        }
        if (binding == null) return null;
        for (Class<?> c = binding.getClass(); c != null; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                try {
                    if (field.getType().getName().equals("androidx.recyclerview.widget.RecyclerView")) {
                        field.setAccessible(true);
                        Object value = field.get(binding);
                        if (value != null) return value;
                    }
                } catch (Throwable ignored) {}
            }
        }
        return null;
    }

    private static Object call(Object target, String name, Object... args) {
        if (target == null) return null;
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            Method[] methods = c.getDeclaredMethods();
            for (Method method : methods) {
                if (!name.equals(method.getName()) || method.getParameterTypes().length != args.length) continue;
                if (!matches(method.getParameterTypes(), args)) continue;
                try {
                    method.setAccessible(true);
                    return method.invoke(target, args);
                } catch (Throwable ignored) { return null; }
            }
        }
        try {
            for (Method method : target.getClass().getMethods()) {
                if (name.equals(method.getName()) && method.getParameterTypes().length == args.length
                        && matches(method.getParameterTypes(), args)) return method.invoke(target, args);
            }
        } catch (Throwable ignored) {}
        return null;
    }

    private static boolean call(Object target, String name, Integer first, Integer second) {
        if (target == null) return false;
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            for (Method method : c.getDeclaredMethods()) {
                if (!name.equals(method.getName()) || method.getParameterTypes().length != 2) continue;
                Class<?>[] types = method.getParameterTypes();
                if (!isInt(types[0]) || !isInt(types[1])) continue;
                try {
                    method.setAccessible(true);
                    method.invoke(target, first, second);
                    return true;
                } catch (Throwable ignored) { return false; }
            }
        }
        return false;
    }

    private static void invokeAdapterReplace(Object adapter, Object rows) {
        if (adapter == null || !(rows instanceof Collection)) return;
        for (Class<?> c = adapter.getClass(); c != null; c = c.getSuperclass()) {
            for (Method method : c.getDeclaredMethods()) {
                if (!"n1".equals(method.getName()) || method.getParameterTypes().length != 1
                        || !method.getParameterTypes()[0].isAssignableFrom(rows.getClass())) continue;
                try {
                    method.setAccessible(true);
                    method.invoke(adapter, rows);
                    return;
                } catch (Throwable t) {
                    throw new IllegalStateException("Could not update watch-history rows", t);
                }
            }
        }
        throw new IllegalStateException("Native watch-history adapter replacement method not found");
    }

    private static boolean matches(Class<?>[] types, Object[] values) {
        for (int i = 0; i < types.length; i++) {
            if (values[i] == null) continue;
            Class<?> type = types[i];
            if (type.isPrimitive()) {
                if (!(values[i] instanceof Number) && type != Boolean.TYPE && type != Character.TYPE) return false;
            } else if (!type.isAssignableFrom(values[i].getClass())) return false;
        }
        return true;
    }

    private static boolean isInt(Class<?> type) { return type == Integer.TYPE || type == Integer.class; }

    private static String text(Object target, String getter) {
        Object value = call(target, getter);
        return value == null ? "" : String.valueOf(value);
    }

    private static Object firstNonNull(Object a, Object b, Object c, Object d) {
        return a != null ? a : b != null ? b : c != null ? c : d;
    }

    @SuppressWarnings("unchecked")
    private static List<?> asList(Object value) { return value instanceof List ? (List<?>) value : null; }

    private static final class Anchor {
        final Object recycler;
        final int position;
        final int offset;
        final String key;
        Anchor(Object recycler, int position, int offset, String key) {
            this.recycler = recycler; this.position = position; this.offset = offset; this.key = key;
        }
    }

}
