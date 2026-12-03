package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class NameData implements Parcelable {
    private final String firstName;
    private final String lastName;
    private final String middleName;
    public static final Parcelable.Creator<NameData> CREATOR = new Creator();
    public static final int $stable = 8;

    public NameData(@zm6(name = "first_name") String str, @zm6(name = "last_name") String str2, @zm6(name = "middle_name") String str3) {
        this.firstName = str;
        this.lastName = str2;
        this.middleName = str3;
    }

    public static /* synthetic */ NameData copy$default(NameData nameData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nameData.firstName;
        }
        if ((i & 2) != 0) {
            str2 = nameData.lastName;
        }
        if ((i & 4) != 0) {
            str3 = nameData.middleName;
        }
        return nameData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.firstName;
    }

    public final String component2() {
        return this.lastName;
    }

    public final String component3() {
        return this.middleName;
    }

    public final NameData copy(@zm6(name = "first_name") String str, @zm6(name = "last_name") String str2, @zm6(name = "middle_name") String str3) {
        return new NameData(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NameData)) {
            return false;
        }
        NameData nameData = (NameData) obj;
        return rg6.d(this.firstName, nameData.firstName) && rg6.d(this.lastName, nameData.lastName) && rg6.d(this.middleName, nameData.middleName);
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.middleName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.firstName;
        String str2 = this.lastName;
        return ch0.l(ch0.o("NameData(firstName=", str, ", lastName=", str2, ", middleName="), this.middleName, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.middleName);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<NameData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NameData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NameData(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NameData[] newArray(int i) {
            return new NameData[i];
        }
    }
}
