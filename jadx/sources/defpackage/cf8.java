package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class cf8 {
    public final d78 a = new d78(new ne8[16]);
    public final g68 b = new g68(10);

    public boolean a(il7 il7Var, uv6 uv6Var, s7b s7bVar, boolean z) {
        d78 d78Var = this.a;
        Object[] objArr = d78Var.a;
        int i = d78Var.c;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((ne8) objArr[i2]).a(il7Var, uv6Var, s7bVar, z) || z2;
        }
        return z2;
    }

    public void b(s7b s7bVar) {
        d78 d78Var = this.a;
        int i = d78Var.c;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((ne8) d78Var.a[i]).d.b == 0) {
                d78Var.l(i);
            }
        }
    }
}
