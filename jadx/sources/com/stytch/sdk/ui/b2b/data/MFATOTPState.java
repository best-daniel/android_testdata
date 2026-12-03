package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.errors.StytchError;
import defpackage.ksb;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFATOTPState implements Parcelable {
    private final TOTPEnrollmentState enrollmentState;
    private final StytchError error;
    private final boolean isCreating;
    private final boolean isEnrolling;
    public static final Parcelable.Creator<MFATOTPState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ MFATOTPState(boolean z, boolean z2, StytchError stytchError, TOTPEnrollmentState tOTPEnrollmentState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : stytchError, (i & 8) != 0 ? null : tOTPEnrollmentState);
    }

    public static /* synthetic */ MFATOTPState copy$default(MFATOTPState mFATOTPState, boolean z, boolean z2, StytchError stytchError, TOTPEnrollmentState tOTPEnrollmentState, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mFATOTPState.isCreating;
        }
        if ((i & 2) != 0) {
            z2 = mFATOTPState.isEnrolling;
        }
        if ((i & 4) != 0) {
            stytchError = mFATOTPState.error;
        }
        if ((i & 8) != 0) {
            tOTPEnrollmentState = mFATOTPState.enrollmentState;
        }
        return mFATOTPState.copy(z, z2, stytchError, tOTPEnrollmentState);
    }

    public final boolean component1() {
        return this.isCreating;
    }

    public final boolean component2() {
        return this.isEnrolling;
    }

    public final StytchError component3() {
        return this.error;
    }

    public final TOTPEnrollmentState component4() {
        return this.enrollmentState;
    }

    public final MFATOTPState copy(boolean z, boolean z2, StytchError stytchError, TOTPEnrollmentState tOTPEnrollmentState) {
        return new MFATOTPState(z, z2, stytchError, tOTPEnrollmentState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFATOTPState)) {
            return false;
        }
        MFATOTPState mFATOTPState = (MFATOTPState) obj;
        return this.isCreating == mFATOTPState.isCreating && this.isEnrolling == mFATOTPState.isEnrolling && rg6.d(this.error, mFATOTPState.error) && rg6.d(this.enrollmentState, mFATOTPState.enrollmentState);
    }

    public final TOTPEnrollmentState getEnrollmentState() {
        return this.enrollmentState;
    }

    public final StytchError getError() {
        return this.error;
    }

    public int hashCode() {
        int i = ksb.i(Boolean.hashCode(this.isCreating) * 31, 31, this.isEnrolling);
        StytchError stytchError = this.error;
        int iHashCode = (i + (stytchError == null ? 0 : stytchError.hashCode())) * 31;
        TOTPEnrollmentState tOTPEnrollmentState = this.enrollmentState;
        return iHashCode + (tOTPEnrollmentState != null ? tOTPEnrollmentState.hashCode() : 0);
    }

    public final boolean isCreating() {
        return this.isCreating;
    }

    public final boolean isEnrolling() {
        return this.isEnrolling;
    }

    public String toString() {
        return "MFATOTPState(isCreating=" + this.isCreating + ", isEnrolling=" + this.isEnrolling + ", error=" + this.error + ", enrollmentState=" + this.enrollmentState + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.isCreating ? 1 : 0);
        parcel.writeInt(this.isEnrolling ? 1 : 0);
        parcel.writeSerializable(this.error);
        TOTPEnrollmentState tOTPEnrollmentState = this.enrollmentState;
        if (tOTPEnrollmentState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            tOTPEnrollmentState.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MFATOTPState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFATOTPState createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MFATOTPState(parcel.readInt() != 0, parcel.readInt() != 0, (StytchError) parcel.readSerializable(), parcel.readInt() == 0 ? null : TOTPEnrollmentState.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFATOTPState[] newArray(int i) {
            return new MFATOTPState[i];
        }
    }

    public MFATOTPState(boolean z, boolean z2, StytchError stytchError, TOTPEnrollmentState tOTPEnrollmentState) {
        this.isCreating = z;
        this.isEnrolling = z2;
        this.error = stytchError;
        this.enrollmentState = tOTPEnrollmentState;
    }

    public MFATOTPState() {
        this(false, false, null, null, 15, null);
    }
}
