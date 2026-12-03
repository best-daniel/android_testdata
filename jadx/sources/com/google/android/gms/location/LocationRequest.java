package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.d2d;
import defpackage.g8a;
import defpackage.hnf;
import defpackage.j9d;
import defpackage.lmf;
import defpackage.tg5;
import defpackage.tmd;
import defpackage.xpe;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new j9d(23);
    public final WorkSource A1;
    public final zzd B1;
    public final boolean X;
    public final long Y;
    public final int Z;
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final float g;
    public final int y1;
    public final boolean z1;

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, boolean z2, WorkSource workSource, zzd zzdVar) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4 != Long.MAX_VALUE ? Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j5) : j5;
        this.f = i2;
        this.g = f;
        this.X = z;
        this.Y = j6;
        this.Z = i3;
        this.y1 = i4;
        this.z1 = z2;
        this.A1 = workSource;
        this.B1 = zzdVar;
    }

    public static String l(long j) {
        String string;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb = xpe.b;
        synchronized (sb) {
            sb.setLength(0);
            xpe.a(j, sb);
            string = sb.toString();
        }
        return string;
    }

    public final long a() {
        if (this.a == 105) {
            return Long.MAX_VALUE;
        }
        return this.b;
    }

    public final long c() {
        long j = this.c;
        return j == -1 ? this.b / 2 : j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        boolean zF = f();
        int i = locationRequest.a;
        int i2 = this.a;
        if (i2 != i) {
            return false;
        }
        if ((i2 == 105 || this.b == locationRequest.b) && c() == locationRequest.c() && zF == locationRequest.f()) {
            return (!zF || this.d == locationRequest.d) && this.e == locationRequest.e && this.f == locationRequest.f && this.g == locationRequest.g && this.X == locationRequest.X && this.Z == locationRequest.Z && this.y1 == locationRequest.y1 && this.z1 == locationRequest.z1 && this.A1.equals(locationRequest.A1) && lmf.a(this.B1, locationRequest.B1);
        }
        return false;
    }

    public final boolean f() {
        long j = this.d;
        return j > 0 && (j >> 1) >= a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(a()), Long.valueOf(c()), this.A1});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i = this.a;
        long j = this.d;
        if (i == 105) {
            sb.append(hnf.d(i));
            if (j > 0) {
                sb.append("/");
                xpe.a(j, sb);
            }
        } else {
            sb.append("@");
            if (f()) {
                xpe.a(a(), sb);
                sb.append("/");
                xpe.a(j, sb);
            } else {
                xpe.a(a(), sb);
            }
            sb.append(" ");
            sb.append(hnf.d(i));
        }
        long j2 = this.c;
        if (i == 105 || j2 != -1) {
            sb.append(", minUpdateInterval=");
            sb.append(l(j2));
        }
        float f = this.g;
        if (f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(f);
        }
        long j3 = this.Y;
        if (j3 != -1) {
            sb.append(", maxUpdateAge=");
            sb.append(l(j3));
        }
        long j4 = this.e;
        if (j4 != Long.MAX_VALUE) {
            sb.append(", duration=");
            xpe.a(j4, sb);
        }
        int i2 = this.f;
        if (i2 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(i2);
        }
        int i3 = this.y1;
        if (i3 != 0) {
            sb.append(", ");
            if (i3 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i3 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i3 != 2) {
                    g8a.b();
                    return null;
                }
                str = "THROTTLE_NEVER";
            }
            sb.append(str);
        }
        int i4 = this.Z;
        if (i4 != 0) {
            sb.append(", ");
            sb.append(tg5.m(i4));
        }
        if (this.X) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.z1) {
            sb.append(", bypass");
        }
        WorkSource workSource = this.A1;
        if (!d2d.b(workSource)) {
            sb.append(", ");
            sb.append(workSource);
        }
        zzd zzdVar = this.B1;
        if (zzdVar != null) {
            sb.append(", impersonation=");
            sb.append(zzdVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        long jA = a();
        tmd.r(parcel, 2, 8);
        parcel.writeLong(jA);
        long jC = c();
        tmd.r(parcel, 3, 8);
        parcel.writeLong(jC);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.f);
        tmd.r(parcel, 7, 4);
        parcel.writeFloat(this.g);
        tmd.r(parcel, 8, 8);
        parcel.writeLong(this.d);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(this.X ? 1 : 0);
        tmd.r(parcel, 10, 8);
        parcel.writeLong(this.e);
        long j = this.Y;
        if (j == -1) {
            j = this.b;
        }
        tmd.r(parcel, 11, 8);
        parcel.writeLong(j);
        tmd.r(parcel, 12, 4);
        parcel.writeInt(this.Z);
        tmd.r(parcel, 13, 4);
        parcel.writeInt(this.y1);
        tmd.r(parcel, 15, 4);
        parcel.writeInt(this.z1 ? 1 : 0);
        tmd.k(parcel, 16, this.A1, i, false);
        tmd.k(parcel, 17, this.B1, i, false);
        tmd.t(parcel, iS);
    }
}
