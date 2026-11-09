package app.exteraless.settings;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import tw.nekomimi.nekogram.NekoConfig;
import tw.nekomimi.nekogram.config.ConfigItem;
import xyz.nextalone.nagram.NaConfig;

/** Reports duplicate configuration keys without changing either client's settings. */
public final class AureliaConfigConflicts {
    private AureliaConfigConflicts() {}

    private static final class Entry {
        final String owner;
        final ConfigItem item;

        Entry(String owner, ConfigItem item) {
            this.owner = owner;
            this.item = item;
        }
    }

    public static List<String> scan() {
        Map<String, List<Entry>> byKey = new LinkedHashMap<>();
        collectNeko(byKey);
        collectNa(byKey);

        List<String> conflicts = new ArrayList<>();
        for (Map.Entry<String, List<Entry>> group : byKey.entrySet()) {
            List<Entry> distinct = new ArrayList<>();
            for (Entry entry : group.getValue()) {
                boolean seen = false;
                for (Entry prior : distinct) {
                    if (prior.item == entry.item) {
                        seen = true;
                        break;
                    }
                }
                if (!seen) distinct.add(entry);
            }
            if (distinct.size() > 1) {
                StringBuilder line = new StringBuilder(group.getKey()).append(": ");
                String firstValue = String.valueOf(distinct.get(0).item.value);
                boolean valuesMatch = true;
                for (int i = 0; i < distinct.size(); i++) {
                    if (i > 0) line.append(" / ");
                    Entry entry = distinct.get(i);
                    String value = String.valueOf(entry.item.value);
                    line.append(entry.owner).append(" = ").append(value);
                    if (!firstValue.equals(value)) valuesMatch = false;
                }
                if (valuesMatch) {
                    line.append("\n  Совет: значения совпадают; сохраните текущее значение и после проверки оставьте один переключатель.");
                } else {
                    line.append("\n  Совет: значения расходятся; ничего не сбрасывайте автоматически, сначала выберите один источник после проверки поведения.");
                }
                conflicts.add(line.toString());
            }
        }
        return conflicts;
    }

    private static void add(Map<String, List<Entry>> map, String owner, ConfigItem item) {
        if (item == null || item.getKey() == null) return;
        map.computeIfAbsent(item.getKey(), key -> new ArrayList<>()).add(new Entry(owner, item));
    }

    private static void collectNeko(Map<String, List<Entry>> map) {
        for (Field field : NekoConfig.class.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || !ConfigItem.class.isAssignableFrom(field.getType())) {
                continue;
            }
            try {
                field.setAccessible(true);
                add(map, "NekoConfig." + field.getName(), (ConfigItem) field.get(null));
            } catch (Throwable ignored) {
                // A field inaccessible on this Android runtime is skipped, never modified.
            }
        }
    }

    private static void collectNa(Map<String, List<Entry>> map) {
        Object instance = NaConfig.INSTANCE;
        if (instance == null) return;
        for (Method method : instance.getClass().getDeclaredMethods()) {
            if (method.getParameterTypes().length != 0
                    || !ConfigItem.class.isAssignableFrom(method.getReturnType())
                    || !method.getName().startsWith("get")) {
                continue;
            }
            try {
                method.setAccessible(true);
                add(map, "NaConfig." + method.getName(), (ConfigItem) method.invoke(instance));
            } catch (Throwable ignored) {
                // Keep scanning other settings; this diagnostic must never affect app behavior.
            }
        }
    }
}
