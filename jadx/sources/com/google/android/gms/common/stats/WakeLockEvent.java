package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.ch0;
import defpackage.j9d;
import defpackage.qq6;
import defpackage.tmd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new j9d(2);
    public final float A1;
    public final long B1;
    public final boolean C1;
    public final List X;
    public final String Y;
    public final long Z;
    public final int a;
    public final long b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final int y1;
    public final String z1;

    public WakeLockEvent(int i, long j, int i2, String str, int i3, ArrayList arrayList, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
        this.e = str3;
        this.f = str5;
        this.g = i3;
        this.X = arrayList;
        this.Y = str2;
        this.Z = j2;
        this.y1 = i4;
        this.z1 = str4;
        this.A1 = f;
        this.B1 = j3;
        this.C1 = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long a() {
        return this.b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int c() {
        return this.c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String f() {
        List list = this.X;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        String str = this.d;
        int length = String.valueOf(str).length();
        int i = this.g;
        int length2 = String.valueOf(i).length() + length + 2;
        int length3 = String.valueOf(strJoin).length();
        int i2 = this.y1;
        int length4 = String.valueOf(i2).length() + length2 + 1 + length3 + 1;
        String str2 = this.e;
        if (str2 == null) {
            str2 = "";
        }
        int iA = ch0.a(length4 + 1, 1, str2);
        String str3 = this.z1;
        if (str3 == null) {
            str3 = "";
        }
        int iA2 = ch0.a(iA, 1, str3);
        float f = this.A1;
        int length5 = String.valueOf(f).length() + iA2 + 1;
        String str4 = this.f;
        String str5 = str4 != null ? str4 : "";
        int iA3 = ch0.a(length5, 1, str5);
        boolean z = this.C1;
        StringBuilder sb = new StringBuilder(iA3 + String.valueOf(z).length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i2);
        qq6.o(sb, "\t", str2, "\t", str3);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 2, 8);
        parcel.writeLong(this.b);
        tmd.l(parcel, 4, this.d, false);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.g);
        tmd.n(parcel, 6, this.X);
        tmd.r(parcel, 8, 8);
        parcel.writeLong(this.Z);
        tmd.l(parcel, 10, this.e, false);
        tmd.r(parcel, 11, 4);
        parcel.writeInt(this.c);
        tmd.l(parcel, 12, this.Y, false);
        tmd.l(parcel, 13, this.z1, false);
        tmd.r(parcel, 14, 4);
        parcel.writeInt(this.y1);
        tmd.r(parcel, 15, 4);
        parcel.writeFloat(this.A1);
        tmd.r(parcel, 16, 8);
        parcel.writeLong(this.B1);
        tmd.l(parcel, 17, this.f, false);
        tmd.r(parcel, 18, 4);
        parcel.writeInt(this.C1 ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
