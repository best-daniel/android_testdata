package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import defpackage.p8f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzta implements Parcelable {
    public static final Parcelable.Creator<zzta> CREATOR = new p8f(29);
    public boolean A1;
    public String B1;
    public int C1;
    public int D1;
    public boolean E1;
    public int F1;
    public long G1;
    public int X;
    public int Y;
    public final int Z;
    public final zzto a;
    public final AutocompleteUiCustomization b;
    public final zzsy c;
    public final AutocompleteSessionToken d;
    public boolean e;
    public boolean f;
    public int g;
    public int y1;
    public boolean z1;

    public zzta(Parcel parcel) {
        this.a = (zzto) parcel.readParcelable(zzto.class.getClassLoader());
        this.b = (AutocompleteUiCustomization) parcel.readParcelable(AutocompleteUiCustomization.class.getClassLoader());
        this.c = (zzsy) parcel.readParcelable(zzsy.class.getClassLoader());
        this.d = (AutocompleteSessionToken) parcel.readParcelable(AutocompleteSessionToken.class.getClassLoader());
        this.z1 = parcel.readInt() != 0;
        this.e = parcel.readInt() != 0;
        this.f = parcel.readInt() != 0;
        this.y1 = parcel.readInt();
        this.g = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.A1 = parcel.readInt() != 0;
        this.Z = parcel.readInt();
        String string = parcel.readString();
        this.B1 = string == null ? "" : string;
        this.C1 = parcel.readInt();
        this.D1 = parcel.readInt();
        this.E1 = parcel.readInt() != 0;
        this.F1 = parcel.readInt();
        this.G1 = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.d, i);
        parcel.writeInt(this.z1 ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.y1);
        parcel.writeInt(this.g);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.A1 ? 1 : 0);
        parcel.writeInt(this.Z);
        parcel.writeString(this.B1);
        parcel.writeInt(this.C1);
        parcel.writeInt(this.D1);
        parcel.writeInt(this.E1 ? 1 : 0);
        parcel.writeInt(this.F1);
        parcel.writeLong(this.G1);
    }

    public zzta(zzse zzseVar, zzsy zzsyVar) {
        zzto zztoVarA = zzseVar.a();
        AutocompleteUiCustomization autocompleteUiCustomizationL = zzseVar.l();
        String strC = zzseVar.c();
        AutocompleteSessionToken autocompleteSessionTokenN = zzseVar.n();
        this.a = zztoVarA;
        this.b = autocompleteUiCustomizationL;
        if (autocompleteSessionTokenN == null) {
            this.d = AutocompleteSessionToken.a();
        } else {
            this.d = autocompleteSessionTokenN;
        }
        this.B1 = strC == null ? "" : strC;
        this.y1 = -1;
        this.G1 = -1L;
        this.c = zzsyVar;
    }
}
