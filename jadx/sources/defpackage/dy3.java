package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dy3 implements okc {
    public final ze9 a;
    public final plc b;
    public volatile wkc c;
    public final AtomicBoolean d;

    public dy3(ze9 ze9Var, plc plcVar) {
        ze9Var.getClass();
        plcVar.getClass();
        this.a = ze9Var;
        this.b = plcVar;
        this.d = new AtomicBoolean(false);
    }

    @Override // defpackage.okc
    public final wx3 a(List list, List list2, List list3, sh7 sh7Var, pd pdVar, long j) {
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.a(list, list2, list3, sh7Var, pdVar, j) : wye.a(this.b.e, null, null, new cy3(this, null, list, list2, list3, sh7Var, pdVar, j), 3);
    }

    @Override // defpackage.okc
    public final wx3 b() {
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.b();
        }
        return wye.a(this.b.e, null, null, new ay3(this, null, 2), 3);
    }

    @Override // defpackage.okc
    public final wx3 c(List list, List list2, List list3) {
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.c(list, list2, list3) : wye.a(this.b.e, null, null, new qn(this, (jf3) null, list, list2, list3, 23), 3);
    }

    @Override // defpackage.okc
    public final void close() {
        if (this.d.getAndSet(true)) {
            return;
        }
        wye.e(this.b.e, null, null, new g6(null, this), 3);
    }

    @Override // defpackage.okc
    public final Object d(utb utbVar) {
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.d(utbVar) : wye.g(brf.k(this.b.d), new ay3(this, null, 0), utbVar);
    }

    @Override // defpackage.okc
    public final List e(ArrayList arrayList, int i, int i2, int i3) throws Throwable {
        int size = arrayList.size();
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.e(arrayList, i, i2, i3);
        }
        cf3 cf3Var = this.b.e;
        by3 by3Var = new by3(this, null, arrayList, i, i2, i3);
        jf3 jf3Var = null;
        xx3 xx3VarA = wye.a(cf3Var, null, null, by3Var, 3);
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(wye.a(this.b.e, null, null, new v11(xx3VarA, i4, jf3Var, 8), 3));
        }
        return arrayList2;
    }

    @Override // defpackage.okc
    public final wx3 f(tb1 tb1Var, Map map) {
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.f(tb1Var, map);
        }
        return wye.a(this.b.e, null, null, new ib3(this, (jf3) null, tb1Var, map, 7), 3);
    }

    @Override // defpackage.okc
    public final wx3 g(int i) {
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.g(i) : wye.a(this.b.e, null, null, new v11(this, null, i), 3);
    }

    @Override // defpackage.okc
    public final wx3 h(List list) {
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.h(list) : wye.a(this.b.e, null, null, new v83(this, (jf3) null, list), 3);
    }

    @Override // defpackage.okc
    public final wx3 i(LinkedHashSet linkedHashSet, boolean z) {
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.i(linkedHashSet, z);
        }
        return wye.a(this.b.e, null, null, new lj1(this, (jf3) null, z, linkedHashSet, 7), 3);
    }

    @Override // defpackage.okc
    public final wx3 j(Map map, nkc nkcVar, r63 r63Var) {
        nkcVar.getClass();
        r63Var.getClass();
        wkc wkcVar = this.c;
        return wkcVar != null ? wkcVar.j(map, nkcVar, r63Var) : wye.a(this.b.e, null, null, new qn(this, (jf3) null, map, nkcVar, r63Var, 22), 3);
    }

    @Override // defpackage.okc
    public final wx3 k(Map map, r63 r63Var) {
        r63Var.getClass();
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.k(map, r63Var);
        }
        return wye.a(this.b.e, null, null, new ib3(this, (jf3) null, map, r63Var, 6), 3);
    }

    @Override // defpackage.okc
    public final wx3 l() {
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar.l();
        }
        return wye.a(this.b.e, null, null, new ay3(this, null, 1), 3);
    }

    public final wkc m() {
        if (this.d.get()) {
            throw new CancellationException("UseCaseCameraRequestControl is closed");
        }
        wkc wkcVar = this.c;
        if (wkcVar != null) {
            return wkcVar;
        }
        wkc wkcVar2 = (wkc) this.a.get();
        if (this.d.get()) {
            wkcVar2.close();
            throw new CancellationException("UseCaseCameraRequestControl closed during initialization");
        }
        this.c = wkcVar2;
        wkcVar2.getClass();
        return wkcVar2;
    }
}
