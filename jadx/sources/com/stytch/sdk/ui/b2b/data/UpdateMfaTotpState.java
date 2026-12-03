package com.stytch.sdk.ui.b2b.data;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateMfaTotpState implements B2BUIAction {
    public static final int $stable = 8;
    private final MFATOTPState mfaTotpState;

    public UpdateMfaTotpState(MFATOTPState mFATOTPState) {
        mFATOTPState.getClass();
        this.mfaTotpState = mFATOTPState;
    }

    public static /* synthetic */ UpdateMfaTotpState copy$default(UpdateMfaTotpState updateMfaTotpState, MFATOTPState mFATOTPState, int i, Object obj) {
        if ((i & 1) != 0) {
            mFATOTPState = updateMfaTotpState.mfaTotpState;
        }
        return updateMfaTotpState.copy(mFATOTPState);
    }

    public final MFATOTPState component1() {
        return this.mfaTotpState;
    }

    public final UpdateMfaTotpState copy(MFATOTPState mFATOTPState) {
        mFATOTPState.getClass();
        return new UpdateMfaTotpState(mFATOTPState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateMfaTotpState) && rg6.d(this.mfaTotpState, ((UpdateMfaTotpState) obj).mfaTotpState);
    }

    public final MFATOTPState getMfaTotpState() {
        return this.mfaTotpState;
    }

    public int hashCode() {
        return this.mfaTotpState.hashCode();
    }

    public String toString() {
        return "UpdateMfaTotpState(mfaTotpState=" + this.mfaTotpState + ")";
    }
}
