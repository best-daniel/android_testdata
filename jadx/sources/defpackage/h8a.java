package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h8a extends kf3 implements x25 {
    public final x25 a;
    public final lh3 b;
    public final int c;
    public lh3 d;
    public jf3 e;

    public h8a(x25 x25Var, lh3 lh3Var) {
        super(n13.c, ym4.a);
        this.a = x25Var;
        this.b = lh3Var;
        this.c = ((Number) lh3Var.fold(0, new jc9(5))).intValue();
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        try {
            Object objH = h(jf3Var, obj);
            return objH == zh3.a ? objH : iic.a;
        } catch (Throwable th) {
            this.d = new ia4(jf3Var.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.rp0, defpackage.ai3
    public final ai3 getCallerFrame() {
        jf3 jf3Var = this.e;
        if (jf3Var instanceof ai3) {
            return (ai3) jf3Var;
        }
        return null;
    }

    @Override // defpackage.kf3, defpackage.jf3
    public final lh3 getContext() {
        lh3 lh3Var = this.d;
        return lh3Var == null ? ym4.a : lh3Var;
    }

    @Override // defpackage.rp0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    public final Object h(jf3 jf3Var, Object obj) {
        lh3 context = jf3Var.getContext();
        xze.o(context);
        lh3 lh3Var = this.d;
        if (lh3Var != context) {
            if (lh3Var instanceof ia4) {
                throw new IllegalStateException(tob.e("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ia4) lh3Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new cs5(this, 13))).intValue() != this.c) {
                g8a.l("Flow invariant is violated:\n\t\tFlow was collected in ", this.b, ",\n\t\tbut emission happened in ", context, ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
                return null;
            }
            this.d = context;
        }
        this.e = jf3Var;
        Function3 function3 = j8a.a;
        x25 x25Var = this.a;
        x25Var.getClass();
        Object objInvoke = function3.invoke(x25Var, obj, this);
        if (!rg6.d(objInvoke, zh3.a)) {
            this.e = null;
        }
        return objInvoke;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Throwable thA = gv9.a(obj);
        if (thA != null) {
            this.d = new ia4(getContext(), thA);
        }
        jf3 jf3Var = this.e;
        if (jf3Var != null) {
            jf3Var.resumeWith(obj);
        }
        return zh3.a;
    }
}
