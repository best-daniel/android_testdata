package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.lmf;
import defpackage.tmd;
import defpackage.u66;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new gld(11);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public Feature(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long a() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (lmf.a(this.a, feature.a) && a() == feature.a() && this.d == feature.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(a()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        u66 u66Var = new u66(this);
        u66Var.a(this.a, "name");
        u66Var.a(Long.valueOf(a()), "version");
        u66Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return u66Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        long jA = a();
        tmd.r(parcel, 3, 8);
        parcel.writeLong(jA);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        tmd.t(parcel, iS);
    }

    public Feature(String str, long j) {
        this(str, -1, j, false);
    }
}
