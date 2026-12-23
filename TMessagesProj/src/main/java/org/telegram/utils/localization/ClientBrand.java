package org.telegram.utils.localization;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Only apply to language-pack templates before inserting message or account data. */
final class ClientBrand {
    private static final Pattern PROTECTED = Pattern.compile(
            "^(Tos|QuickTelAttribution|AccountFrozen|SponsoredMessageInfo|BotWebAppDisclaimer|ProfileUnofficial|SessionsListInfo|SubscribeToPremiumOfficial)|ProfileBotOpenAppInfoOwner|SpeechToTextPrivacyModels|WalletFeePaidByTelegram|WalletRecoveryPhraseSupportWarning|AskAQuestionInfo|DidNotGetTheCodeInfo|NotificationUnrecognizedDevice|SecretWebPageInfo|PrivacyCallsP2PHelp|SyncContactsDeleteText|SecretLinkPreviewAlert|AgeVerificationTextGB|Boosting.*Winners|Passport|TermsOfService|SupportWarning|PrivacyPolicy|Disclaimer|Terms|Policy|License|Copyright|Disclaimer|Attribution",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern NAME = Pattern.compile(
            "(https?://[^\\s<>]+|tg://[^\\s<>]+)|(?<![A-Za-z0-9_@/])(?:Telegram(?: Beta|-bèta)?|QuickTel|تلگرام|تليجرام|تيليجرام|تيليغرام|تلغرام|텔레그램|Телеграмм?(?:а|е|у|ом)?|電報|电报)(?![A-Za-z0-9_]|\\.[A-Za-z])");

    static String localize(String key, String template) {
        if ("AppName".equals(key) || "AppNameBeta".equals(key) || "Page1Title".equals(key)) {
            return "Quick Tel";
        }
        if (template == null || PROTECTED.matcher(key).find()) {
            return template;
        }
        Matcher m = NAME.matcher(template);
        StringBuffer result = null;
        while (m.find()) {
            if (m.group(1) == null) {
                if (result == null) result = new StringBuffer();
                m.appendReplacement(result, "Quick Tel");
            }
        }
        return result == null ? template : m.appendTail(result).toString();
    }
}
