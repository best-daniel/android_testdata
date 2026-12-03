package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i99 implements g05 {
    public final BigInteger a;

    public i99(BigInteger bigInteger) {
        this.a = bigInteger;
    }

    @Override // defpackage.g05
    public final int a() {
        return 1;
    }

    @Override // defpackage.g05
    public final BigInteger b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i99) {
            return this.a.equals(((i99) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
