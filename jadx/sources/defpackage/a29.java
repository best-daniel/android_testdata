package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a29 implements b29 {
    public final ab9 a;
    public final String b;
    public final za9 c;
    public final za9 d;

    public a29(ab9 ab9Var, String str, za9 za9Var, za9 za9Var2) {
        this.a = ab9Var;
        this.b = str;
        this.c = za9Var;
        this.d = za9Var2;
    }

    @Override // defpackage.b29
    public final ab9 a() {
        return this.a;
    }

    @Override // defpackage.b29
    public final String b() {
        za9 za9Var = this.d;
        if (za9Var == null) {
            za9Var = this.c;
        }
        String str = za9Var.c;
        str.getClass();
        return str;
    }

    public final String c() {
        String str = this.a.c;
        str.getClass();
        return oe9.m(str, ":", this.b);
    }
}
