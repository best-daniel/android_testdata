package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.g8a;
import defpackage.oq3;
import defpackage.p8f;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientation> CREATOR = new p8f(2);
    public final float[] a;
    public final float b;
    public final float c;
    public final long d;
    public final byte e;
    public final float f;
    public final float g;

    public DeviceOrientation(float[] fArr, float f, float f2, long j, byte b, float f3, float f4) {
        if (!(fArr != null && fArr.length == 4)) {
            oq3.n("Input attitude array should be of length 4.");
            throw null;
        }
        if (!((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true)) {
            oq3.n("Input attitude cannot contain NaNs.");
            throw null;
        }
        if (j < 0) {
            g8a.b();
            throw null;
        }
        this.a = fArr;
        float f5 = f % 360.0f;
        this.b = f5 < 0.0f ? f5 + 360.0f : f5;
        this.c = Math.max(0.0f, Math.min(f2, 180.0f));
        this.f = f3;
        this.g = Math.max(0.0f, Math.min(f4, 180.0f));
        this.d = j;
        this.e = (byte) (((byte) (((byte) (b | 16)) | 4)) | 8);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeviceOrientation) {
                DeviceOrientation deviceOrientation = (DeviceOrientation) obj;
                byte b = deviceOrientation.e;
                byte b2 = this.e;
                boolean z = ((b2 & 32) != 0) == ((b & 32) != 0) && ((b2 & 32) == 0 || Float.compare(this.f, deviceOrientation.f) == 0);
                boolean z2 = ((b2 & 64) != 0) == ((b & 64) != 0) && ((b2 & 64) == 0 || Float.compare(this.g, deviceOrientation.g) == 0);
                if (Float.compare(this.b, deviceOrientation.b) != 0 || Float.compare(this.c, deviceOrientation.c) != 0 || !z || !z2 || this.d != deviceOrientation.d || !Arrays.equals(this.a, deviceOrientation.a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.g), Long.valueOf(this.d), this.a, Byte.valueOf(this.e)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceOrientation[attitude=");
        sb.append(Arrays.toString(this.a));
        sb.append(", headingDegrees=");
        sb.append(this.b);
        sb.append(", headingErrorDegrees=");
        sb.append(this.c);
        if ((this.e & 64) != 0) {
            sb.append(", conservativeHeadingErrorDegrees=");
            sb.append(this.g);
        }
        sb.append(", elapsedRealtimeNs=");
        sb.append(this.d);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.e(parcel, (float[]) this.a.clone());
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(this.b);
        tmd.r(parcel, 5, 4);
        parcel.writeFloat(this.c);
        tmd.r(parcel, 6, 8);
        parcel.writeLong(this.d);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(this.e);
        tmd.r(parcel, 8, 4);
        parcel.writeFloat(this.f);
        tmd.r(parcel, 9, 4);
        parcel.writeFloat(this.g);
        tmd.t(parcel, iS);
    }
}
