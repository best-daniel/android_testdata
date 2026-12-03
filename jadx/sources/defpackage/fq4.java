package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gq4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fq4(gq4 gq4Var, int i) {
        super(1);
        this.a = i;
        this.b = gq4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        xp4 xp4Var = xp4.c;
        xp4 xp4Var2 = xp4.b;
        xp4 xp4Var3 = xp4.a;
        gq4 gq4Var = this.b;
        switch (i) {
            case 0:
                cdc cdcVar = (cdc) obj;
                boolean zB = cdcVar.b(xp4Var3, xp4Var2);
                Object obj2 = null;
                if (zB) {
                    so1 so1Var = gq4Var.H1.a.c;
                    if (so1Var != null) {
                        obj2 = so1Var.c;
                    }
                } else if (cdcVar.b(xp4Var2, xp4Var)) {
                    so1 so1Var2 = gq4Var.I1.a.c;
                    if (so1Var2 != null) {
                        obj2 = so1Var2.c;
                    }
                } else {
                    obj2 = cq4.d;
                }
                return obj2 == null ? cq4.d : obj2;
            default:
                cdc cdcVar2 = (cdc) obj;
                if (cdcVar2.b(xp4Var3, xp4Var2)) {
                    e9b e9bVar = gq4Var.H1.a.b;
                    return e9bVar != null ? e9bVar.b : cq4.c;
                }
                if (!cdcVar2.b(xp4Var2, xp4Var)) {
                    return cq4.c;
                }
                e9b e9bVar2 = gq4Var.I1.a.b;
                return e9bVar2 != null ? e9bVar2.b : cq4.c;
        }
    }
}
