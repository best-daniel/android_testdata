package com.google.crypto.tink.shaded.protobuf;

import defpackage.c51;
import defpackage.ch0;
import defpackage.e40;
import defpackage.hh3;
import defpackage.jv4;
import defpackage.nv4;
import defpackage.yn7;
import defpackage.zaa;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements zaa {
    public final a a;
    public final k b;
    public final nv4 c;

    public i(k kVar, nv4 nv4Var, a aVar) {
        this.b = kVar;
        nv4Var.getClass();
        this.c = nv4Var;
        this.a = aVar;
    }

    @Override // defpackage.zaa
    public final void a(Object obj, Object obj2) {
        j.w(this.b, obj, obj2);
    }

    @Override // defpackage.zaa
    public final void b(Object obj) {
        ((m) this.b).getClass();
        ((f) obj).unknownFields.e = false;
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.zaa
    public final boolean c(Object obj) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }

    @Override // defpackage.zaa
    public final Object d() {
        a aVar = this.a;
        return aVar instanceof f ? ((f) aVar).r() : aVar.d().e();
    }

    @Override // defpackage.zaa
    public final void e(Object obj, d dVar, jv4 jv4Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.zaa
    public final boolean f(f fVar, f fVar2) {
        m mVar = (m) this.b;
        mVar.getClass();
        l lVar = fVar.unknownFields;
        mVar.getClass();
        return lVar.equals(fVar2.unknownFields);
    }

    @Override // defpackage.zaa
    public final int g(f fVar) {
        ((m) this.b).getClass();
        return fVar.unknownFields.hashCode();
    }

    @Override // defpackage.zaa
    public final int h(f fVar) {
        ((m) this.b).getClass();
        l lVar = fVar.unknownFields;
        int i = lVar.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < lVar.a; i2++) {
            int i3 = lVar.b[i2] >>> 3;
            iA += e.a(3, (c51) lVar.c[i2]) + e.i(i3) + e.h(2) + (e.h(1) * 2);
        }
        lVar.d = iA;
        return iA;
    }

    @Override // defpackage.zaa
    public final void i(Object obj, byte[] bArr, int i, int i2, e40 e40Var) {
        f fVar = (f) obj;
        if (fVar.unknownFields == l.f) {
            fVar.unknownFields = l.c();
        }
        throw ch0.d(obj);
    }

    @Override // defpackage.zaa
    public final void j(Object obj, yn7 yn7Var) {
        this.c.getClass();
        hh3.y(obj);
        throw null;
    }
}
