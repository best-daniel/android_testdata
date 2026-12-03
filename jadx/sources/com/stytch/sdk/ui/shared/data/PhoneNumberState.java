package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.cz8;
import defpackage.gy8;
import defpackage.ksb;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneNumberState implements Parcelable {
    private final String countryCode;
    private final String error;
    private final Integer errorMessageId;
    private final String phoneNumber;
    public static final Parcelable.Creator<PhoneNumberState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ PhoneNumberState(String str, String str2, String str3, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "1" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num);
    }

    public static /* synthetic */ PhoneNumberState copy$default(PhoneNumberState phoneNumberState, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phoneNumberState.countryCode;
        }
        if ((i & 2) != 0) {
            str2 = phoneNumberState.phoneNumber;
        }
        if ((i & 4) != 0) {
            str3 = phoneNumberState.error;
        }
        if ((i & 8) != 0) {
            num = phoneNumberState.errorMessageId;
        }
        return phoneNumberState.copy(str, str2, str3, num);
    }

    public final String component1() {
        return this.countryCode;
    }

    public final String component2() {
        return this.phoneNumber;
    }

    public final String component3() {
        return this.error;
    }

    public final Integer component4() {
        return this.errorMessageId;
    }

    public final PhoneNumberState copy(String str, String str2, String str3, Integer num) {
        str.getClass();
        str2.getClass();
        return new PhoneNumberState(str, str2, str3, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberState)) {
            return false;
        }
        PhoneNumberState phoneNumberState = (PhoneNumberState) obj;
        return rg6.d(this.countryCode, phoneNumberState.countryCode) && rg6.d(this.phoneNumber, phoneNumberState.phoneNumber) && rg6.d(this.error, phoneNumberState.error) && rg6.d(this.errorMessageId, phoneNumberState.errorMessageId);
    }

    public final String formatted() {
        cz8 cz8Var = new cz8();
        cz8Var.a = Integer.parseInt(this.countryCode);
        cz8Var.b = Long.parseLong(this.phoneNumber);
        return gy8.e().d(cz8Var, 3);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getError() {
        return this.error;
    }

    public final Integer getErrorMessageId() {
        return this.errorMessageId;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        int iH = ksb.h(this.countryCode.hashCode() * 31, 31, this.phoneNumber);
        String str = this.error;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.errorMessageId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toE164() {
        cz8 cz8Var = new cz8();
        cz8Var.a = Integer.parseInt(this.countryCode);
        cz8Var.b = Long.parseLong(this.phoneNumber);
        return gy8.e().d(cz8Var, 1);
    }

    public String toString() {
        String str = this.countryCode;
        String str2 = this.phoneNumber;
        String str3 = this.error;
        Integer num = this.errorMessageId;
        StringBuilder sbO = ch0.o("PhoneNumberState(countryCode=", str, ", phoneNumber=", str2, ", error=");
        sbO.append(str3);
        sbO.append(", errorMessageId=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.countryCode);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.error);
        Integer num = this.errorMessageId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PhoneNumberState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhoneNumberState createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PhoneNumberState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhoneNumberState[] newArray(int i) {
            return new PhoneNumberState[i];
        }
    }

    public PhoneNumberState(String str, String str2, String str3, Integer num) {
        str.getClass();
        str2.getClass();
        this.countryCode = str;
        this.phoneNumber = str2;
        this.error = str3;
        this.errorMessageId = num;
    }

    public PhoneNumberState() {
        this(null, null, null, null, 15, null);
    }
}
