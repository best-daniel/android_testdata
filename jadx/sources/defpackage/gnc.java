package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gnc implements Comparable, Serializable {
    public static final gnc c = new gnc(0, 0);
    public final long a;
    public final long b;

    public gnc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gnc gncVar = (gnc) obj;
        gncVar.getClass();
        long j = gncVar.a;
        long j2 = this.a;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.b, gncVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gnc)) {
            return false;
        }
        gnc gncVar = (gnc) obj;
        return this.a == gncVar.a && this.b == gncVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.a ^ this.b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        rjf.d(this.a, bArr, 0, 0, 4);
        bArr[8] = 45;
        rjf.d(this.a, bArr, 9, 4, 6);
        bArr[13] = 45;
        rjf.d(this.a, bArr, 14, 6, 8);
        bArr[18] = 45;
        rjf.d(this.b, bArr, 19, 0, 2);
        bArr[23] = 45;
        rjf.d(this.b, bArr, 24, 2, 8);
        return zob.i(bArr);
    }
}
