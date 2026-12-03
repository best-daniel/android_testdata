package com.kakao.sdk.user.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class LoginUiMode {
    private static final /* synthetic */ LoginUiMode[] $VALUES;
    public static final LoginUiMode AUTO;
    public static final LoginUiMode DARK;
    public static final LoginUiMode LIGHT;

    static {
        LoginUiMode loginUiMode = new LoginUiMode("LIGHT", 0);
        LIGHT = loginUiMode;
        LoginUiMode loginUiMode2 = new LoginUiMode("DARK", 1);
        DARK = loginUiMode2;
        LoginUiMode loginUiMode3 = new LoginUiMode("AUTO", 2);
        AUTO = loginUiMode3;
        $VALUES = new LoginUiMode[]{loginUiMode, loginUiMode2, loginUiMode3};
    }

    public static LoginUiMode valueOf(String str) {
        return (LoginUiMode) Enum.valueOf(LoginUiMode.class, str);
    }

    public static LoginUiMode[] values() {
        return (LoginUiMode[]) $VALUES.clone();
    }
}
