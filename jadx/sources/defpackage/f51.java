package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f51 {
    public final byte[] a;

    public f51(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        this.a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    public static f51 a(byte[] bArr) {
        if (bArr != null) {
            return new f51(bArr, bArr.length);
        }
        s16.u("data must be non-null");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f51) {
            return Arrays.equals(((f51) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return "Bytes(" + znd.b(this.a) + ")";
    }
}
