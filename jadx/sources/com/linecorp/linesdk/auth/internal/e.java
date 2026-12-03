package com.linecorp.linesdk.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.linecorp.linesdk.internal.pkce.PKCECode;
import defpackage.hh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LineAuthenticationStatus lineAuthenticationStatus = new LineAuthenticationStatus();
        lineAuthenticationStatus.e = 1;
        lineAuthenticationStatus.a = (PKCECode) parcel.readParcelable(PKCECode.class.getClassLoader());
        lineAuthenticationStatus.b = parcel.readString();
        lineAuthenticationStatus.e = hh3.C(4)[parcel.readByte()];
        lineAuthenticationStatus.c = parcel.readString();
        lineAuthenticationStatus.d = parcel.readString();
        return lineAuthenticationStatus;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LineAuthenticationStatus[i];
    }
}
