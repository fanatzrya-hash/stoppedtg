package org.telegram.ui.ActionBar;

import org.telegram.ui.Components.AureliaStyle;

/** Applies Aurelia's graphite/cream palette to the stock default theme. */
public final class AureliaTheme {
    private AureliaTheme() {}

    public static void apply(int[] colors) {
        if (colors == null) return;
        put(colors, Theme.key_telegram_color, AureliaStyle.ACCENT);
        put(colors, Theme.key_telegram_color_text, AureliaStyle.ACCENT);
        put(colors, Theme.key_telegram_color_dialogsLogo, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_dialogBackgroundGray, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_dialogTextBlack, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_dialogTextLink, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogTextHint, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_dialogSearchBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_dialogSearchHint, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_dialogSearchIcon, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogSearchText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_dialogFloatingButton, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogFloatingButtonPressed, 0x30FFFFFF);
        put(colors, Theme.key_dialogFloatingIcon, AureliaStyle.SURFACE);
        put(colors, Theme.key_dialogLineProgress, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogLineProgressBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_dialogTextBlue, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogTextBlue2, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogTextBlue4, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogIcon, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_dialogGrayLine, 0x24FFFFFF);
        put(colors, Theme.key_dialogButton, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogButtonSelector, 0x20FFFFFF);
        put(colors, Theme.key_dialogCheckboxSquareBackground, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogCheckboxSquareCheck, 0xFF1C1C1E);
        put(colors, Theme.key_dialogRadioBackgroundChecked, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogRoundCheckBox, AureliaStyle.ACCENT);
        put(colors, Theme.key_dialogRoundCheckBoxCheck, 0xFF1C1C1E);

        put(colors, Theme.key_windowBackgroundWhite, AureliaStyle.SURFACE);
        put(colors, Theme.key_windowBackgroundGray, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_windowBackgroundWhiteBlackText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_windowBackgroundWhiteGrayText, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_windowBackgroundWhiteGrayText2, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_windowBackgroundWhiteHintText, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_windowBackgroundWhiteValueText, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_windowBackgroundWhiteLinkText, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText2, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText3, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText4, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText5, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText6, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueText7, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueButton, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteBlueIcon, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundWhiteInputField, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_windowBackgroundWhiteInputFieldActivated, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundChecked, 0xFF302B25);
        put(colors, Theme.key_switchTrack, 0xFF454549);
        put(colors, Theme.key_switchTrackChecked, AureliaStyle.ACCENT);
        put(colors, Theme.key_switchTrackBlue, 0xFF454549);
        put(colors, Theme.key_switchTrackBlueChecked, AureliaStyle.ACCENT);
        put(colors, Theme.key_switchTrackBlueThumb, 0xFFB7B7BC);
        put(colors, Theme.key_switchTrackBlueThumbChecked, AureliaStyle.ACCENT);
        put(colors, Theme.key_checkboxSquareBackground, AureliaStyle.ACCENT);
        put(colors, Theme.key_checkboxSquareCheck, 0xFF1C1C1E);
        put(colors, Theme.key_checkboxSquareUnchecked, 0xFF8E8E93);
        put(colors, Theme.key_radioBackgroundChecked, AureliaStyle.ACCENT);
        put(colors, Theme.key_windowBackgroundGrayShadow, 0xFF000000);
        put(colors, Theme.key_divider, 0x24FFFFFF);

        put(colors, Theme.key_actionBarDefault, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_actionBarDefaultIcon, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_actionBarDefaultTitle, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_actionBarDefaultSubtitle, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_actionBarDefaultSelector, 0x20FFFFFF);
        put(colors, Theme.key_actionBarDefaultSearch, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_actionBarDefaultSearchPlaceholder, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_actionBarDefaultSubmenuItem, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_actionBarDefaultSubmenuItemIcon, AureliaStyle.ACCENT);
        put(colors, Theme.key_actionBarDefaultSubmenuBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_actionBarDefaultSubmenuSeparator, 0x24FFFFFF);
        put(colors, Theme.key_glass_defaultIcon, AureliaStyle.ACCENT);
        put(colors, Theme.key_glass_defaultText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_glass_targetMainTabs, AureliaStyle.GLASS_FILL);
        put(colors, Theme.key_glass_tabSelected, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_glass_tabSelectedText, AureliaStyle.ACCENT);
        put(colors, Theme.key_glass_tabUnselected, AureliaStyle.TEXT_SECONDARY);

        put(colors, Theme.key_chat_wallpaper, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_chat_wallpaper_gradient_to1, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_chat_wallpaper_gradient_to2, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_chat_wallpaper_gradient_to3, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_chats_unreadCounter, AureliaStyle.ACCENT);
        put(colors, Theme.key_chats_unreadCounterText, AureliaStyle.BACKGROUND);
        put(colors, Theme.key_chats_unreadCounterMuted, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_chats_onlineCircle, AureliaStyle.ACCENT);

        put(colors, Theme.key_chat_inBubble, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_inBubbleSelected, 0xFF2A2A2D);
        put(colors, Theme.key_chat_outBubble, 0xFF8E8E93);
        put(colors, Theme.key_chat_outBubbleSelected, 0xFFA0A0A5);
        put(colors, Theme.key_chat_messageTextIn, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_chat_messageTextOut, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_inTimeText, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_chat_outTimeText, 0xFF38383A);
        put(colors, Theme.key_chat_inReplyLine, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outReplyLine, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_inQuote, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outQuote, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentCheck, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentCheckSelected, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentCheckRead, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentCheckReadSelected, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentClock, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outSentClockSelected, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_topPanelBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_messagePanelBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_messagePanelText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_chat_messagePanelHint, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_chat_messagePanelCursor, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_messagePanelIcons, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_messagePanelSend, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_messagePanelVoiceBackground, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_messagePanelVoicePressed, 0xFFE4D7C8);
        put(colors, Theme.key_chat_messagePanelVoiceDelete, 0xFF1C1C1E);
        put(colors, Theme.key_chat_messagePanelVoiceDuration, AureliaStyle.TEXT_SECONDARY);
        put(colors, Theme.key_chat_messagePanelVoiceLock, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_messagePanelVoiceLockBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_chat_recordedVoiceBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_chat_recordedVoiceProgress, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_inAudioProgress, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outAudioProgress, 0xFF1C1C1E);
        put(colors, Theme.key_chat_emojiPanelBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_emojiSearchBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_chat_emojiSearchIcon, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_searchPanelIcons, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_searchPanelText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_voipgroup_dialogBackground, AureliaStyle.SURFACE);
        put(colors, Theme.key_voipgroup_windowBackgroundWhiteInputField, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_voipgroup_windowBackgroundWhiteInputFieldActivated, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_inReactionButtonBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_chat_outReactionButtonBackground, AureliaStyle.SURFACE_RAISED);
        put(colors, Theme.key_chat_inReactionButtonText, AureliaStyle.TEXT_PRIMARY);
        put(colors, Theme.key_chat_outReactionButtonText, AureliaStyle.SURFACE);
        put(colors, Theme.key_chat_inReactionButtonTextSelected, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_outReactionButtonTextSelected, AureliaStyle.ACCENT);
        put(colors, Theme.key_chat_inDivider, 0x24FFFFFF);
        put(colors, Theme.key_chat_outDivider, 0x24FFFFFF);
    }

    private static void put(int[] colors, int key, int color) {
        if (key >= 0 && key < colors.length) colors[key] = color;
    }
}
