package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gu1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ p73 c;

    public /* synthetic */ gu1(p73 p73Var, String str) {
        this.a = 2;
        this.c = p73Var;
        this.b = str;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        vf2 vf2Var;
        String str;
        int i = this.a;
        iic iicVar = iic.a;
        String str2 = this.b;
        p73 p73Var = this.c;
        switch (i) {
            case 0:
                if (str2 != null) {
                    r93.z(p73Var, str2);
                }
                return iicVar;
            case 1:
                if (str2 != null) {
                    r93.z(p73Var, str2);
                }
                return iicVar;
            default:
                m92 m92VarG = r93.g(p73Var, str2);
                return (m92VarG == null || (vf2Var = m92VarG.d) == null || (str = vf2Var.a) == null) ? "" : str;
        }
    }

    public /* synthetic */ gu1(String str, p73 p73Var, int i) {
        this.a = i;
        this.b = str;
        this.c = p73Var;
    }
}
