package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.ZoneId;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgb extends C$AutoValue_Place {
    public static final Parcelable.Creator<zzgb> CREATOR = new e0();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        if (str == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str);
        }
        String str2 = this.b;
        if (str2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str2);
        }
        String str3 = this.c;
        if (str3 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str3);
        }
        parcel.writeParcelable(this.d, i);
        parcel.writeList(this.e);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
        parcel.writeParcelable(this.X, i);
        parcel.writeParcelable(this.Y, i);
        parcel.writeParcelable(this.Z, i);
        parcel.writeParcelable(this.y1, i);
        String str4 = this.z1;
        if (str4 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str4);
        }
        String str5 = this.A1;
        if (str5 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str5);
        }
        Integer num = this.B1;
        if (num == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(num.intValue());
        }
        String str6 = this.C1;
        if (str6 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str6);
        }
        String str7 = this.D1;
        if (str7 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str7);
        }
        parcel.writeParcelable(this.E1, i);
        String str8 = this.F1;
        if (str8 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str8);
        }
        String str9 = this.G1;
        if (str9 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str9);
        }
        String str10 = this.H1;
        if (str10 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str10);
        }
        parcel.writeParcelable(this.I1, i);
        String str11 = this.J1;
        if (str11 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str11);
        }
        String str12 = this.K1;
        if (str12 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str12);
        }
        parcel.writeList(this.L1);
        parcel.writeList(this.M1);
        parcel.writeList(this.N1);
        parcel.writeParcelable(this.O1, i);
        Integer num2 = this.P1;
        if (num2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeParcelable(this.Q1, i);
        String str13 = this.R1;
        if (str13 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str13);
        }
        String str14 = this.S1;
        if (str14 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str14);
        }
        String str15 = this.T1;
        if (str15 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str15);
        }
        Double d = this.U1;
        if (d == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeDouble(d.doubleValue());
        }
        parcel.writeParcelable(this.V1, i);
        parcel.writeList(this.W1);
        parcel.writeList(this.X1);
        parcel.writeParcelable(this.Y1, i);
        parcel.writeParcelable(this.Z1, i);
        parcel.writeParcelable(this.a2, i);
        parcel.writeParcelable(this.b2, i);
        parcel.writeParcelable(this.c2, i);
        parcel.writeParcelable(this.d2, i);
        parcel.writeParcelable(this.e2, i);
        parcel.writeParcelable(this.f2, i);
        Integer num3 = this.g2;
        if (num3 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.h2;
        if (num4 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(num4.intValue());
        }
        parcel.writeParcelable(this.i2, i);
        parcel.writeParcelable(this.j2, i);
        parcel.writeParcelable(this.k2, i);
        parcel.writeParcelable(this.l2, i);
        parcel.writeParcelable(this.m2, i);
        parcel.writeParcelable(this.n2, i);
        parcel.writeParcelable(this.o2, i);
        parcel.writeParcelable(this.p2, i);
        parcel.writeParcelable(this.q2, i);
        parcel.writeParcelable(this.r2, i);
        parcel.writeParcelable(this.s2, i);
        parcel.writeParcelable(this.t2, i);
        parcel.writeParcelable(this.u2, i);
        parcel.writeParcelable(this.v2, i);
        parcel.writeParcelable(this.w2, i);
        parcel.writeParcelable(this.x2, i);
        parcel.writeParcelable(this.y2, i);
        parcel.writeParcelable(this.z2, i);
        parcel.writeList(this.A2);
        parcel.writeParcelable(this.B2, i);
        parcel.writeParcelable(this.C2, i);
        parcel.writeParcelable(this.D2, i);
        parcel.writeParcelable(this.E2, i);
        parcel.writeParcelable(this.F2, i);
        parcel.writeParcelable(this.G2, i);
        parcel.writeParcelable(this.H2, i);
        parcel.writeList(this.I2);
        ZoneId zoneId = this.J2;
        if (zoneId == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeSerializable(zoneId);
        }
        parcel.writeParcelable(this.K2, i);
        parcel.writeParcelable(this.L2, i);
    }
}
