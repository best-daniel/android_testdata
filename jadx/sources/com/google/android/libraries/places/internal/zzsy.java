package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.p8f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsy implements Parcelable {
    public static final Parcelable.Creator<zzsy> CREATOR = new p8f(28);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public zzsy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzsy)) {
            return false;
        }
        zzsy zzsyVar = (zzsy) obj;
        return this.a == zzsyVar.a && this.b == zzsyVar.b && this.c == zzsyVar.c && this.d == zzsyVar.d && this.e == zzsyVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((Boolean.hashCode(this.d) + ((Boolean.hashCode(this.c) + ((Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        boolean z = this.a;
        int length = String.valueOf(z).length();
        boolean z2 = this.b;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.c;
        int length3 = String.valueOf(z3).length();
        boolean z4 = this.d;
        int length4 = String.valueOf(z4).length();
        boolean z5 = this.e;
        StringBuilder sb = new StringBuilder(length + 80 + length2 + 29 + length3 + 23 + length4 + 29 + String.valueOf(z5).length() + 1);
        sb.append("AutocompleteThemeCustomization(isCustomColorApplied=");
        sb.append(z);
        sb.append(", isCustomTypographyApplied=");
        sb.append(z2);
        sb.append(", isCustomMeasurementApplied=");
        sb.append(z3);
        sb.append(", isCustomShapeApplied=");
        sb.append(z4);
        sb.append(", isCustomAttributionApplied=");
        sb.append(z5);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
    }
}
