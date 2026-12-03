package com.stytch.sdk.ui.b2b.screens.passwordReset;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class PasswordResetScreenState {
    public static final int $stable = 8;
    private final PasswordState passwordState;

    public PasswordResetScreenState(PasswordState passwordState) {
        passwordState.getClass();
        this.passwordState = passwordState;
    }

    public static /* synthetic */ PasswordResetScreenState copy$default(PasswordResetScreenState passwordResetScreenState, PasswordState passwordState, int i, Object obj) {
        if ((i & 1) != 0) {
            passwordState = passwordResetScreenState.passwordState;
        }
        return passwordResetScreenState.copy(passwordState);
    }

    public final PasswordState component1() {
        return this.passwordState;
    }

    public final PasswordResetScreenState copy(PasswordState passwordState) {
        passwordState.getClass();
        return new PasswordResetScreenState(passwordState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PasswordResetScreenState) && rg6.d(this.passwordState, ((PasswordResetScreenState) obj).passwordState);
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public int hashCode() {
        return this.passwordState.hashCode();
    }

    public String toString() {
        return "PasswordResetScreenState(passwordState=" + this.passwordState + ")";
    }
}
