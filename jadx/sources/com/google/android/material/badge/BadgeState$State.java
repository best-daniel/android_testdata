package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.aof;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new aof(3);
    public int A1;
    public Locale B1;
    public String C1;
    public String D1;
    public int E1;
    public Integer F1;
    public Boolean G1;
    public Integer H1;
    public Integer I1;
    public Integer J1;
    public Integer K1;
    public Integer L1;
    public Integer M1;
    public Integer N1;
    public Integer O1;
    public Integer P1;
    public Boolean Q1;
    public Integer X;
    public int Y;
    public String Z;
    public int a;
    public Integer b;
    public Integer c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;
    public int y1;
    public int z1;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeSerializable(this.b);
        parcel.writeSerializable(this.c);
        parcel.writeSerializable(this.d);
        parcel.writeSerializable(this.e);
        parcel.writeSerializable(this.f);
        parcel.writeSerializable(this.g);
        parcel.writeSerializable(this.X);
        parcel.writeInt(this.Y);
        parcel.writeString(this.Z);
        parcel.writeInt(this.y1);
        parcel.writeInt(this.z1);
        parcel.writeInt(this.A1);
        String str = this.C1;
        parcel.writeString(str != null ? str.toString() : null);
        String str2 = this.D1;
        parcel.writeString(str2 != null ? str2.toString() : null);
        parcel.writeInt(this.E1);
        parcel.writeSerializable(this.F1);
        parcel.writeSerializable(this.H1);
        parcel.writeSerializable(this.I1);
        parcel.writeSerializable(this.J1);
        parcel.writeSerializable(this.K1);
        parcel.writeSerializable(this.L1);
        parcel.writeSerializable(this.M1);
        parcel.writeSerializable(this.P1);
        parcel.writeSerializable(this.N1);
        parcel.writeSerializable(this.O1);
        parcel.writeSerializable(this.G1);
        parcel.writeSerializable(this.B1);
        parcel.writeSerializable(this.Q1);
    }
}
