package com.stytch.sdk.ui.b2b.screens.passwordForgot;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class PasswordForgotScreenState {
    public static final int $stable = 8;
    private final EmailState emailState;

    public /* synthetic */ PasswordForgotScreenState(EmailState emailState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new EmailState(null, null, null, null, null, false, false, 127, null) : emailState);
    }

    public static /* synthetic */ PasswordForgotScreenState copy$default(PasswordForgotScreenState passwordForgotScreenState, EmailState emailState, int i, Object obj) {
        if ((i & 1) != 0) {
            emailState = passwordForgotScreenState.emailState;
        }
        return passwordForgotScreenState.copy(emailState);
    }

    public final EmailState component1() {
        return this.emailState;
    }

    public final PasswordForgotScreenState copy(EmailState emailState) {
        emailState.getClass();
        return new PasswordForgotScreenState(emailState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PasswordForgotScreenState) && rg6.d(this.emailState, ((PasswordForgotScreenState) obj).emailState);
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public int hashCode() {
        return this.emailState.hashCode();
    }

    public String toString() {
        return "PasswordForgotScreenState(emailState=" + this.emailState + ")";
    }

    public PasswordForgotScreenState(EmailState emailState) {
        emailState.getClass();
        this.emailState = emailState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordForgotScreenState() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
