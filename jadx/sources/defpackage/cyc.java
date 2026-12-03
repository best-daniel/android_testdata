package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cyc extends utb implements bb5 {
    public final /* synthetic */ bg6 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y68 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ dt0 f;
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyc(bg6 bg6Var, String str, String str2, y68 y68Var, String str3, dt0 dt0Var, String str4, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = bg6Var;
        this.b = str;
        this.c = str2;
        this.d = y68Var;
        this.e = str3;
        this.f = dt0Var;
        this.g = str4;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new cyc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        cyc cycVar = (cyc) create((xh3) obj, (jf3) obj2);
        iic iicVar = iic.a;
        cycVar.invokeSuspend(iicVar);
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        bg6 bg6Var;
        jf3 jf3Var;
        Object next;
        mwc.g(obj);
        y68 y68Var = this.d;
        ryc rycVar = (ryc) y68Var.getValue();
        iic iicVar = iic.a;
        if (rycVar == null && (bg6Var = this.a) != null) {
            jyc.b.getClass();
            Iterator it = jyc.e.iterator();
            do {
                jf3Var = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((jyc) next).a.equals(this.c));
            jyc jycVar = (jyc) next;
            if (jycVar == null) {
                jycVar = jyc.User;
            }
            x23 x23Var = bg6Var.a;
            xh3 xh3Var = bg6Var.c;
            ryc rycVar2 = new ryc(this.b, jycVar, x23Var, xh3Var);
            rycVar2.j = bg6Var.b;
            y68Var.setValue(rycVar2);
            uof.b(this.e, this.f, this.g, (qyc) rycVar2.f.getValue());
            if (!rycVar2.m) {
                rycVar2.m = true;
                l21 l21VarA = a4f.a(Integer.MAX_VALUE, null, null, 6);
                rycVar2.q = (ma5) ((ze2) x23Var.g).invoke(new e4c(l21VarA, 12));
                rycVar2.r = wye.e(xh3Var, null, null, new nhc(l21VarA, rycVar2, jf3Var, 1), 3);
                rycVar2.s = wye.e(xh3Var, null, null, new wx9(rycVar2, null, 18), 3);
            }
        }
        return iicVar;
    }
}
