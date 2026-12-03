package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import defpackage.h8d;
import defpackage.oq3;
import defpackage.tmd;
import defpackage.u66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FastJsonResponse$Field<I, O> extends AbstractSafeParcelable {
    public static final h8d CREATOR = new h8d();
    public final Class X;
    public final String Y;
    public zan Z;
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final int g;
    public final StringToIntConverter y1;

    public FastJsonResponse$Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, zaa zaaVar) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = z2;
        this.f = str;
        this.g = i4;
        if (str2 == null) {
            this.X = null;
            this.Y = null;
        } else {
            this.X = SafeParcelResponse.class;
            this.Y = str2;
        }
        if (zaaVar == null) {
            this.y1 = null;
            return;
        }
        StringToIntConverter stringToIntConverter = zaaVar.b;
        if (stringToIntConverter != null) {
            this.y1 = stringToIntConverter;
        } else {
            oq3.j("There was no converter wrapped in this ConverterWrapper.");
            throw null;
        }
    }

    public static FastJsonResponse$Field a(int i, String str) {
        return new FastJsonResponse$Field(7, true, 7, true, str, i, null);
    }

    public final String toString() {
        u66 u66Var = new u66(this);
        u66Var.a(Integer.valueOf(this.a), "versionCode");
        u66Var.a(Integer.valueOf(this.b), "typeIn");
        u66Var.a(Boolean.valueOf(this.c), "typeInArray");
        u66Var.a(Integer.valueOf(this.d), "typeOut");
        u66Var.a(Boolean.valueOf(this.e), "typeOutArray");
        u66Var.a(this.f, "outputFieldName");
        u66Var.a(Integer.valueOf(this.g), "safeParcelFieldId");
        String str = this.Y;
        if (str == null) {
            str = null;
        }
        u66Var.a(str, "concreteTypeName");
        Class cls = this.X;
        if (cls != null) {
            u66Var.a(cls.getCanonicalName(), "concreteType.class");
        }
        if (this.y1 != null) {
            u66Var.a(StringToIntConverter.class.getCanonicalName(), "converterName");
        }
        return u66Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        tmd.l(parcel, 6, this.f, false);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(this.g);
        String str = this.Y;
        if (str == null) {
            str = null;
        }
        tmd.l(parcel, 8, str, false);
        StringToIntConverter stringToIntConverter = this.y1;
        tmd.k(parcel, 9, stringToIntConverter != null ? new zaa(stringToIntConverter) : null, i, false);
        tmd.t(parcel, iS);
    }

    public FastJsonResponse$Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class cls) {
        this.a = 1;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = str;
        this.g = i3;
        this.X = cls;
        if (cls == null) {
            this.Y = null;
        } else {
            this.Y = cls.getCanonicalName();
        }
        this.y1 = null;
    }
}
