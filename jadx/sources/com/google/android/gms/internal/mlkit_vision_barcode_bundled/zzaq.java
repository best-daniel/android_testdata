package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new gld(26);
    public final String A1;
    public final String B1;
    public final String X;
    public final String Y;
    public final String Z;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String y1;
    public final String z1;

    public zzaq(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.X = str8;
        this.Y = str9;
        this.Z = str10;
        this.y1 = str11;
        this.z1 = str12;
        this.A1 = str13;
        this.B1 = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.l(parcel, 2, this.b, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.l(parcel, 4, this.d, false);
        tmd.l(parcel, 5, this.e, false);
        tmd.l(parcel, 6, this.f, false);
        tmd.l(parcel, 7, this.g, false);
        tmd.l(parcel, 8, this.X, false);
        tmd.l(parcel, 9, this.Y, false);
        tmd.l(parcel, 10, this.Z, false);
        tmd.l(parcel, 11, this.y1, false);
        tmd.l(parcel, 12, this.z1, false);
        tmd.l(parcel, 13, this.A1, false);
        tmd.l(parcel, 14, this.B1, false);
        tmd.t(parcel, iS);
    }
}
