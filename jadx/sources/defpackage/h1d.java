package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h1d implements v27 {
    public final /* synthetic */ cf3 a;
    public final /* synthetic */ uq b;
    public final /* synthetic */ ym9 c;
    public final /* synthetic */ oo9 d;

    public h1d(cf3 cf3Var, uq uqVar, ym9 ym9Var, oo9 oo9Var) {
        this.a = cf3Var;
        this.b = uqVar;
        this.c = ym9Var;
        this.d = oo9Var;
    }

    @Override // defpackage.v27
    public final void onStateChanged(a37 a37Var, g27 g27Var) {
        boolean z;
        ii1 ii1VarY = null;
        switch (g1d.a[g27Var.ordinal()]) {
            case 1:
                wye.e(this.a, null, bi3.d, new csc(this.d, this.c, a37Var, this, null, 3), 1);
                return;
            case 2:
                uq uqVar = this.b;
                if (uqVar != null) {
                    m30 m30Var = (m30) uqVar.c;
                    synchronized (m30Var.c) {
                        try {
                            synchronized (m30Var.c) {
                                z = m30Var.b;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) m30Var.d;
                                m30Var.d = (ArrayList) m30Var.e;
                                m30Var.e = arrayList;
                                m30Var.b = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((jf3) arrayList.get(i)).resumeWith(iic.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ym9 ym9Var = this.c;
                synchronized (ym9Var.c) {
                    if (ym9Var.t) {
                        ym9Var.t = false;
                        ii1VarY = ym9Var.y();
                    }
                    break;
                }
                if (ii1VarY != null) {
                    ((ji1) ii1VarY).resumeWith(iic.a);
                    return;
                }
                return;
            case 3:
                ym9 ym9Var2 = this.c;
                synchronized (ym9Var2.c) {
                    ym9Var2.t = true;
                }
                return;
            case 4:
                this.c.x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                x21.d();
                return;
        }
    }
}
