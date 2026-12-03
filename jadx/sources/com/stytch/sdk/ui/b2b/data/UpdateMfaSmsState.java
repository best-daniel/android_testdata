package com.stytch.sdk.ui.b2b.data;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateMfaSmsState implements B2BUIAction {
    public static final int $stable = 8;
    private final MFASMSState mfaSmsState;

    public UpdateMfaSmsState(MFASMSState mFASMSState) {
        mFASMSState.getClass();
        this.mfaSmsState = mFASMSState;
    }

    public static /* synthetic */ UpdateMfaSmsState copy$default(UpdateMfaSmsState updateMfaSmsState, MFASMSState mFASMSState, int i, Object obj) {
        if ((i & 1) != 0) {
            mFASMSState = updateMfaSmsState.mfaSmsState;
        }
        return updateMfaSmsState.copy(mFASMSState);
    }

    public final MFASMSState component1() {
        return this.mfaSmsState;
    }

    public final UpdateMfaSmsState copy(MFASMSState mFASMSState) {
        mFASMSState.getClass();
        return new UpdateMfaSmsState(mFASMSState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateMfaSmsState) && rg6.d(this.mfaSmsState, ((UpdateMfaSmsState) obj).mfaSmsState);
    }

    public final MFASMSState getMfaSmsState() {
        return this.mfaSmsState;
    }

    public int hashCode() {
        return this.mfaSmsState.hashCode();
    }

    public String toString() {
        return "UpdateMfaSmsState(mfaSmsState=" + this.mfaSmsState + ")";
    }
}
