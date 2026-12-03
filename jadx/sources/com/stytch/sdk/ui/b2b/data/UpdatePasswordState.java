package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdatePasswordState implements B2BUIAction {
    public static final int $stable = 8;
    private final PasswordState passwordState;

    public UpdatePasswordState(PasswordState passwordState) {
        passwordState.getClass();
        this.passwordState = passwordState;
    }

    public static /* synthetic */ UpdatePasswordState copy$default(UpdatePasswordState updatePasswordState, PasswordState passwordState, int i, Object obj) {
        if ((i & 1) != 0) {
            passwordState = updatePasswordState.passwordState;
        }
        return updatePasswordState.copy(passwordState);
    }

    public final PasswordState component1() {
        return this.passwordState;
    }

    public final UpdatePasswordState copy(PasswordState passwordState) {
        passwordState.getClass();
        return new UpdatePasswordState(passwordState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdatePasswordState) && rg6.d(this.passwordState, ((UpdatePasswordState) obj).passwordState);
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public int hashCode() {
        return this.passwordState.hashCode();
    }

    public String toString() {
        return "UpdatePasswordState(passwordState=" + this.passwordState + ")";
    }
}
