package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdatePhoneNumberState implements B2BUIAction {
    public static final int $stable = 8;
    private final PhoneNumberState phoneNumberState;

    public UpdatePhoneNumberState(PhoneNumberState phoneNumberState) {
        phoneNumberState.getClass();
        this.phoneNumberState = phoneNumberState;
    }

    public static /* synthetic */ UpdatePhoneNumberState copy$default(UpdatePhoneNumberState updatePhoneNumberState, PhoneNumberState phoneNumberState, int i, Object obj) {
        if ((i & 1) != 0) {
            phoneNumberState = updatePhoneNumberState.phoneNumberState;
        }
        return updatePhoneNumberState.copy(phoneNumberState);
    }

    public final PhoneNumberState component1() {
        return this.phoneNumberState;
    }

    public final UpdatePhoneNumberState copy(PhoneNumberState phoneNumberState) {
        phoneNumberState.getClass();
        return new UpdatePhoneNumberState(phoneNumberState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdatePhoneNumberState) && rg6.d(this.phoneNumberState, ((UpdatePhoneNumberState) obj).phoneNumberState);
    }

    public final PhoneNumberState getPhoneNumberState() {
        return this.phoneNumberState;
    }

    public int hashCode() {
        return this.phoneNumberState.hashCode();
    }

    public String toString() {
        return "UpdatePhoneNumberState(phoneNumberState=" + this.phoneNumberState + ")";
    }
}
