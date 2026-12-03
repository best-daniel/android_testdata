package defpackage;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f35 implements u25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u25 b;
    public final /* synthetic */ bb5 c;

    public f35(bb5 bb5Var, u25 u25Var) {
        this.a = 0;
        this.c = bb5Var;
        this.b = u25Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2, types: [kf3] */
    /* JADX WARN: Type inference failed for: r14v4, types: [kf3] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u25
    public final Object collect(x25 x25Var, jf3 jf3Var) {
        e35 e35Var;
        int i;
        l35 l35Var;
        q60 q60Var;
        AbortFlowException e;
        int i2 = this.a;
        iic iicVar = iic.a;
        bb5 bb5Var = this.c;
        u25 u25Var = this.b;
        zh3 zh3Var = zh3.a;
        switch (i2) {
            case 0:
                if (jf3Var instanceof e35) {
                    e35Var = (e35) jf3Var;
                    int i3 = e35Var.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        e35Var.b = i3 - Integer.MIN_VALUE;
                    } else {
                        e35Var = new e35(this, jf3Var);
                    }
                } else {
                    e35Var = new e35(this, jf3Var);
                }
                Object obj = e35Var.a;
                ?? r14 = e35Var.b;
                try {
                    if (r14 == 0) {
                        mwc.g(obj);
                        h8a h8aVar = new h8a(x25Var, e35Var.getContext());
                        e35Var.d = x25Var;
                        e35Var.e = h8aVar;
                        i = 0;
                        e35Var.f = 0;
                        e35Var.b = 1;
                        Object objInvoke = bb5Var.invoke(h8aVar, e35Var);
                        r14 = h8aVar;
                        if (objInvoke != zh3Var) {
                        }
                        return zh3Var;
                    }
                    if (r14 != 1) {
                        if (r14 == 2) {
                            mwc.g(obj);
                            return iicVar;
                        }
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i4 = e35Var.f;
                    h8a h8aVar2 = e35Var.e;
                    x25 x25Var2 = e35Var.d;
                    mwc.g(obj);
                    i = i4;
                    x25Var = x25Var2;
                    r14 = h8aVar2;
                    r14.releaseIntercepted();
                    e35Var.d = null;
                    e35Var.e = null;
                    e35Var.f = i;
                    e35Var.b = 2;
                    if (u25Var.collect(x25Var, e35Var) != zh3Var) {
                        return iicVar;
                    }
                    return zh3Var;
                } catch (Throwable th) {
                    r14.releaseIntercepted();
                    throw th;
                }
            case 1:
                Object objCollect = u25Var.collect(new xi(4, new jo9(), x25Var, bb5Var), jf3Var);
                return objCollect == zh3Var ? objCollect : iicVar;
            default:
                if (jf3Var instanceof l35) {
                    l35Var = (l35) jf3Var;
                    int i5 = l35Var.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        l35Var.b = i5 - Integer.MIN_VALUE;
                    } else {
                        l35Var = new l35(this, jf3Var);
                    }
                } else {
                    l35Var = new l35(this, jf3Var);
                }
                Object obj2 = l35Var.a;
                int i6 = l35Var.b;
                if (i6 == 0) {
                    mwc.g(obj2);
                    q60 q60Var2 = new q60(bb5Var, x25Var, 5);
                    try {
                        l35Var.d = q60Var2;
                        l35Var.b = 1;
                        return u25Var.collect(q60Var2, l35Var) == zh3Var ? zh3Var : iicVar;
                    } catch (AbortFlowException e2) {
                        q60Var = q60Var2;
                        e = e2;
                    }
                } else {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q60Var = l35Var.d;
                    try {
                        mwc.g(obj2);
                        return iicVar;
                    } catch (AbortFlowException e3) {
                        e = e3;
                    }
                }
                if (e.a != q60Var) {
                    throw e;
                }
                xze.o(l35Var.getContext());
                return iicVar;
        }
    }

    public /* synthetic */ f35(u25 u25Var, bb5 bb5Var, int i) {
        this.a = i;
        this.b = u25Var;
        this.c = bb5Var;
    }
}
