package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag4 {
    public c96 a;
    public j97 b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ag4) {
            ag4 ag4Var = (ag4) obj;
            if (this.a == ag4Var.a && this.b == ag4Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "E2EEOptions(keyProvider=" + this.a + ", encryptionType=" + this.b + ')';
    }
}
