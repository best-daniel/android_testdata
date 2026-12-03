package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g66 extends a4 implements Serializable {
    public static final g66 b;
    public static final g66 c;
    public final transient b66 a;

    static {
        f45 f45Var = b66.b;
        b = new g66(up9.e);
        c = new g66(b66.u(nl9.c));
    }

    public g66(b66 b66Var) {
        this.a = b66Var;
    }

    @Override // defpackage.a4
    public final i66 a() {
        b66 b66Var = this.a;
        if (b66Var.isEmpty()) {
            int i = i66.c;
            return bq9.Z;
        }
        nl9 nl9Var = nl9.c;
        return new cq9(b66Var, h98.c);
    }
}
