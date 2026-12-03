package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f77 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ i46 b;

    public /* synthetic */ f77(i46 i46Var, int i) {
        this.a = i;
        this.b = i46Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        i46 i46Var = this.b;
        switch (i) {
            case 0:
                y35 y35Var = (y35) i46Var.c;
                if (y35Var != null) {
                    ((t58) i46Var.d).i(y35Var);
                }
                break;
            default:
                y35 y35Var2 = (y35) i46Var.c;
                if (y35Var2 == null) {
                    y35Var2 = new y35(i46Var, 1);
                    i46Var.c = y35Var2;
                }
                ((t58) i46Var.d).f(y35Var2);
                break;
        }
    }
}
