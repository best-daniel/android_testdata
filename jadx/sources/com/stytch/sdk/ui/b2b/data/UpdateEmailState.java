package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateEmailState implements B2BUIAction {
    public static final int $stable = 8;
    private final EmailState emailState;

    public UpdateEmailState(EmailState emailState) {
        emailState.getClass();
        this.emailState = emailState;
    }

    public static /* synthetic */ UpdateEmailState copy$default(UpdateEmailState updateEmailState, EmailState emailState, int i, Object obj) {
        if ((i & 1) != 0) {
            emailState = updateEmailState.emailState;
        }
        return updateEmailState.copy(emailState);
    }

    public final EmailState component1() {
        return this.emailState;
    }

    public final UpdateEmailState copy(EmailState emailState) {
        emailState.getClass();
        return new UpdateEmailState(emailState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateEmailState) && rg6.d(this.emailState, ((UpdateEmailState) obj).emailState);
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public int hashCode() {
        return this.emailState.hashCode();
    }

    public String toString() {
        return "UpdateEmailState(emailState=" + this.emailState + ")";
    }
}
