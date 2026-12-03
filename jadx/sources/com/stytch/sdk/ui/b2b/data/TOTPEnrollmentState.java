package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.ksb;
import defpackage.rg6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPEnrollmentState implements Parcelable {
    private final String qrCode;
    private final List<String> recoveryCodes;
    private final String secret;
    public static final Parcelable.Creator<TOTPEnrollmentState> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPEnrollmentState(String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.secret = str;
        this.qrCode = str2;
        this.recoveryCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TOTPEnrollmentState copy$default(TOTPEnrollmentState tOTPEnrollmentState, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tOTPEnrollmentState.secret;
        }
        if ((i & 2) != 0) {
            str2 = tOTPEnrollmentState.qrCode;
        }
        if ((i & 4) != 0) {
            list = tOTPEnrollmentState.recoveryCodes;
        }
        return tOTPEnrollmentState.copy(str, str2, list);
    }

    public final String component1() {
        return this.secret;
    }

    public final String component2() {
        return this.qrCode;
    }

    public final List<String> component3() {
        return this.recoveryCodes;
    }

    public final TOTPEnrollmentState copy(String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        return new TOTPEnrollmentState(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPEnrollmentState)) {
            return false;
        }
        TOTPEnrollmentState tOTPEnrollmentState = (TOTPEnrollmentState) obj;
        return rg6.d(this.secret, tOTPEnrollmentState.secret) && rg6.d(this.qrCode, tOTPEnrollmentState.qrCode) && rg6.d(this.recoveryCodes, tOTPEnrollmentState.recoveryCodes);
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getSecret() {
        return this.secret;
    }

    public int hashCode() {
        return this.recoveryCodes.hashCode() + ksb.h(this.secret.hashCode() * 31, 31, this.qrCode);
    }

    public String toString() {
        String str = this.secret;
        String str2 = this.qrCode;
        return ih1.k(ch0.o("TOTPEnrollmentState(secret=", str, ", qrCode=", str2, ", recoveryCodes="), this.recoveryCodes, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.secret);
        parcel.writeString(this.qrCode);
        parcel.writeStringList(this.recoveryCodes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPEnrollmentState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPEnrollmentState createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTPEnrollmentState(parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPEnrollmentState[] newArray(int i) {
            return new TOTPEnrollmentState[i];
        }
    }
}
