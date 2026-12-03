package com.stytch.sdk.ui.b2b.data;

import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum ProductComponent {
    EmailForm,
    EmailDiscoveryForm,
    OAuthButtons,
    SSOButtons,
    PasswordsEmailForm,
    PasswordEMLCombined,
    Divider;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    public final boolean isButtonComponent$sdk_release() {
        return this == OAuthButtons || this == SSOButtons;
    }

    public final boolean isInputComponent$sdk_release() {
        return this == EmailForm || this == EmailDiscoveryForm || this == PasswordsEmailForm || this == PasswordEMLCombined;
    }
}
