package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d16;
import defpackage.dh8;
import defpackage.tmd;
import defpackage.yn7;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PinConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PinConfig> CREATOR = new b();
    public final int a;
    public final int b;
    public final Glyph c;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class Glyph extends AbstractSafeParcelable {
        public static final Parcelable.Creator<Glyph> CREATOR = new a();
        public String a;
        public yn7 b;
        public int c;
        public int d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            yn7 yn7Var = glyph.b;
            if (this.c != glyph.c || !Objects.equals(this.a, glyph.a) || this.d != glyph.d) {
                return false;
            }
            yn7 yn7Var2 = this.b;
            if ((yn7Var2 == null && yn7Var != null) || (yn7Var2 != null && yn7Var == null)) {
                return false;
            }
            if (yn7Var2 == null || yn7Var == null) {
                return true;
            }
            return Objects.equals(dh8.p((d16) yn7Var2.b), dh8.p((d16) yn7Var.b));
        }

        public final int hashCode() {
            return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iS = tmd.s(parcel, 20293);
            tmd.l(parcel, 2, this.a, false);
            yn7 yn7Var = this.b;
            tmd.g(parcel, 3, yn7Var == null ? null : ((d16) yn7Var.b).asBinder());
            int i2 = this.c;
            tmd.r(parcel, 4, 4);
            parcel.writeInt(i2);
            int i3 = this.d;
            tmd.r(parcel, 5, 4);
            parcel.writeInt(i3);
            tmd.t(parcel, iS);
        }
    }

    public PinConfig(int i, int i2, Glyph glyph) {
        this.a = i;
        this.b = i2;
        this.c = glyph;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.b);
        tmd.k(parcel, 4, this.c, i, false);
        tmd.t(parcel, iS);
    }
}
