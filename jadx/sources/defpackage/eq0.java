package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eq0 implements dt9 {
    public final dm6 a;

    public /* synthetic */ eq0(dm6 dm6Var) {
        this.a = dm6Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eq0) {
            return this.a.equals(((eq0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.a + ")";
    }
}
