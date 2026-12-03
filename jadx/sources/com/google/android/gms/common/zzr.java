package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.p8f;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new p8f(26);
    public final boolean a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;

    public zzr(int i, int i2, long j, String str, boolean z) {
        int i3;
        int i4;
        this.a = z;
        this.b = str;
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i5 = 0;
        while (true) {
            i3 = 1;
            if (i5 >= 6) {
                i4 = 1;
                break;
            }
            i4 = iArr[i5];
            int i6 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i6 == i) {
                break;
            } else {
                i5++;
            }
        }
        this.c = i4 - 1;
        int[] iArr2 = {1, 2, 3};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            if (i9 == i2) {
                i3 = i8;
                break;
            }
        }
        this.d = i3 - 1;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        tmd.l(parcel, 2, this.b, false);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d);
        tmd.r(parcel, 5, 8);
        parcel.writeLong(this.e);
        tmd.t(parcel, iS);
    }
}
