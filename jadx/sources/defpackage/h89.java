package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class h89 {
    public final s58 a = new s58();
    public e89 b;
    public int c;
    public uv6 d;

    public final void a() {
        e89 e89Var = this.b;
        if (e89Var == null) {
            return;
        }
        this.b = null;
        this.a.b(new d89(e89Var));
    }

    public final void b(long j) {
        if (this.b != null) {
            return;
        }
        e89 e89Var = new e89(j);
        this.b = e89Var;
        this.a.b(e89Var);
    }

    public final void c() {
        e89 e89Var = this.b;
        if (e89Var == null) {
            return;
        }
        this.b = null;
        this.a.b(new f89(e89Var));
    }
}
