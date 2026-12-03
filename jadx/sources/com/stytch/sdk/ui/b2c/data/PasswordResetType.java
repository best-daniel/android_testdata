package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum PasswordResetType implements Parcelable {
    NO_PASSWORD_SET,
    FORGOT_PASSWORD,
    BREACHED,
    DEDUPE;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    public static final Parcelable.Creator<PasswordResetType> CREATOR = new Parcelable.Creator<PasswordResetType>() { // from class: com.stytch.sdk.ui.b2c.data.PasswordResetType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetType createFromParcel(Parcel parcel) {
            parcel.getClass();
            return PasswordResetType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetType[] newArray(int i) {
            return new PasswordResetType[i];
        }
    };

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
