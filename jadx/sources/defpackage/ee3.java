package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 {
    public final iz0 a;
    public final ji1 b;

    public ee3(iz0 iz0Var, ji1 ji1Var) {
        this.a = iz0Var;
        this.b = ji1Var;
    }

    public final String toString() {
        ji1 ji1Var = this.b;
        th3 th3Var = (th3) ji1Var.e.get(th3.c);
        String str = th3Var != null ? th3Var.b : null;
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        g5f.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        sb.append(string);
        sb.append(str != null ? oe9.m("[", str, "](") : "(");
        sb.append("currentBounds()=");
        sb.append(this.a.invoke());
        sb.append(", continuation=");
        sb.append(ji1Var);
        sb.append(')');
        return sb.toString();
    }
}
