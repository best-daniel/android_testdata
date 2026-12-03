package androidx.compose.runtime;

import defpackage.amb;
import defpackage.g17;
import defpackage.gj4;
import defpackage.k63;
import defpackage.ma5;
import defpackage.qnc;
import defpackage.rg6;
import defpackage.tbb;
import defpackage.ubb;
import defpackage.uf4;
import defpackage.we9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public final g17 a;

    public g(ma5 ma5Var) {
        this.a = new g17(ma5Var);
    }

    public abstract we9 a(Object obj);

    public qnc b() {
        return this.a;
    }

    public final qnc c(we9 we9Var, qnc qncVar) {
        uf4 uf4Var;
        qnc qncVar2 = null;
        qncVar2 = null;
        qncVar2 = null;
        qncVar2 = null;
        qncVar2 = null;
        qncVar2 = null;
        if (qncVar instanceof uf4) {
            if (we9Var.d) {
                uf4Var = (uf4) qncVar;
                ((tbb) uf4Var.a).setValue(we9Var.a());
            }
        } else if (qncVar instanceof amb) {
            if ((we9Var.b || we9Var.e != null) && !we9Var.d) {
                amb ambVar = (amb) qncVar;
                if (rg6.d(we9Var.a(), ambVar.a)) {
                    qncVar2 = ambVar;
                }
            }
        } else if (qncVar instanceof k63) {
            we9Var.getClass();
        }
        if (qncVar2 != null) {
            qncVar2 = uf4Var;
            return qncVar2;
        }
        if (!we9Var.d) {
            qncVar2 = uf4Var;
            return new amb(we9Var.a());
        }
        Object obj = we9Var.e;
        ubb ubbVar = we9Var.c;
        if (ubbVar == null) {
            qncVar2 = uf4Var;
            ubbVar = gj4.F1;
        }
        qncVar2 = uf4Var;
        return new uf4(new ParcelableSnapshotMutableState(obj, ubbVar));
    }
}
