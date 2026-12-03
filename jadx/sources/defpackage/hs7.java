package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hs7 extends mv6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ is7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs7(is7 is7Var, int i) {
        super(0);
        this.a = i;
        this.b = is7Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        is7 is7Var = this.b;
        switch (i) {
            case 0:
                pw6 pw6Var = is7Var.f;
                pw6Var.i = 0;
                d78 d78VarA = pw6Var.a.A();
                Object[] objArr = d78VarA.a;
                int i2 = d78VarA.c;
                for (int i3 = 0; i3 < i2; i3++) {
                    is7 is7Var2 = ((lw6) objArr[i3]).U1.p;
                    is7Var2.X = is7Var2.Y;
                    is7Var2.Y = Integer.MAX_VALUE;
                    is7Var2.I1 = false;
                    if (is7Var2.z1 == jw6.b) {
                        is7Var2.z1 = jw6.c;
                    }
                }
                lw6 lw6Var = pw6Var.a;
                lw6 lw6Var2 = pw6Var.a;
                d78 d78VarA2 = lw6Var.A();
                Object[] objArr2 = d78VarA2.a;
                int i4 = d78VarA2.c;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((lw6) objArr2[i5]).U1.p.M1.d = false;
                }
                if (is7Var.e().y1) {
                    e68 e68Var = (e68) lw6Var2.o();
                    int i6 = ((d78) e68Var.b).c;
                    for (int i7 = 0; i7 < i6; i7++) {
                        ((we8) ((lw6) e68Var.get(i7)).T1.e).y1 = true;
                    }
                }
                is7Var.e().I0().b();
                if (is7Var.e().y1) {
                    e68 e68Var2 = (e68) lw6Var2.o();
                    int i8 = ((d78) e68Var2.b).c;
                    for (int i9 = 0; i9 < i8; i9++) {
                        ((we8) ((lw6) e68Var2.get(i9)).T1.e).y1 = false;
                    }
                }
                d78 d78VarA3 = lw6Var2.A();
                Object[] objArr3 = d78VarA3.a;
                int i10 = d78VarA3.c;
                for (int i11 = 0; i11 < i10; i11++) {
                    lw6 lw6Var3 = (lw6) objArr3[i11];
                    pw6 pw6Var2 = lw6Var3.U1;
                    if (pw6Var2.p.X != lw6Var3.x()) {
                        lw6Var2.P();
                        lw6Var2.D();
                        if (lw6Var3.x() == Integer.MAX_VALUE) {
                            if (pw6Var2.c || y3f.a(lw6Var3)) {
                                tl7 tl7Var = pw6Var2.q;
                                tl7Var.getClass();
                                tl7Var.r0(false);
                            }
                            pw6Var2.p.s0();
                        }
                    }
                }
                d78 d78VarA4 = lw6Var2.A();
                Object[] objArr4 = d78VarA4.a;
                int i12 = d78VarA4.c;
                for (int i13 = 0; i13 < i12; i13++) {
                    mw6 mw6Var = ((lw6) objArr4[i13]).U1.p.M1;
                    mw6Var.e = mw6Var.d;
                }
                break;
            case 1:
                is7Var.f.a().z(is7Var.Q1);
                break;
            default:
                pw6 pw6Var3 = is7Var.f;
                we8 we8Var = pw6Var3.a().E1;
                o09 placementScope = we8Var != null ? we8Var.z1 : ((zk) ow6.a(pw6Var3.a)).getPlacementScope();
                Function1 function1 = is7Var.V1;
                pi5 pi5Var = is7Var.W1;
                if (pi5Var != null) {
                    we8 we8VarA = pw6Var3.a();
                    long j = is7Var.X1;
                    float f = is7Var.Y1;
                    placementScope.g(we8VarA);
                    we8VarA.e0(pa6.e(j, we8VarA.e), f, pi5Var);
                } else if (function1 == null) {
                    we8 we8VarA2 = pw6Var3.a();
                    long j2 = is7Var.X1;
                    float f2 = is7Var.Y1;
                    placementScope.g(we8VarA2);
                    we8VarA2.i0(pa6.e(j2, we8VarA2.e), f2, null);
                } else {
                    we8 we8VarA3 = pw6Var3.a();
                    long j3 = is7Var.X1;
                    float f3 = is7Var.Y1;
                    placementScope.g(we8VarA3);
                    we8VarA3.i0(pa6.e(j3, we8VarA3.e), f3, function1);
                }
                break;
        }
        return iicVar;
    }
}
