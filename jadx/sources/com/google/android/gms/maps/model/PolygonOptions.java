package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.aof;
import defpackage.tmd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new aof(0);
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public final List a;
    public final ArrayList b;
    public final float c;
    public final int d;
    public final int e;
    public final float f;
    public final boolean g;
    public final List y1;

    public PolygonOptions(ArrayList arrayList, ArrayList arrayList2, float f, int i, int i2, float f2, boolean z, boolean z2, boolean z3, int i3, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = f;
        this.d = i;
        this.e = i2;
        this.f = f2;
        this.g = z;
        this.X = z2;
        this.Y = z3;
        this.Z = i3;
        this.y1 = arrayList3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.p(parcel, 2, this.a, false);
        int iS2 = tmd.s(parcel, 3);
        parcel.writeList(this.b);
        tmd.t(parcel, iS2);
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(this.c);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.d);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.e);
        tmd.r(parcel, 7, 4);
        parcel.writeFloat(this.f);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(this.g ? 1 : 0);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(this.X ? 1 : 0);
        tmd.r(parcel, 10, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        tmd.r(parcel, 11, 4);
        parcel.writeInt(this.Z);
        tmd.p(parcel, 12, this.y1, false);
        tmd.t(parcel, iS);
    }
}
