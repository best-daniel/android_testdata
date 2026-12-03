package com.google.android.libraries.places.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dle;
import defpackage.eqf;
import defpackage.f0e;
import defpackage.fy0;
import defpackage.hh3;
import defpackage.jgf;
import defpackage.ksb;
import defpackage.lld;
import defpackage.mld;
import defpackage.mmd;
import defpackage.nmd;
import defpackage.qld;
import defpackage.qnd;
import defpackage.rsf;
import defpackage.snf;
import defpackage.uld;
import defpackage.vld;
import defpackage.wld;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxg implements zzum {
    public static final Parcelable.Creator<zzxg> CREATOR = new snf(19);
    public final boolean A1;
    public eqf B1;
    public final int X;
    public final int Y;
    public final int Z;
    public final int a;
    public final int b;
    public final ArrayList c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final uld y1;
    public final uld z1;

    public zzxg(int i, int i2, ArrayList arrayList, int i3, int i4, boolean z, boolean z2, int i5, int i6, int i7, uld uldVar, uld uldVar2, boolean z3) {
        if (i == 0 || i2 == 0 || i4 == 0 || i5 == 0 || i6 == 0 || i7 == 0) {
            throw null;
        }
        this.a = i;
        this.b = i2;
        this.c = arrayList;
        this.d = i3;
        this.e = i4;
        this.f = z;
        this.g = z2;
        this.X = i5;
        this.Y = i6;
        this.Z = i7;
        this.y1 = uldVar;
        this.z1 = uldVar2;
        this.A1 = z3;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void B(eqf eqfVar) {
        this.B1 = eqfVar;
    }

    public final void a(Context context, int i) {
        lld lldVarP = qld.p();
        lldVarP.i();
        qld qldVar = (qld) lldVarP.b;
        int i2 = this.a;
        qldVar.w(i2);
        lldVarP.i();
        ((qld) lldVarP.b).C(i);
        lldVarP.i();
        ((qld) lldVarP.b).x(this.b);
        lldVarP.i();
        ((qld) lldVarP.b).q(this.c);
        lldVarP.i();
        ((qld) lldVarP.b).r(this.Z);
        lldVarP.i();
        ((qld) lldVarP.b).s(this.f);
        lldVarP.i();
        ((qld) lldVarP.b).t(this.g);
        lldVarP.i();
        ((qld) lldVarP.b).y(this.X);
        lldVarP.i();
        ((qld) lldVarP.b).u(this.Y);
        qnd qndVarL = fy0.l(context, this.d);
        lldVarP.i();
        ((qld) lldVarP.b).v(qndVarL);
        lldVarP.i();
        ((qld) lldVarP.b).A(this.A1);
        lldVarP.i();
        ((qld) lldVarP.b).B(this.e);
        if (i2 == 3) {
            vld vldVarP = wld.p();
            vldVarP.getClass();
            uld uldVar = this.y1;
            if (uldVar != null) {
                vldVarP.i();
                ((wld) vldVarP.b).r(uldVar);
            }
            uld uldVar2 = this.z1;
            if (uldVar2 != null) {
                vldVarP.i();
                ((wld) vldVarP.b).q(uldVar2);
            }
            wld wldVar = (wld) vldVarP.d();
            lldVarP.i();
            ((qld) lldVarP.b).z(wldVar);
        }
        qld qldVar2 = (qld) lldVarP.d();
        eqf eqfVar = this.B1;
        if (eqfVar != null) {
            jgf jgfVar = eqfVar.b;
            mmd mmdVarG = rsf.g(jgfVar, jgfVar.c, dle.a);
            mmdVarG.n(20);
            mmdVarG.i();
            ((nmd) mmdVarG.b).C(qldVar2);
            eqfVar.a.h(mmdVarG);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void t(Context context) {
        a(context, 10);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void u(Context context) {
        a(context, 15);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        parcel.getClass();
        int i2 = this.a;
        if (i2 == 1) {
            str = "UNSPECIFIED";
        } else if (i2 == 2) {
            str = "SEARCH";
        } else {
            if (i2 != 3) {
                throw null;
            }
            str = "ADVANCED_SEARCH";
        }
        parcel.writeString(str);
        parcel.writeString(ksb.x(this.b));
        ArrayList arrayList = this.c;
        parcel.writeInt(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            parcel.writeString(((mld) obj).name());
        }
        parcel.writeInt(this.d);
        parcel.writeString(ksb.w(this.e));
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g ? 1 : 0);
        int i4 = this.X;
        if (i4 == 1) {
            str2 = "PLACE_WIDGET_MEDIA_SIZE_UNSPECIFIED";
        } else if (i4 == 2) {
            str2 = "SMALL";
        } else if (i4 == 3) {
            str2 = "MEDIUM";
        } else {
            if (i4 != 4) {
                throw null;
            }
            str2 = "LARGE";
        }
        parcel.writeString(str2);
        int i5 = this.Y;
        if (i5 == 1) {
            str3 = "POSITION_UNDEFINED";
        } else if (i5 == 2) {
            str3 = "POSITION_TOP";
        } else {
            if (i5 != 3) {
                throw null;
            }
            str3 = "POSITION_BOTTOM";
        }
        parcel.writeString(str3);
        int i6 = this.Z;
        if (i6 == 1) {
            str4 = "UNDEFINED";
        } else if (i6 == 2) {
            str4 = "SEARCH_BY_TEXT_REQUEST";
        } else {
            if (i6 != 3) {
                throw null;
            }
            str4 = "SEARCH_NEARBY_REQUEST";
        }
        parcel.writeString(str4);
        uld uldVar = this.y1;
        parcel.writeByteArray(uldVar != null ? uldVar.a() : null);
        uld uldVar2 = this.z1;
        parcel.writeByteArray(uldVar2 != null ? uldVar2.a() : null);
        parcel.writeInt(this.A1 ? 1 : 0);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void z(Context context) {
        a(context, 16);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final f0e zza() {
        return hh3.B(this.a) != 2 ? f0e.PLACE_LIST : f0e.ADVANCED_PLACE_SEARCH;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final eqf zzb() {
        return this.B1;
    }
}
