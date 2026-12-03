package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hc3 {
    public static final o58 a;

    static {
        qw9 qw9Var = dw2.e;
        int i = qw9Var.c;
        ec3 ec3Var = new ec3(qw9Var, qw9Var, 1);
        int i2 = qw9Var.c;
        fi8 fi8Var = dw2.x;
        int i3 = (fi8Var.c << 6) | i2;
        gc3 gc3Var = new gc3(qw9Var, fi8Var, 0);
        int i4 = (i2 << 6) | fi8Var.c;
        gc3 gc3Var2 = new gc3(fi8Var, qw9Var, 0);
        o58 o58Var = oa6.a;
        o58 o58Var2 = new o58();
        o58Var2.i(i | (i << 6), ec3Var);
        o58Var2.i(i3, gc3Var);
        o58Var2.i(i4, gc3Var2);
        a = o58Var2;
    }
}
