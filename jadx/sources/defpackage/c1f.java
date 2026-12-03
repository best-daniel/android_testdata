package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c1f implements e2f {
    public final sre a;

    public c1f(sm6 sm6Var, sre sreVar) {
        this.a = sreVar;
    }

    @Override // defpackage.e2f
    public final boolean a(Object obj) {
        throw ch0.d(obj);
    }

    @Override // defpackage.e2f
    public final void b(Object obj, jcc jccVar) {
        throw ch0.d(obj);
    }

    @Override // defpackage.e2f
    public final boolean c(zwe zweVar, zwe zweVar2) {
        return zweVar.zzc.equals(zweVar2.zzc);
    }

    @Override // defpackage.e2f
    public final void d(Object obj, byte[] bArr, int i, int i2, v4d v4dVar) {
        zwe zweVar = (zwe) obj;
        if (zweVar.zzc == w3f.f) {
            zweVar.zzc = w3f.b();
        }
        throw ch0.d(obj);
    }

    @Override // defpackage.e2f
    public final int e(zwe zweVar) {
        return zweVar.zzc.hashCode();
    }

    @Override // defpackage.e2f
    public final int f(sre sreVar) {
        w3f w3fVar = ((zwe) sreVar).zzc;
        int i = w3fVar.d;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < w3fVar.a; i2++) {
            int i3 = w3fVar.b[i2] >>> 3;
            wse wseVar = (wse) w3fVar.c[i2];
            int iQ0 = w0.q0(8);
            int iQ1 = w0.q0(i3) + w0.q0(16);
            int iQ2 = w0.q0(24);
            int iF = wseVar.f();
            iD = hh3.d(iQ0 + iQ0, iQ1, dwd.o(iF, iF, iQ2), iD);
        }
        w3fVar.d = iD;
        return iD;
    }

    @Override // defpackage.e2f
    public final zwe zze() {
        sre sreVar = this.a;
        if (sreVar instanceof zwe) {
            return ((zwe) sreVar).n();
        }
        owe oweVar = (owe) ((zwe) sreVar).j(5);
        boolean zH = oweVar.b.h();
        zwe zweVar = oweVar.b;
        if (!zH) {
            return zweVar;
        }
        zweVar.getClass();
        l1f.b.a(zweVar.getClass()).zzf(zweVar);
        zweVar.e();
        return oweVar.b;
    }

    @Override // defpackage.e2f
    public final void zzf(Object obj) {
        w3f w3fVar = ((zwe) obj).zzc;
        if (w3fVar.e) {
            w3fVar.e = false;
        }
        throw ch0.d(obj);
    }

    @Override // defpackage.e2f
    public final void zzg(Object obj, Object obj2) {
        j2f.o(obj, obj2);
    }
}
