package com.kakao.sdk.auth.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class IdentifyItem {
    private static final /* synthetic */ IdentifyItem[] $VALUES;
    public static final IdentifyItem BIRTHDAY;
    public static final IdentifyItem CI;
    public static final IdentifyItem NAME;
    public static final IdentifyItem PHONE_NUMBER;

    static {
        IdentifyItem identifyItem = new IdentifyItem("PHONE_NUMBER", 0);
        PHONE_NUMBER = identifyItem;
        IdentifyItem identifyItem2 = new IdentifyItem("NAME", 1);
        NAME = identifyItem2;
        IdentifyItem identifyItem3 = new IdentifyItem("CI", 2);
        CI = identifyItem3;
        IdentifyItem identifyItem4 = new IdentifyItem("BIRTHDAY", 3);
        BIRTHDAY = identifyItem4;
        $VALUES = new IdentifyItem[]{identifyItem, identifyItem2, identifyItem3, identifyItem4};
    }

    public static IdentifyItem valueOf(String str) {
        return (IdentifyItem) Enum.valueOf(IdentifyItem.class, str);
    }

    public static IdentifyItem[] values() {
        return (IdentifyItem[]) $VALUES.clone();
    }
}
