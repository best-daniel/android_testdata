package com.stytch.sdk.ui.shared.utils;

import android.text.style.CharacterStyle;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class StringResourceStyler {
    public static final StringResourceStyler INSTANCE = new StringResourceStyler();
    public static final String KEY_ARGUMENT = "arg";
    public static final String KEY_STYLE = "style";
    public static final String VALUE_BOLD = "bold";
    public static final String VALUE_BOLD_ITALIC = "bold_italic";
    public static final String VALUE_ITALIC = "italic";
    public static final String VALUE_NORMAL = "normal";
    public static final String VALUE_STRIKE = "strike";
    public static final String VALUE_UNDERLINE = "underline";

    private StringResourceStyler() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final CharacterStyle getCharacterStyle(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!str.equals(KEY_STYLE)) {
            return null;
        }
        switch (str2.hashCode()) {
            case -1178781136:
                if (str2.equals(VALUE_ITALIC)) {
                    return new StyleSpan(2);
                }
                return null;
            case -1039745817:
                if (str2.equals(VALUE_NORMAL)) {
                    return new StyleSpan(0);
                }
                return null;
            case -1026963764:
                if (str2.equals(VALUE_UNDERLINE)) {
                    return new UnderlineSpan();
                }
                return null;
            case -891985998:
                if (str2.equals(VALUE_STRIKE)) {
                    return new StrikethroughSpan();
                }
                return null;
            case 3029637:
                if (str2.equals(VALUE_BOLD)) {
                    return new StyleSpan(1);
                }
                return null;
            case 1734741290:
                if (str2.equals(VALUE_BOLD_ITALIC)) {
                    return new StyleSpan(3);
                }
                return null;
            default:
                return null;
        }
    }
}
