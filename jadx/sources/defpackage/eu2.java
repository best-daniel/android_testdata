package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eu2 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i14 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu2(i14 i14Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = i14Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        i14 i14Var = this.b;
        switch (i) {
            case 0:
                return new eu2(i14Var, jf3Var, 0);
            default:
                return new eu2(i14Var, jf3Var, 1);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((eu2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        int i = this.a;
        i14 i14Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                byte[] bArrF = i14Var.c.f(i14Var.b.concat("/secure-program.js"));
                dpa dpaVar = null;
                if (bArrF != null) {
                    String str = new String(bArrF, zq1.a);
                    if (str.length() != 0) {
                        dpaVar = new dpa(str, cn4.a, cpa.Bundle, null, null);
                    }
                }
                if (dpaVar != null) {
                    Set set = cqa.j;
                    Integer numB = ite.b(dpaVar.a);
                    if (numB != null) {
                        iIntValue = numB.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                return new lr8(dpaVar, new Integer(iIntValue));
            default:
                mwc.g(obj);
                return i14Var.c.f(i14Var.b.concat("/vocabulary.json"));
        }
    }
}
