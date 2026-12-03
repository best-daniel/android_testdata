package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.iu7;
import defpackage.j8c;
import defpackage.k8c;
import defpackage.kdf;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.px3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Timestamp implements Comparable<Timestamp>, Parcelable {
    public static final Parcelable.Creator<Timestamp> CREATOR = new iu7(18);
    public final long a;
    public final int b;

    public Timestamp(long j, int i) {
        if (i < 0 || i >= 1000000000) {
            oq3.m(oe9.j(i, "Timestamp nanoseconds out of range: "));
            throw null;
        }
        if (-62135596800L > j || j >= 253402300800L) {
            oq3.m(px3.h(j, "Timestamp seconds out of range: "));
            throw null;
        }
        this.a = j;
        this.b = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Timestamp timestamp) {
        Timestamp timestamp2 = timestamp;
        timestamp2.getClass();
        Function1[] function1Arr = {j8c.b, k8c.b};
        for (int i = 0; i < 2; i++) {
            Function1 function1 = function1Arr[i];
            int iE = kdf.e((Comparable) function1.invoke(this), (Comparable) function1.invoke(timestamp2));
            if (iE != 0) {
                return iE;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        int iE;
        if (obj != this) {
            if (obj instanceof Timestamp) {
                Timestamp timestamp = (Timestamp) obj;
                Function1[] function1Arr = {j8c.b, k8c.b};
                for (int i = 0; i < 2; i++) {
                    Function1 function1 = function1Arr[i];
                    iE = kdf.e((Comparable) function1.invoke(this), (Comparable) function1.invoke(timestamp));
                    if (iE != 0) {
                        if (iE == 0) {
                        }
                    }
                }
                iE = 0;
                if (iE == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.a;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timestamp(seconds=");
        sb.append(this.a);
        sb.append(", nanoseconds=");
        return oe9.n(sb, this.b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
    }
}
