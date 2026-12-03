package com.google.android.gms.cloudmessaging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.j9d;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class UnregisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UnregisterRequest> CREATOR = new j9d(29);
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public UnregisterRequest(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.l(parcel, 2, this.b, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.l(parcel, 4, this.d, false);
        tmd.t(parcel, iS);
    }
}
