package com.stytch.sdk.ui.b2b.screens.smsOTPEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.b2b.data.MFASMSState;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class SMSOTPEntryScreenState {
    public static final int $stable = 8;
    private final MFASMSState mfaSMSState;
    private final PhoneNumberState phoneNumberState;

    public SMSOTPEntryScreenState(PhoneNumberState phoneNumberState, MFASMSState mFASMSState) {
        phoneNumberState.getClass();
        this.phoneNumberState = phoneNumberState;
        this.mfaSMSState = mFASMSState;
    }

    public static /* synthetic */ SMSOTPEntryScreenState copy$default(SMSOTPEntryScreenState sMSOTPEntryScreenState, PhoneNumberState phoneNumberState, MFASMSState mFASMSState, int i, Object obj) {
        if ((i & 1) != 0) {
            phoneNumberState = sMSOTPEntryScreenState.phoneNumberState;
        }
        if ((i & 2) != 0) {
            mFASMSState = sMSOTPEntryScreenState.mfaSMSState;
        }
        return sMSOTPEntryScreenState.copy(phoneNumberState, mFASMSState);
    }

    public final PhoneNumberState component1() {
        return this.phoneNumberState;
    }

    public final MFASMSState component2() {
        return this.mfaSMSState;
    }

    public final SMSOTPEntryScreenState copy(PhoneNumberState phoneNumberState, MFASMSState mFASMSState) {
        phoneNumberState.getClass();
        return new SMSOTPEntryScreenState(phoneNumberState, mFASMSState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMSOTPEntryScreenState)) {
            return false;
        }
        SMSOTPEntryScreenState sMSOTPEntryScreenState = (SMSOTPEntryScreenState) obj;
        return rg6.d(this.phoneNumberState, sMSOTPEntryScreenState.phoneNumberState) && rg6.d(this.mfaSMSState, sMSOTPEntryScreenState.mfaSMSState);
    }

    public final MFASMSState getMfaSMSState() {
        return this.mfaSMSState;
    }

    public final PhoneNumberState getPhoneNumberState() {
        return this.phoneNumberState;
    }

    public int hashCode() {
        int iHashCode = this.phoneNumberState.hashCode() * 31;
        MFASMSState mFASMSState = this.mfaSMSState;
        return iHashCode + (mFASMSState == null ? 0 : mFASMSState.hashCode());
    }

    public String toString() {
        return "SMSOTPEntryScreenState(phoneNumberState=" + this.phoneNumberState + ", mfaSMSState=" + this.mfaSMSState + ")";
    }
}
