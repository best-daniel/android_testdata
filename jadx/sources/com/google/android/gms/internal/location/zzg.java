package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.DeviceOrientationRequest;
import defpackage.dpe;
import defpackage.hqf;
import defpackage.lmf;
import defpackage.oq3;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzg> CREATOR = new dpe(14);
    public static final DeviceOrientationRequest b;
    public final DeviceOrientationRequest a;

    static {
        if (20000 < 0 || 20000 >= Long.MAX_VALUE) {
            oq3.n(hqf.c("Invalid interval: %s should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.", 20000L));
        } else {
            b = new DeviceOrientationRequest(20000L, false);
        }
    }

    public zzg(DeviceOrientationRequest deviceOrientationRequest) {
        this.a = deviceOrientationRequest;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzg) {
            return lmf.a(this.a, ((zzg) obj).a);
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
