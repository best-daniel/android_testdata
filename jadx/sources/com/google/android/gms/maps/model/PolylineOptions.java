package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new snf(7);
    public final Cap X;
    public final Cap Y;
    public final int Z;
    public final List a;
    public final float b;
    public final int c;
    public final float d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final List y1;
    public final List z1;

    public PolylineOptions(ArrayList arrayList, float f, int i, float f2, boolean z, boolean z2, boolean z3, Cap cap, Cap cap2, int i2, ArrayList arrayList2, ArrayList arrayList3) {
        this.b = 10.0f;
        this.c = -16777216;
        this.d = 0.0f;
        this.e = true;
        this.f = false;
        this.g = false;
        this.X = new ButtCap();
        this.Y = new ButtCap();
        this.Z = 0;
        this.y1 = null;
        this.z1 = new ArrayList();
        this.a = arrayList;
        this.b = f;
        this.c = i;
        this.d = f2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        if (cap != null) {
            this.X = cap;
        }
        if (cap2 != null) {
            this.Y = cap2;
        }
        this.Z = i2;
        this.y1 = arrayList2;
        if (arrayList3 != null) {
            this.z1 = arrayList3;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.p(parcel, 2, this.a, false);
        tmd.r(parcel, 3, 4);
        parcel.writeFloat(this.b);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 5, 4);
        parcel.writeFloat(this.d);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(this.g ? 1 : 0);
        tmd.k(parcel, 9, this.X.a(), i, false);
        tmd.k(parcel, 10, this.Y.a(), i, false);
        tmd.r(parcel, 11, 4);
        parcel.writeInt(this.Z);
        tmd.p(parcel, 12, this.y1, false);
        List<StyleSpan> list = this.z1;
        ArrayList arrayList = new ArrayList(list.size());
        for (StyleSpan styleSpan : list) {
            StrokeStyle strokeStyle = styleSpan.a;
            float f = strokeStyle.a;
            Pair pair = new Pair(Integer.valueOf(strokeStyle.b), Integer.valueOf(strokeStyle.c));
            arrayList.add(new StyleSpan(new StrokeStyle(this.b, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.e, strokeStyle.e), styleSpan.b));
        }
        tmd.p(parcel, 13, arrayList, false);
        tmd.t(parcel, iS);
    }
}
