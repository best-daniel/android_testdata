package com.kakao.sdk.user.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ScopeType {
    private static final /* synthetic */ ScopeType[] $VALUES;
    public static final ScopeType PRIVACY;
    public static final ScopeType SERVICE;

    static {
        ScopeType scopeType = new ScopeType("PRIVACY", 0);
        PRIVACY = scopeType;
        ScopeType scopeType2 = new ScopeType("SERVICE", 1);
        SERVICE = scopeType2;
        $VALUES = new ScopeType[]{scopeType, scopeType2};
    }

    public static ScopeType valueOf(String str) {
        return (ScopeType) Enum.valueOf(ScopeType.class, str);
    }

    public static ScopeType[] values() {
        return (ScopeType[]) $VALUES.clone();
    }
}
