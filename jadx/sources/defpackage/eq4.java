package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eq4 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gq4 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eq4(gq4 gq4Var, long j, int i) {
        super(1);
        this.a = i;
        this.b = gq4Var;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iOrdinal;
        int i = this.a;
        long jD = 0;
        long j = this.c;
        gq4 gq4Var = this.b;
        switch (i) {
            case 0:
                int iOrdinal2 = ((xp4) obj).ordinal();
                if (iOrdinal2 == 0) {
                    so1 so1Var = gq4Var.H1.a.c;
                    if (so1Var != null) {
                        j = ((xa6) so1Var.b.invoke(new xa6(j))).a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        x21.d();
                        return null;
                    }
                    so1 so1Var2 = gq4Var.I1.a.c;
                    if (so1Var2 != null) {
                        j = ((xa6) so1Var2.b.invoke(new xa6(j))).a;
                    }
                }
                return new xa6(j);
            case 1:
                xp4 xp4Var = (xp4) obj;
                if (gq4Var.M1 != null && gq4Var.c1() != null && !rg6.d(gq4Var.M1, gq4Var.c1()) && (iOrdinal = xp4Var.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    so1 so1Var3 = gq4Var.I1.a.c;
                    if (so1Var3 != null) {
                        Function1 function1 = so1Var3.b;
                        long j2 = this.c;
                        long j3 = ((xa6) function1.invoke(new xa6(j2))).a;
                        zh zhVarC1 = gq4Var.c1();
                        zhVarC1.getClass();
                        vv6 vv6Var = vv6.a;
                        long jA = ((fs0) zhVarC1).a(j2, j3, vv6Var);
                        zh zhVar = gq4Var.M1;
                        zhVar.getClass();
                        jD = pa6.d(jA, zhVar.a(j2, j3, vv6Var));
                    }
                }
                return new pa6(jD);
            default:
                xp4 xp4Var2 = (xp4) obj;
                e9b e9bVar = gq4Var.H1.a.b;
                long j4 = e9bVar != null ? ((pa6) e9bVar.a.invoke(new xa6(j))).a : 0L;
                e9b e9bVar2 = gq4Var.I1.a.b;
                long j5 = e9bVar2 != null ? ((pa6) e9bVar2.a.invoke(new xa6(j))).a : 0L;
                int iOrdinal3 = xp4Var2.ordinal();
                if (iOrdinal3 == 0) {
                    jD = j4;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        x21.d();
                        return null;
                    }
                    jD = j5;
                }
                return new pa6(jD);
        }
    }
}
