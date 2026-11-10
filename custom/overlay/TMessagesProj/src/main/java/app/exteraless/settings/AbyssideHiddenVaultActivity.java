package app.exteraless.settings;

import tw.nekomimi.nekogram.settings.NekoPasscodeSettingsActivity;

/** Arabic-branded entry point to the existing account passcode and hidden-account controls. */
public final class AbyssideHiddenVaultActivity extends NekoPasscodeSettingsActivity {
    @Override
    protected String getActionBarTitle() {
        return "خزنة الحسابات المخفية";
    }
}
