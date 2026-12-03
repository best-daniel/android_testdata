package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ga9 extends u16 {
    public final String b;
    public final byte[] c;

    public ga9(byte[] bArr, String str) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ga9.class != obj.getClass()) {
            return false;
        }
        ga9 ga9Var = (ga9) obj;
        return this.b.equals(ga9Var.b) && Arrays.equals(this.c, ga9Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ksb.h(527, 31, this.b);
    }

    @Override // defpackage.u16
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
