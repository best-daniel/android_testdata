package com.google.protobuf;

import defpackage.aba;
import defpackage.ch0;
import defpackage.d51;
import defpackage.e40;
import defpackage.fd5;
import defpackage.h9d;
import defpackage.hh3;
import defpackage.kv4;
import defpackage.ov4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements aba {
    public final a a;
    public final k b;
    public final ov4 c;

    public h(k kVar, ov4 ov4Var, a aVar) {
        this.b = kVar;
        ov4Var.getClass();
        this.c = ov4Var;
        this.a = aVar;
    }

    @Override // defpackage.aba
    public final void a(Object obj, Object obj2) {
        i.w(this.b, obj, obj2);
    }

    @Override // defpackage.aba
    public final void b(Object obj) {
        ((m) this.b).getClass();
        ((e) obj).unknownFields.e = false;
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.aba
    public final boolean c(Object obj) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.aba
    public final e d() {
        a aVar = this.a;
        return aVar instanceof e ? ((e) aVar).n() : ((fd5) ((e) aVar).f(5)).e();
    }

    @Override // defpackage.aba
    public final void e(Object obj, c cVar, kv4 kv4Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.aba
    public final void f(Object obj, byte[] bArr, int i, int i2, e40 e40Var) {
        e eVar = (e) obj;
        if (eVar.unknownFields == l.f) {
            eVar.unknownFields = l.c();
        }
        throw ch0.d(obj);
    }

    @Override // defpackage.aba
    public final void g(Object obj, h9d h9dVar) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.aba
    public final int h(e eVar) {
        ((m) this.b).getClass();
        return eVar.unknownFields.hashCode();
    }

    @Override // defpackage.aba
    public final int i(e eVar) {
        ((m) this.b).getClass();
        l lVar = eVar.unknownFields;
        int i = lVar.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < lVar.a; i2++) {
            int i3 = lVar.b[i2] >>> 3;
            iA += d.a(3, (d51) lVar.c[i2]) + d.i(i3) + d.h(2) + (d.h(1) * 2);
        }
        lVar.d = iA;
        return iA;
    }

    @Override // defpackage.aba
    public final boolean j(e eVar, e eVar2) {
        m mVar = (m) this.b;
        mVar.getClass();
        l lVar = eVar.unknownFields;
        mVar.getClass();
        return lVar.equals(eVar2.unknownFields);
    }
}
