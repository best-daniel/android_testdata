package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ksb;
import defpackage.rg6;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFASMSState implements Parcelable {
    private final Date codeExpiration;
    private final boolean didSend;
    private final String formattedDestination;
    private final boolean isEnrolling;
    public static final Parcelable.Creator<MFASMSState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ MFASMSState(boolean z, boolean z2, Date date, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : date, (i & 8) != 0 ? null : str);
    }

    public static /* synthetic */ MFASMSState copy$default(MFASMSState mFASMSState, boolean z, boolean z2, Date date, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mFASMSState.isEnrolling;
        }
        if ((i & 2) != 0) {
            z2 = mFASMSState.didSend;
        }
        if ((i & 4) != 0) {
            date = mFASMSState.codeExpiration;
        }
        if ((i & 8) != 0) {
            str = mFASMSState.formattedDestination;
        }
        return mFASMSState.copy(z, z2, date, str);
    }

    public final boolean component1() {
        return this.isEnrolling;
    }

    public final boolean component2() {
        return this.didSend;
    }

    public final Date component3() {
        return this.codeExpiration;
    }

    public final String component4() {
        return this.formattedDestination;
    }

    public final MFASMSState copy(boolean z, boolean z2, Date date, String str) {
        return new MFASMSState(z, z2, date, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFASMSState)) {
            return false;
        }
        MFASMSState mFASMSState = (MFASMSState) obj;
        return this.isEnrolling == mFASMSState.isEnrolling && this.didSend == mFASMSState.didSend && rg6.d(this.codeExpiration, mFASMSState.codeExpiration) && rg6.d(this.formattedDestination, mFASMSState.formattedDestination);
    }

    public final Date getCodeExpiration() {
        return this.codeExpiration;
    }

    public final boolean getDidSend() {
        return this.didSend;
    }

    public final String getFormattedDestination() {
        return this.formattedDestination;
    }

    public int hashCode() {
        int i = ksb.i(Boolean.hashCode(this.isEnrolling) * 31, 31, this.didSend);
        Date date = this.codeExpiration;
        int iHashCode = (i + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.formattedDestination;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final boolean isEnrolling() {
        return this.isEnrolling;
    }

    public String toString() {
        return "MFASMSState(isEnrolling=" + this.isEnrolling + ", didSend=" + this.didSend + ", codeExpiration=" + this.codeExpiration + ", formattedDestination=" + this.formattedDestination + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.isEnrolling ? 1 : 0);
        parcel.writeInt(this.didSend ? 1 : 0);
        parcel.writeSerializable(this.codeExpiration);
        parcel.writeString(this.formattedDestination);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MFASMSState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFASMSState createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MFASMSState(parcel.readInt() != 0, parcel.readInt() != 0, (Date) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFASMSState[] newArray(int i) {
            return new MFASMSState[i];
        }
    }

    public MFASMSState(boolean z, boolean z2, Date date, String str) {
        this.isEnrolling = z;
        this.didSend = z2;
        this.codeExpiration = date;
        this.formattedDestination = str;
    }

    public MFASMSState() {
        this(false, false, null, null, 15, null);
    }
}
