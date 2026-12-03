package com.stytch.sdk.ui.b2b.data;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateMfaPrimaryInfoState implements B2BUIAction {
    public static final int $stable = 8;
    private final MFAPrimaryInfoState mfaPrimaryInfoState;

    public UpdateMfaPrimaryInfoState(MFAPrimaryInfoState mFAPrimaryInfoState) {
        mFAPrimaryInfoState.getClass();
        this.mfaPrimaryInfoState = mFAPrimaryInfoState;
    }

    public static /* synthetic */ UpdateMfaPrimaryInfoState copy$default(UpdateMfaPrimaryInfoState updateMfaPrimaryInfoState, MFAPrimaryInfoState mFAPrimaryInfoState, int i, Object obj) {
        if ((i & 1) != 0) {
            mFAPrimaryInfoState = updateMfaPrimaryInfoState.mfaPrimaryInfoState;
        }
        return updateMfaPrimaryInfoState.copy(mFAPrimaryInfoState);
    }

    public final MFAPrimaryInfoState component1() {
        return this.mfaPrimaryInfoState;
    }

    public final UpdateMfaPrimaryInfoState copy(MFAPrimaryInfoState mFAPrimaryInfoState) {
        mFAPrimaryInfoState.getClass();
        return new UpdateMfaPrimaryInfoState(mFAPrimaryInfoState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateMfaPrimaryInfoState) && rg6.d(this.mfaPrimaryInfoState, ((UpdateMfaPrimaryInfoState) obj).mfaPrimaryInfoState);
    }

    public final MFAPrimaryInfoState getMfaPrimaryInfoState() {
        return this.mfaPrimaryInfoState;
    }

    public int hashCode() {
        return this.mfaPrimaryInfoState.hashCode();
    }

    public String toString() {
        return "UpdateMfaPrimaryInfoState(mfaPrimaryInfoState=" + this.mfaPrimaryInfoState + ")";
    }
}
