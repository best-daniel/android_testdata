package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f54 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ f54(m54 m54Var, int i) {
        this.a = i;
        this.b = m54Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        m54 m54Var = this.b;
        switch (i) {
            case 0:
                m83 m83Var = m54Var.i;
                if (m83Var != null) {
                    m83Var.invoke();
                }
                return iic.a;
            default:
                synchronized (m54Var.l) {
                    if (m54Var.m != g54.a) {
                        m54Var.n = true;
                        i13 i13Var = m54Var.o;
                        m54Var.o = null;
                        if (i13Var != null) {
                            i13Var.S(iic.a);
                        }
                    }
                }
                return iic.a;
        }
    }
}
