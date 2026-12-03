package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ev7 implements hh8 {
    public final e77 a;
    public final hh8 b;
    public int c = -1;

    public ev7(e77 e77Var, hh8 hh8Var) {
        this.a = e77Var;
        this.b = hh8Var;
    }

    @Override // defpackage.hh8
    public final void a(Object obj) {
        int i = this.c;
        int i2 = this.a.g;
        if (i != i2) {
            this.c = i2;
            this.b.a(obj);
        }
    }
}
