package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.px3;
import defpackage.tmd;
import defpackage.wbd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new wbd(21);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zzap(int i, int i2, int i3, int i4) {
        brf.j("Start hour must be in range [0, 23].", i >= 0 && i <= 23);
        brf.j("Start minute must be in range [0, 59].", i2 >= 0 && i2 <= 59);
        brf.j("End hour must be in range [0, 23].", i3 >= 0 && i3 <= 23);
        brf.j("End minute must be in range [0, 59].", i4 >= 0 && i4 <= 59);
        brf.j("Parameters can't be all 0.", ((i + i2) + i3) + i4 > 0);
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzap)) {
            return false;
        }
        zzap zzapVar = (zzap) obj;
        return this.a == zzapVar.a && this.b == zzapVar.b && this.c == zzapVar.c && this.d == zzapVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        int i = this.a;
        int length = String.valueOf(i).length();
        int i2 = this.b;
        int length2 = String.valueOf(i2).length();
        int i3 = this.c;
        int length3 = String.valueOf(i3).length();
        int i4 = this.d;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 10 + length3 + 12 + String.valueOf(i4).length() + 1);
        px3.u(sb, "UserPreferredSleepWindow [startHour=", i, ", startMinute=", i2);
        px3.u(sb, ", endHour=", i3, ", endMinute=", i4);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        brf.h(parcel);
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d);
        tmd.t(parcel, iS);
    }
}
