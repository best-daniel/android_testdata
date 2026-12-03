package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {
    public final Object a;
    public final ba9 b;
    public final nj0 c;

    public ii0(Object obj, ba9 ba9Var, nj0 nj0Var) {
        if (obj == null) {
            s16.u("Null payload");
            throw null;
        }
        this.a = obj;
        this.b = ba9Var;
        this.c = nj0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) obj;
        if (!this.a.equals(ii0Var.a) || !this.b.equals(ii0Var.b)) {
            return false;
        }
        nj0 nj0Var = ii0Var.c;
        nj0 nj0Var2 = this.c;
        if (nj0Var2 == null) {
            return nj0Var == null;
        }
        return nj0Var2.equals(nj0Var);
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        nj0 nj0Var = this.c;
        return ((nj0Var == null ? 0 : nj0Var.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + ", productData=" + this.c + ", eventContext=null}";
    }
}
