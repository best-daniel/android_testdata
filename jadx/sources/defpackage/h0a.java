package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m30 b;

    public /* synthetic */ h0a(m30 m30Var, int i) {
        this.a = i;
        this.b = m30Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        m30 m30Var = this.b;
        switch (i) {
            case 0:
                ((b94) obj).getClass();
                m30Var.b = true;
                return new qz6(m30Var, 9);
            default:
                ea5 ea5Var = (ea5) obj;
                ea5Var.getClass();
                m30Var.q(ea5Var);
                return iic.a;
        }
    }
}
