package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dpe;
import defpackage.oq3;
import defpackage.px3;
import defpackage.tmd;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzej extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzej> CREATOR = new dpe(2);
    public final int X;
    public final int Y;
    public final String a;
    public final long b;
    public final short c;
    public final double d;
    public final double e;
    public final float f;
    public final int g;

    public zzej(String str, int i, short s, double d, double d2, float f, long j, int i2, int i3) {
        if (str == null) {
            oq3.n("requestId is null");
            throw null;
        }
        if (f <= 0.0f) {
            StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 16);
            sb.append("invalid radius: ");
            sb.append(f);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d > 90.0d || d < -90.0d) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(d).length() + 18);
            sb2.append("invalid latitude: ");
            sb2.append(d);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d2 > 180.0d || d2 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d2).length() + 19);
            sb3.append("invalid longitude: ");
            sb3.append(d2);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i4 = i & 15;
        if (i4 == 0) {
            oq3.n(px3.g(i, "No supported transition specified: ", new StringBuilder(String.valueOf(i).length() + 35)));
            throw null;
        }
        this.c = s;
        this.a = str;
        this.d = d;
        this.e = d2;
        this.f = f;
        this.b = j;
        this.g = i4;
        this.X = i2;
        this.Y = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzej) {
            zzej zzejVar = (zzej) obj;
            if (this.f == zzejVar.f && this.d == zzejVar.d && this.e == zzejVar.e && this.c == zzejVar.c && this.g == zzejVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.d);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.e);
        return ((((Float.floatToIntBits(this.f) + ((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31)) * 31) + this.c) * 31) + this.g;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s = this.c;
        if (s != -1) {
            str = s != 1 ? "UNKNOWN" : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.g), Double.valueOf(this.d), Double.valueOf(this.e), Float.valueOf(this.f), Integer.valueOf(this.X / 1000), Integer.valueOf(this.Y), Long.valueOf(this.b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.r(parcel, 2, 8);
        parcel.writeLong(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 4, 8);
        parcel.writeDouble(this.d);
        tmd.r(parcel, 5, 8);
        parcel.writeDouble(this.e);
        tmd.r(parcel, 6, 4);
        parcel.writeFloat(this.f);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(this.g);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(this.X);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(this.Y);
        tmd.t(parcel, iS);
    }
}
