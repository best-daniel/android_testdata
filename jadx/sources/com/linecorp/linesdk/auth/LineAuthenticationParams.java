package com.linecorp.linesdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a47;
import defpackage.aof;
import defpackage.eba;
import defpackage.nn6;
import defpackage.z37;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class LineAuthenticationParams implements Parcelable {
    public static final Parcelable.Creator<LineAuthenticationParams> CREATOR = new aof(19);
    public final List a;
    public final String b;
    public final z37 c;
    public final Locale d;
    public final String e;
    public final a47 f;

    public LineAuthenticationParams(Parcel parcel) {
        this.a = eba.b(parcel.createStringArrayList());
        this.b = parcel.readString();
        String string = parcel.readString();
        this.c = (z37) (string != null ? Enum.valueOf(z37.class, string) : null);
        this.d = (Locale) parcel.readSerializable();
        this.e = parcel.readString();
        String string2 = parcel.readString();
        this.f = (a47) (string2 != null ? Enum.valueOf(a47.class, string2) : null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(eba.a(this.a));
        parcel.writeString(this.b);
        z37 z37Var = this.c;
        parcel.writeString(z37Var != null ? z37Var.name() : null);
        parcel.writeSerializable(this.d);
        parcel.writeString(this.e);
        a47 a47Var = this.f;
        parcel.writeString(a47Var != null ? a47Var.name() : null);
    }

    public LineAuthenticationParams(nn6 nn6Var) {
        this.a = (List) nn6Var.a;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
