package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dpe;
import defpackage.nqe;
import defpackage.tmd;
import defpackage.tqe;
import defpackage.uqe;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzel> CREATOR = new dpe(3);
    public final tqe a;
    public final PendingIntent b;
    public final String c;

    public zzel(ArrayList arrayList, PendingIntent pendingIntent, String str) {
        tqe tqeVarL;
        if (arrayList == null) {
            nqe nqeVar = tqe.b;
            tqeVarL = uqe.e;
        } else {
            tqeVarL = tqe.l(arrayList);
        }
        this.a = tqeVarL;
        this.b = pendingIntent;
        this.c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.n(parcel, 1, this.a);
        tmd.k(parcel, 2, this.b, i, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.t(parcel, iS);
    }
}
