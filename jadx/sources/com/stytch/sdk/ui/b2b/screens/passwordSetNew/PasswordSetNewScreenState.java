package com.stytch.sdk.ui.b2b.screens.passwordSetNew;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class PasswordSetNewScreenState {
    public static final int $stable = 8;
    private final EmailState emailState;

    public PasswordSetNewScreenState(EmailState emailState) {
        emailState.getClass();
        this.emailState = emailState;
    }

    public static /* synthetic */ PasswordSetNewScreenState copy$default(PasswordSetNewScreenState passwordSetNewScreenState, EmailState emailState, int i, Object obj) {
        if ((i & 1) != 0) {
            emailState = passwordSetNewScreenState.emailState;
        }
        return passwordSetNewScreenState.copy(emailState);
    }

    public final EmailState component1() {
        return this.emailState;
    }

    public final PasswordSetNewScreenState copy(EmailState emailState) {
        emailState.getClass();
        return new PasswordSetNewScreenState(emailState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PasswordSetNewScreenState) && rg6.d(this.emailState, ((PasswordSetNewScreenState) obj).emailState);
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public int hashCode() {
        return this.emailState.hashCode();
    }

    public String toString() {
        return "PasswordSetNewScreenState(emailState=" + this.emailState + ")";
    }
}
