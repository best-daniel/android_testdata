package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hz6 {
    public final a9a a;
    public final e53 b;
    public final q68 c;

    public hz6(a9a a9aVar, e53 e53Var) {
        this.a = a9aVar;
        this.b = e53Var;
        long[] jArr = qaa.a;
        this.c = new q68();
    }

    public final bb5 a(int i, Object obj, Object obj2) {
        q68 q68Var = this.c;
        gz6 gz6Var = (gz6) q68Var.g(obj);
        int i2 = 17;
        if (gz6Var != null && gz6Var.c == i && rg6.d(gz6Var.b, obj2)) {
            z23 z23Var = gz6Var.d;
            if (z23Var != null) {
                return z23Var;
            }
            z23 z23Var2 = new z23(new zv3(i2, gz6Var.e, gz6Var), true, 818252804);
            gz6Var.d = z23Var2;
            return z23Var2;
        }
        gz6 gz6Var2 = new gz6(this, i, obj, obj2);
        q68Var.m(obj, gz6Var2);
        z23 z23Var3 = gz6Var2.d;
        if (z23Var3 != null) {
            return z23Var3;
        }
        z23 z23Var4 = new z23(new zv3(i2, this, gz6Var2), true, 818252804);
        gz6Var2.d = z23Var4;
        return z23Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        gz6 gz6Var = (gz6) this.c.g(obj);
        if (gz6Var != null) {
            return gz6Var.b;
        }
        iz6 iz6Var = (iz6) this.b.invoke();
        int iD = iz6Var.d(obj);
        if (iD != -1) {
            return iz6Var.c(iD);
        }
        return null;
    }
}
