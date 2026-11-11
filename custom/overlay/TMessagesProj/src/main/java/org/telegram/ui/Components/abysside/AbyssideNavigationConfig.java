package org.telegram.ui.Components.abysside;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class AbyssideNavigationConfig {
    public static final int SLOT_COUNT = 6;

    private static final String PREFERENCES = "abysside_navigation";
    private static final String KEY_ACTIONS = "slot_actions_v1";

    private AbyssideNavigationConfig() {
    }

    public static List<AbyssideNavigationAction> load(
            Context context,
            boolean contactsVisible,
            boolean feedVisible,
            boolean callsVisible
    ) {
        if (context == null) {
            return defaultActions(contactsVisible, feedVisible, callsVisible);
        }
        SharedPreferences preferences = context.getSharedPreferences(
                PREFERENCES, Context.MODE_PRIVATE);
        List<AbyssideNavigationAction> stored = decode(
                preferences.getString(KEY_ACTIONS, null));
        if (isValid(stored)) {
            return Collections.unmodifiableList(stored);
        }
        return defaultActions(contactsVisible, feedVisible, callsVisible);
    }

    public static boolean save(
            Context context,
            List<AbyssideNavigationAction> actions
    ) {
        if (context == null || !isValid(actions)) {
            return false;
        }
        JSONArray json = new JSONArray();
        for (AbyssideNavigationAction action : actions) {
            json.put(action.getId());
        }
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_ACTIONS, json.toString())
                .apply();
        return true;
    }

    public static boolean reset(Context context) {
        if (context == null) {
            return false;
        }
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_ACTIONS)
                .apply();
        return true;
    }

    public static List<AbyssideNavigationAction> defaultActions(
            boolean contactsVisible,
            boolean feedVisible,
            boolean callsVisible
    ) {
        ArrayList<AbyssideNavigationAction> actions = new ArrayList<>(SLOT_COUNT);
        actions.add(AbyssideNavigationAction.CHATS);
        if (feedVisible) {
            actions.add(AbyssideNavigationAction.FEED);
        } else if (contactsVisible) {
            actions.add(AbyssideNavigationAction.CONTACTS);
        } else {
            // Keep Contacts available as a direct destination even when its
            // native ViewPager page is hidden by current application settings.
            actions.add(AbyssideNavigationAction.CONTACTS);
        }
        actions.add(callsVisible
                ? AbyssideNavigationAction.CALLS
                : AbyssideNavigationAction.SETTINGS);
        actions.add(AbyssideNavigationAction.PROFILE);
        actions.add(AbyssideNavigationAction.SAVED);
        actions.add(AbyssideNavigationAction.ARCHIVE);
        return Collections.unmodifiableList(actions);
    }

    public static List<AbyssideNavigationAction> allActions() {
        return AbyssideNavigationAction.all();
    }

    public static boolean isValid(List<AbyssideNavigationAction> actions) {
        if (actions == null || actions.size() != SLOT_COUNT) {
            return false;
        }
        Set<AbyssideNavigationAction> unique = new HashSet<>();
        for (AbyssideNavigationAction action : actions) {
            if (action == null || !unique.add(action)) {
                return false;
            }
        }
        return true;
    }

    private static List<AbyssideNavigationAction> decode(String encoded) {
        if (encoded == null || encoded.trim().isEmpty()) {
            return null;
        }
        try {
            JSONArray json = new JSONArray(encoded);
            if (json.length() != SLOT_COUNT) {
                return null;
            }
            ArrayList<AbyssideNavigationAction> actions =
                    new ArrayList<>(SLOT_COUNT);
            for (int i = 0; i < json.length(); i++) {
                AbyssideNavigationAction action =
                        AbyssideNavigationAction.fromId(json.optString(i, null));
                if (action == null || actions.contains(action)) {
                    return null;
                }
                actions.add(action);
            }
            return actions;
        } catch (JSONException | RuntimeException error) {
            return null;
        }
    }
}
