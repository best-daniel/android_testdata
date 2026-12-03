package defpackage;

import com.google.crypto.tink.shaded.protobuf.UninitializedMessageException;
import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed5 implements ox7, Cloneable {
    public final f a;
    public f b;

    public ed5(f fVar) {
        this.a = fVar;
        if (fVar.o()) {
            oq3.n("Default instance must be immutable.");
            throw null;
        }
        this.b = fVar.r();
    }

    public final f d() {
        f fVarE = e();
        fVarE.getClass();
        if (f.n(fVarE, true)) {
            return fVarE;
        }
        throw new UninitializedMessageException();
    }

    public final f e() {
        boolean zO = this.b.o();
        f fVar = this.b;
        if (!zO) {
            return fVar;
        }
        fVar.getClass();
        ke9 ke9Var = ke9.c;
        ke9Var.getClass();
        ke9Var.a(fVar.getClass()).b(fVar);
        fVar.p();
        return this.b;
    }

    public final ed5 g() {
        ed5 ed5VarD = this.a.d();
        ed5VarD.b = e();
        return ed5VarD;
    }

    public final void h() {
        if (this.b.o()) {
            return;
        }
        f fVarR = this.a.r();
        f fVar = this.b;
        ke9 ke9Var = ke9.c;
        ke9Var.getClass();
        ke9Var.a(fVarR.getClass()).a(fVarR, fVar);
        this.b = fVarR;
    }
}
