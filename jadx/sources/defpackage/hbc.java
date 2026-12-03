package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hbc {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public hbc(int i, byte[] bArr, int i2, int i3) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hbc.class != obj.getClass()) {
            return false;
        }
        hbc hbcVar = (hbc) obj;
        return this.a == hbcVar.a && this.c == hbcVar.c && this.d == hbcVar.d && Arrays.equals(this.b, hbcVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
