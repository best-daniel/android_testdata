package androidx.datastore.preferences.protobuf;

import defpackage.b51;
import defpackage.bba;
import defpackage.gd5;
import defpackage.hh3;
import defpackage.lv4;
import defpackage.pv4;
import defpackage.vz9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements bba {
    public final a a;
    public final k b;
    public final pv4 c;

    public i(k kVar, pv4 pv4Var, a aVar) {
        this.b = kVar;
        pv4Var.getClass();
        this.c = pv4Var;
        this.a = aVar;
    }

    @Override // defpackage.bba
    public final void a(Object obj, Object obj2) {
        j.k(this.b, obj, obj2);
    }

    @Override // defpackage.bba
    public final void b(Object obj) {
        ((m) this.b).getClass();
        l lVar = ((f) obj).unknownFields;
        if (lVar.e) {
            lVar.e = false;
        }
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.bba
    public final boolean c(Object obj) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.bba
    public final f d() {
        a aVar = this.a;
        return aVar instanceof f ? ((f) aVar).i() : ((gd5) ((f) aVar).c(5)).d();
    }

    @Override // defpackage.bba
    public final void e(Object obj, d dVar, lv4 lv4Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.bba
    public final int f(f fVar) {
        ((m) this.b).getClass();
        l lVar = fVar.unknownFields;
        int i = lVar.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < lVar.a; i2++) {
            int i3 = lVar.b[i2] >>> 3;
            iF += e.f(3, (b51) lVar.c[i2]) + e.i(i3) + e.h(2) + (e.h(1) * 2);
        }
        lVar.d = iF;
        return iF;
    }

    @Override // defpackage.bba
    public final void g(Object obj, vz9 vz9Var) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.bba
    public final int h(f fVar) {
        ((m) this.b).getClass();
        return fVar.unknownFields.hashCode();
    }

    @Override // defpackage.bba
    public final boolean i(f fVar, f fVar2) {
        m mVar = (m) this.b;
        mVar.getClass();
        l lVar = fVar.unknownFields;
        mVar.getClass();
        return lVar.equals(fVar2.unknownFields);
    }
}
