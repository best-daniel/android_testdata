package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzum;
import com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity;
import defpackage.ald;
import defpackage.bld;
import defpackage.dle;
import defpackage.eqf;
import defpackage.f0e;
import defpackage.fy0;
import defpackage.hh3;
import defpackage.jgf;
import defpackage.ksb;
import defpackage.mmd;
import defpackage.nmd;
import defpackage.qnd;
import defpackage.rsf;
import defpackage.snf;
import defpackage.uld;
import defpackage.vld;
import defpackage.wld;
import defpackage.xld;
import defpackage.ykd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzu implements zzum {
    public static final Parcelable.Creator<zzu> CREATOR = new snf(1);
    public final uld X;
    public final boolean Y;
    public final boolean Z;
    public final int a;
    public final int b;
    public final ArrayList c;
    public final int d;
    public final int e;
    public final Boolean f;
    public final uld g;
    public final ArrayList y1;
    public eqf z1;

    public zzu(int i, int i2, ArrayList arrayList, int i3, int i4, Boolean bool, uld uldVar, uld uldVar2, boolean z, boolean z2, ArrayList arrayList2) {
        if (i == 0 || i2 == 0 || i4 == 0) {
            throw null;
        }
        this.a = i;
        this.b = i2;
        this.c = arrayList;
        this.d = i3;
        this.e = i4;
        this.f = bool;
        this.g = uldVar;
        this.X = uldVar2;
        this.Y = z;
        this.Z = z2;
        this.y1 = arrayList2;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void B(eqf eqfVar) {
        this.z1 = eqfVar;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void C(Context context) {
        d(context, 3, null);
    }

    public final ykd a(Context context) {
        ykd ykdVarP = bld.p();
        ykdVarP.i();
        bld bldVar = (bld) ykdVarP.b;
        int i = this.a;
        bldVar.q(i);
        ykdVarP.i();
        ((bld) ykdVarP.b).v(this.b);
        ykdVarP.i();
        ((bld) ykdVarP.b).r(this.c);
        qnd qndVarL = fy0.l(context, this.d);
        ykdVarP.i();
        ((bld) ykdVarP.b).u(qndVarL);
        ykdVarP.i();
        ((bld) ykdVarP.b).y(this.Y);
        ykdVarP.i();
        ((bld) ykdVarP.b).x(this.Z);
        ykdVarP.i();
        ((bld) ykdVarP.b).z(this.e);
        ykdVarP.i();
        ((bld) ykdVarP.b).A(this.y1);
        Boolean bool = this.f;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ykdVarP.i();
            ((bld) ykdVarP.b).t(zBooleanValue);
        }
        if (i != 4 && i != 5) {
            return ykdVarP;
        }
        vld vldVarP = wld.p();
        vldVarP.getClass();
        uld uldVar = this.g;
        if (uldVar != null) {
            vldVarP.i();
            ((wld) vldVarP.b).r(uldVar);
        }
        uld uldVar2 = this.X;
        if (uldVar2 != null) {
            vldVarP.i();
            ((wld) vldVarP.b).q(uldVar2);
        }
        wld wldVar = (wld) vldVarP.d();
        ykdVarP.i();
        ((bld) ykdVarP.b).w(wldVar);
        return ykdVarP;
    }

    public final void b(ykd ykdVar) {
        eqf eqfVar = this.z1;
        if (eqfVar != null) {
            bld bldVar = (bld) ykdVar.d();
            jgf jgfVar = eqfVar.b;
            mmd mmdVarG = rsf.g(jgfVar, jgfVar.c, dle.a);
            mmdVarG.n(19);
            mmdVarG.i();
            ((nmd) mmdVarG.b).B(bldVar);
            eqfVar.a.h(mmdVarG);
        }
    }

    public final void c(Context context, int i) {
        ykd ykdVarA = a(context);
        ykdVarA.i();
        ((bld) ykdVarA.b).C(i);
        b(ykdVarA);
    }

    public final void d(Context context, int i, Integer num) {
        ykd ykdVarA = a(context);
        ykdVarA.i();
        ((bld) ykdVarA.b).B(i);
        if (num != null) {
            int iIntValue = num.intValue();
            ykdVarA.i();
            ((bld) ykdVarA.b).s(iIntValue);
        }
        b(ykdVarA);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void h(int i, PlacesLightboxActivity placesLightboxActivity) {
        d(placesLightboxActivity, 5, Integer.valueOf(i));
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void i(Context context) {
        d(context, 4, null);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void s(Context context) {
        d(context, 6, null);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void t(Context context) {
        c(context, 10);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void u(Context context) {
        c(context, 15);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.getClass();
        switch (this.a) {
            case 1:
                str = "VARIANT_UNDEFINED";
                break;
            case 2:
                str = "VARIANT_COMPACT";
                break;
            case 3:
                str = "VARIANT_FULL";
                break;
            case 4:
                str = "VARIANT_COMPACT_ADVANCED";
                break;
            case 5:
                str = "VARIANT_FULL_ADVANCED";
                break;
            case 6:
                str = "VARIANT_COMPACT_INTERNAL";
                break;
            default:
                throw null;
        }
        parcel.writeString(str);
        parcel.writeString(ksb.x(this.b));
        ArrayList arrayList = this.c;
        parcel.writeInt(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            parcel.writeString(((ald) obj).name());
        }
        parcel.writeInt(this.d);
        parcel.writeString(ksb.w(this.e));
        Boolean bool = this.f;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        uld uldVar = this.g;
        parcel.writeByteArray(uldVar != null ? uldVar.a() : null);
        uld uldVar2 = this.X;
        parcel.writeByteArray(uldVar2 != null ? uldVar2.a() : null);
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
        ArrayList arrayList2 = this.y1;
        parcel.writeInt(arrayList2.size());
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            parcel.writeString(((xld) obj2).name());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final void z(Context context) {
        c(context, 16);
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final f0e zza() {
        int iB = hh3.B(this.a);
        return (iB == 3 || iB == 4) ? f0e.ADVANCED_PLACE_DETAILS : f0e.PLACE_DETAILS;
    }

    @Override // com.google.android.libraries.places.internal.zzum
    public final eqf zzb() {
        return this.z1;
    }
}
