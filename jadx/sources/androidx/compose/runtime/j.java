package androidx.compose.runtime;

import defpackage.gj4;
import defpackage.kbb;
import defpackage.mbb;
import defpackage.q58;
import defpackage.qc5;
import defpackage.s43;
import defpackage.ubb;
import defpackage.y58;
import defpackage.y68;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final kbb a(double d) {
        return new ParcelableSnapshotMutableDoubleState(d);
    }

    public static final mbb b(float f) {
        return new ParcelableSnapshotMutableFloatState(f);
    }

    public static final q58 c(int i) {
        return new ParcelableSnapshotMutableIntState(i);
    }

    public static final y58 d(long j) {
        return new ParcelableSnapshotMutableLongState(j);
    }

    public static final y68 e(Object obj, ubb ubbVar) {
        return new ParcelableSnapshotMutableState(obj, ubbVar);
    }

    public static y68 f(Object obj) {
        return new ParcelableSnapshotMutableState(obj, gj4.F1);
    }

    public static final y68 g(Object obj, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (objS == s43.a) {
            objS = f(obj);
            qc5Var.o0(objS);
        }
        y68 y68Var = (y68) objS;
        y68Var.setValue(obj);
        return y68Var;
    }
}
