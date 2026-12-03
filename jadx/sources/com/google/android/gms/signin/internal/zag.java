package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jv9;
import defpackage.m7d;
import defpackage.tmd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements jv9 {
    public static final Parcelable.Creator<zag> CREATOR = new m7d(9);
    public final List a;
    public final String b;

    public zag(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // defpackage.jv9
    public final Status getStatus() {
        return this.b != null ? Status.e : Status.Y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.n(parcel, 1, this.a);
        tmd.l(parcel, 2, this.b, false);
        tmd.t(parcel, iS);
    }
}
