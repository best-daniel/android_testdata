package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br5 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tr5 b;
    public final /* synthetic */ fr5 c;

    public /* synthetic */ br5(int i, fr5 fr5Var, tr5 tr5Var) {
        this.a = i;
        this.b = tr5Var;
        this.c = fr5Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        zv3 zv3Var;
        int i = this.a;
        iic iicVar = iic.a;
        fr5 fr5Var = this.c;
        tr5 tr5Var = this.b;
        switch (i) {
            case 0:
                Intent intent = (Intent) obj;
                bb5 bb5Var = (bb5) obj2;
                intent.getClass();
                bb5Var.getClass();
                jr5 jr5Var = tr5Var.E1;
                if (jr5Var != null) {
                    zv3Var = jr5Var.c;
                    if (!fr5Var.b() || !tr5Var.getInSight()) {
                        zv3Var = null;
                    }
                } else {
                    zv3Var = null;
                }
                if (zv3Var == null) {
                    bb5Var.invoke(0, null);
                } else {
                    zv3Var.invoke(intent, bb5Var);
                }
                break;
            default:
                tr5Var.a.post(new hw3(fr5Var, 19));
                break;
        }
        return iicVar;
    }
}
