package defpackage;

import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd5 implements Cloneable {
    public final f a;
    public f b;

    public gd5(f fVar) {
        this.a = fVar;
        if (fVar.g()) {
            oq3.n("Default instance must be immutable.");
            throw null;
        }
        this.b = fVar.i();
    }

    public final f b() {
        f fVarD = d();
        fVarD.getClass();
        if (f.f(fVarD, true)) {
            return fVarD;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        gd5 gd5Var = (gd5) this.a.c(5);
        gd5Var.b = d();
        return gd5Var;
    }

    public final f d() {
        boolean zG = this.b.g();
        f fVar = this.b;
        if (!zG) {
            return fVar;
        }
        fVar.getClass();
        ne9 ne9Var = ne9.c;
        ne9Var.getClass();
        ne9Var.a(fVar.getClass()).b(fVar);
        fVar.h();
        return this.b;
    }

    public final void e() {
        if (this.b.g()) {
            return;
        }
        f fVarI = this.a.i();
        f fVar = this.b;
        ne9 ne9Var = ne9.c;
        ne9Var.getClass();
        ne9Var.a(fVarI.getClass()).a(fVarI, fVar);
        this.b = fVarI;
    }
}
