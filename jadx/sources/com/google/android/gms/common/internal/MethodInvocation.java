package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.m7d;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new m7d(15);
    public final int X;
    public final int Y;
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.X = i4;
        this.Y = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 4, 8);
        parcel.writeLong(this.d);
        tmd.r(parcel, 5, 8);
        parcel.writeLong(this.e);
        tmd.l(parcel, 6, this.f, false);
        tmd.l(parcel, 7, this.g, false);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(this.X);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(this.Y);
        tmd.t(parcel, iS);
    }
}
