package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cxa extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u67 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cxa(u67 u67Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = u67Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        u67 u67Var = this.b;
        switch (i) {
            case 0:
                return new cxa(u67Var, jf3Var, 0);
            default:
                return new cxa(u67Var, jf3Var, 1);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                return ((cxa) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            default:
                ((cxa) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object ev9Var;
        Object ev9Var2;
        int i = this.a;
        u67 u67Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                Object dxaVar = new dxa(bn4.a, null, false);
                exa exaVar = (exa) u67Var.i;
                String strA = exaVar.a();
                String str = (String) u67Var.c;
                boolean zD = rg6.d(strA, str);
                if (!zD) {
                    exaVar.c();
                }
                File[] fileArrListFiles = exaVar.a.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file : fileArrListFiles) {
                    if (!rg6.d(file.getName(), str)) {
                        sz4.h(new File(file, "server-values"));
                    }
                }
                if (!zD && !sz4.h((File) u67Var.d)) {
                    return dxaVar;
                }
                try {
                    ev9Var = u67Var.f();
                    break;
                } catch (Throwable th) {
                    ev9Var = new ev9(th);
                }
                if (gv9.a(ev9Var) != null) {
                    if (!u67Var.b()) {
                        return dxaVar;
                    }
                    try {
                        ev9Var2 = u67Var.f();
                    } catch (Throwable th2) {
                        ev9Var2 = new ev9(th2);
                    }
                    if (gv9.a(ev9Var2) == null) {
                        dxaVar = ev9Var2;
                    } else {
                        u67Var.b();
                    }
                    ev9Var = (dxa) dxaVar;
                    break;
                }
                return (dxa) ev9Var;
            default:
                mwc.g(obj);
                if (!u67Var.a) {
                    u67Var.a = true;
                    eda edaVar = (eda) u67Var.g;
                    if (edaVar != null) {
                        edaVar.invoke();
                    }
                }
                return iic.a;
        }
    }
}
