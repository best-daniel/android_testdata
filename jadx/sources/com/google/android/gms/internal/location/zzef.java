package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import defpackage.brf;
import defpackage.d2d;
import defpackage.dpe;
import defpackage.lmf;
import defpackage.ph7;
import defpackage.tmd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzef extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzef> CREATOR = new dpe(0);
    public final LocationRequest a;

    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0 A[LOOP:0: B:47:0x00ce->B:48:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    public zzef(LocationRequest locationRequest, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        int i;
        boolean z5;
        zzd zzdVar;
        boolean z6;
        WorkSource workSource;
        int size;
        ph7 ph7Var = new ph7(locationRequest.a, locationRequest.a());
        long jC = locationRequest.c();
        int i2 = 0;
        brf.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", jC == -1 || jC >= 0);
        ph7Var.c = jC;
        long j2 = locationRequest.d;
        brf.a("maxUpdateDelayMillis must be greater than or equal to 0", j2 >= 0);
        ph7Var.d = j2;
        long j3 = locationRequest.e;
        brf.a("durationMillis must be greater than 0", j3 > 0);
        ph7Var.e = j3;
        int i3 = locationRequest.f;
        brf.a("maxUpdates must be greater than 0", i3 > 0);
        ph7Var.f = i3;
        float f = locationRequest.g;
        brf.a("minUpdateDistanceMeters must be greater than or equal to 0", f >= 0.0f);
        ph7Var.g = f;
        ph7Var.h = locationRequest.X;
        long j4 = locationRequest.Y;
        ph7Var.c(j4 == -1 ? locationRequest.b : j4);
        ph7Var.b(locationRequest.Z);
        int i4 = locationRequest.y1;
        if (i4 != 0 && i4 != 1) {
            if (i4 == 2) {
                i = 2;
            } else {
                i = i4;
                z5 = false;
            }
            brf.c(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
            ph7Var.k = i4;
            ph7Var.l = locationRequest.z1;
            ph7Var.m = locationRequest.A1;
            zzdVar = locationRequest.B1;
            if (zzdVar != null || zzdVar.f == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            brf.b(z6);
            ph7Var.n = zzdVar;
            if (arrayList != null) {
                if (arrayList.isEmpty()) {
                    workSource = null;
                } else {
                    workSource = new WorkSource();
                    size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ClientIdentity clientIdentity = (ClientIdentity) obj;
                        d2d.a(workSource, clientIdentity.a, clientIdentity.b);
                    }
                }
                ph7Var.m = workSource;
            }
            if (z) {
                ph7Var.b(1);
            }
            if (z2) {
                ph7Var.k = 2;
            }
            if (z3) {
                ph7Var.l = true;
            }
            if (z4) {
                ph7Var.h = true;
            }
            if (j != Long.MAX_VALUE) {
                ph7Var.c(j);
            }
            this.a = ph7Var.a();
        }
        i = i4;
        z5 = true;
        brf.c(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
        ph7Var.k = i4;
        ph7Var.l = locationRequest.z1;
        ph7Var.m = locationRequest.A1;
        zzdVar = locationRequest.B1;
        if (zzdVar != null) {
            z6 = true;
        } else {
            z6 = true;
        }
        brf.b(z6);
        ph7Var.n = zzdVar;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ClientIdentity clientIdentity2 = (ClientIdentity) obj2;
                    d2d.a(workSource, clientIdentity2.a, clientIdentity2.b);
                }
            }
            ph7Var.m = workSource;
        }
        if (z) {
            ph7Var.b(1);
        }
        if (z2) {
            ph7Var.k = 2;
        }
        if (z3) {
            ph7Var.l = true;
        }
        if (z4) {
            ph7Var.h = true;
        }
        if (j != Long.MAX_VALUE) {
            ph7Var.c(j);
        }
        this.a = ph7Var.a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzef) {
            return lmf.a(this.a, ((zzef) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 1, this.a, i, false);
        tmd.t(parcel, iS);
    }
}
