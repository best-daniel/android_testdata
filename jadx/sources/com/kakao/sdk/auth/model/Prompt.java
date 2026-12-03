package com.kakao.sdk.auth.model;

import defpackage.jva;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Prompt {
    private static final /* synthetic */ Prompt[] $VALUES;

    @jva("cert")
    public static final Prompt CERT;

    @jva("create")
    public static final Prompt CREATE;

    @jva("login")
    public static final Prompt LOGIN;

    @jva("select_account")
    public static final Prompt SELECT_ACCOUNT;

    static {
        Prompt prompt = new Prompt("LOGIN", 0);
        LOGIN = prompt;
        Prompt prompt2 = new Prompt("CREATE", 1);
        CREATE = prompt2;
        Prompt prompt3 = new Prompt("SELECT_ACCOUNT", 2);
        SELECT_ACCOUNT = prompt3;
        Prompt prompt4 = new Prompt("CERT", 3);
        CERT = prompt4;
        $VALUES = new Prompt[]{prompt, prompt2, prompt3, prompt4};
    }

    public static Prompt valueOf(String str) {
        return (Prompt) Enum.valueOf(Prompt.class, str);
    }

    public static Prompt[] values() {
        return (Prompt[]) $VALUES.clone();
    }
}
