package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g24 implements wv2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g24(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.wv2
    public final long a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                h24 h24Var = (h24) obj;
                long j = ((dx9) h24Var.H1.b).c;
                if (j != 16) {
                    return j;
                }
                xw9 xw9Var = (xw9) ijf.d(h24Var, bx9.a);
                if (xw9Var != null) {
                    long j2 = xw9Var.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((qv2) ijf.d(h24Var, be3.a)).a;
            case 1:
                return ((dx9) obj).c;
            default:
                return ((ilb) obj).b;
        }
    }
}
