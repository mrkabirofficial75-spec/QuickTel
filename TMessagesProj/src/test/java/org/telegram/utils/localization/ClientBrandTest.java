package org.telegram.utils.localization;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ClientBrandTest {
    @Test public void keepsBrandAcrossLanguagePacks() {
        assertEquals("Quick Tel", ClientBrand.localize("AppNameBeta", "Telegram Beta"));
        assertEquals("پیام در Quick Tel", ClientBrand.localize("Message", "پیام در تلگرام"));
        assertEquals("Quick Tel %1$s", ClientBrand.localize("Version", "QuickTel %1$s"));
    }

    @Test public void keepsTargetsAndAttribution() {
        assertEquals("Quick Tel https://t.me/Telegram @Telegram", ClientBrand.localize("Link", "Telegram https://t.me/Telegram @Telegram"));
        assertEquals("Telegram Terms", ClientBrand.localize("PrivacyPolicyAndTerms", "Telegram Terms"));
        assertEquals("Telegram API", ClientBrand.localize("QuickTelAttribution", "Telegram API"));
    }
}
