package com.stytch.sdk.ui.b2b.screens.passwordAuthenticate;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class PasswordAuthenticateScreenState {
    public static final int $stable = 8;
    private final EmailState emailState;
    private final PasswordState passwordState;

    public /* synthetic */ PasswordAuthenticateScreenState(EmailState emailState, PasswordState passwordState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new EmailState(null, null, null, null, null, false, false, 127, null) : emailState, (i & 2) != 0 ? new PasswordState(null, null, false, null, 0, false, null, null, 255, null) : passwordState);
    }

    public static /* synthetic */ PasswordAuthenticateScreenState copy$default(PasswordAuthenticateScreenState passwordAuthenticateScreenState, EmailState emailState, PasswordState passwordState, int i, Object obj) {
        if ((i & 1) != 0) {
            emailState = passwordAuthenticateScreenState.emailState;
        }
        if ((i & 2) != 0) {
            passwordState = passwordAuthenticateScreenState.passwordState;
        }
        return passwordAuthenticateScreenState.copy(emailState, passwordState);
    }

    public final EmailState component1() {
        return this.emailState;
    }

    public final PasswordState component2() {
        return this.passwordState;
    }

    public final PasswordAuthenticateScreenState copy(EmailState emailState, PasswordState passwordState) {
        emailState.getClass();
        passwordState.getClass();
        return new PasswordAuthenticateScreenState(emailState, passwordState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordAuthenticateScreenState)) {
            return false;
        }
        PasswordAuthenticateScreenState passwordAuthenticateScreenState = (PasswordAuthenticateScreenState) obj;
        return rg6.d(this.emailState, passwordAuthenticateScreenState.emailState) && rg6.d(this.passwordState, passwordAuthenticateScreenState.passwordState);
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public int hashCode() {
        return this.passwordState.hashCode() + (this.emailState.hashCode() * 31);
    }

    public String toString() {
        return "PasswordAuthenticateScreenState(emailState=" + this.emailState + ", passwordState=" + this.passwordState + ")";
    }

    public PasswordAuthenticateScreenState(EmailState emailState, PasswordState passwordState) {
        emailState.getClass();
        passwordState.getClass();
        this.emailState = emailState;
        this.passwordState = passwordState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordAuthenticateScreenState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
