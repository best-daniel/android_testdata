package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a06 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tr5[] b;

    public /* synthetic */ a06(tr5[] tr5VarArr, int i) {
        this.a = i;
        this.b = tr5VarArr;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        fr5 fr5Var;
        qc qcVar;
        fr5 fr5Var2;
        qc qcVar2;
        int i = this.a;
        iic iicVar = iic.a;
        tr5[] tr5VarArr = this.b;
        switch (i) {
            case 0:
                tr5 tr5Var = tr5VarArr[0];
                if (tr5Var != null && (fr5Var = tr5Var.e) != null && (qcVar = fr5Var.o) != null) {
                    qcVar.y();
                }
                break;
            default:
                tr5 tr5Var2 = tr5VarArr[0];
                if (tr5Var2 != null && (fr5Var2 = tr5Var2.e) != null && (qcVar2 = fr5Var2.o) != null) {
                    qcVar2.y();
                }
                break;
        }
        return iicVar;
    }
}
