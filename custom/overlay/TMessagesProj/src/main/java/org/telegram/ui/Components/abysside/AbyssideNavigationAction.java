package org.telegram.ui.Components.abysside;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum AbyssideNavigationAction {
    CHATS("chats"),
    CONTACTS("contacts"),
    FEED("feed"),
    CALLS("calls"),
    SETTINGS("settings"),
    PROFILE("profile"),
    SAVED("saved"),
    ARCHIVE("archive"),
    PLUGINS("plugins");

    private final String id;

    AbyssideNavigationAction(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public static AbyssideNavigationAction fromId(String id) {
        if (id == null) {
            return null;
        }
        for (AbyssideNavigationAction action : values()) {
            if (action.id.equals(id)) {
                return action;
            }
        }
        return null;
    }

    public static List<AbyssideNavigationAction> all() {
        return Collections.unmodifiableList(Arrays.asList(values()));
    }
}
