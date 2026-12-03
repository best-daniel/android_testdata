package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cg3 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lha b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg3(lha lhaVar, jf3 jf3Var, int i) {
        super(3, jf3Var);
        this.a = i;
        this.b = lhaVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        lha lhaVar = this.b;
        jf3 jf3Var = (jf3) obj3;
        switch (i) {
            case 0:
                return new cg3(lhaVar, jf3Var, 0).invokeSuspend(iicVar);
            default:
                return new cg3(lhaVar, jf3Var, 1).invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        lha lhaVar = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                cy2 cy2VarK = lhaVar.k();
                String strT = lhaVar.t();
                cy2VarK.getClass();
                a14 a14Var = (a14) cy2VarK.d.get(strT);
                return Boolean.valueOf(a14Var != null ? a14Var.i : false);
            default:
                mwc.g(obj);
                cy2 cy2VarK2 = lhaVar.k();
                String strT2 = lhaVar.t();
                cy2VarK2.getClass();
                a14 a14Var2 = (a14) cy2VarK2.d.get(strT2);
                return Boolean.valueOf(a14Var2 != null ? a14Var2.i : false);
        }
    }
}
