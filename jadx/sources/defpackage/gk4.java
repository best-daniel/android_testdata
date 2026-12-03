package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gk4 extends gv {
    public final ik4 b;

    public gk4(boolean z, ik4 ik4Var) {
        super(z);
        this.b = ik4Var;
    }

    public boolean equals(Object obj) {
        if (obj instanceof gk4) {
            return this.b.equals(((gk4) obj).b);
        }
        return false;
    }
}
