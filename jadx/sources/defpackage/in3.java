package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class in3 extends gv {
    public final kn3 b;

    public in3(boolean z, kn3 kn3Var) {
        super(z);
        this.b = kn3Var;
    }

    public boolean equals(Object obj) {
        if (obj instanceof in3) {
            return this.b.equals(((in3) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ (!this.a ? 1 : 0);
    }
}
