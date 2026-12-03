package androidx.recyclerview.widget;

import defpackage.in9;
import defpackage.mn9;
import defpackage.qc;
import defpackage.rsc;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends mn9 {
    public final /* synthetic */ RecyclerView a;

    public b(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // defpackage.mn9
    public final void a() {
        RecyclerView recyclerView = this.a;
        recyclerView.i(null);
        recyclerView.v2.f = true;
        recyclerView.W(true);
        if (recyclerView.e.x()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // defpackage.mn9
    public final void b(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.i(null);
        qc qcVar = recyclerView.e;
        ArrayList arrayList = (ArrayList) qcVar.d;
        if (i2 < 1) {
            return;
        }
        arrayList.add(qcVar.z(4, i, i2));
        qcVar.b |= 4;
        if (arrayList.size() == 1) {
            f();
        }
    }

    @Override // defpackage.mn9
    public final void c(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.i(null);
        qc qcVar = recyclerView.e;
        ArrayList arrayList = (ArrayList) qcVar.d;
        if (i2 < 1) {
            return;
        }
        arrayList.add(qcVar.z(1, i, i2));
        qcVar.b |= 1;
        if (arrayList.size() == 1) {
            f();
        }
    }

    @Override // defpackage.mn9
    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.i(null);
        qc qcVar = recyclerView.e;
        ArrayList arrayList = (ArrayList) qcVar.d;
        if (i == i2) {
            return;
        }
        arrayList.add(qcVar.z(8, i, i2));
        qcVar.b |= 8;
        if (arrayList.size() == 1) {
            f();
        }
    }

    @Override // defpackage.mn9
    public final void e(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.i(null);
        qc qcVar = recyclerView.e;
        ArrayList arrayList = (ArrayList) qcVar.d;
        if (i2 < 1) {
            return;
        }
        arrayList.add(qcVar.z(2, i, i2));
        qcVar.b |= 2;
        if (arrayList.size() == 1) {
            f();
        }
    }

    public final void f() {
        boolean z = RecyclerView.T2;
        RecyclerView recyclerView = this.a;
        if (!z || !recyclerView.K1 || !recyclerView.J1) {
            recyclerView.R1 = true;
            recyclerView.requestLayout();
        } else {
            in9 in9Var = recyclerView.z1;
            WeakHashMap weakHashMap = rsc.a;
            recyclerView.postOnAnimation(in9Var);
        }
    }
}
