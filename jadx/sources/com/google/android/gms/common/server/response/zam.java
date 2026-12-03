package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.m7d;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new m7d(11);
    public final int a;
    public final String b;
    public final FastJsonResponse$Field c;

    public zam(String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.a = 1;
        this.b = str;
        this.c = fastJsonResponse$Field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.l(parcel, 2, this.b, false);
        tmd.k(parcel, 3, this.c, i, false);
        tmd.t(parcel, iS);
    }

    public zam(int i, String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.a = i;
        this.b = str;
        this.c = fastJsonResponse$Field;
    }
}
