package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gjb implements bb5 {
    public final /* synthetic */ Modifier X;
    public final /* synthetic */ pc6 Y;
    public final /* synthetic */ du9 Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ i9 b;
    public final /* synthetic */ iz2 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Modifier e;
    public final /* synthetic */ nr4 f;
    public final /* synthetic */ z80 g;

    public /* synthetic */ gjb(i9 i9Var, iz2 iz2Var, float f, Modifier modifier, nr4 nr4Var, z80 z80Var, Modifier modifier2, pc6 pc6Var, du9 du9Var) {
        this.b = i9Var;
        this.c = iz2Var;
        this.d = f;
        this.e = modifier;
        this.f = nr4Var;
        this.g = z80Var;
        this.X = modifier2;
        this.Y = pc6Var;
        this.Z = du9Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 1;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z80 z80Var = this.g;
                    g9c g9cVar = z80Var.d.c;
                    i9 i9Var = this.b;
                    iz2 iz2Var = this.c;
                    float f = this.d;
                    Modifier modifier = this.e;
                    nr4 nr4Var = this.f;
                    Modifier modifier2 = this.X;
                    pc6 pc6Var = this.Y;
                    du9 du9Var = this.Z;
                    ppb.a(du9Var, g9cVar, xse.k(-639700311, new gjb(i9Var, iz2Var, f, modifier, nr4Var, z80Var, modifier2, pc6Var, du9Var), qc5Var), qc5Var, 384);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i9 i9Var2 = this.b;
                    wjb wjbVar = (wjb) i9Var2.h;
                    Boolean bool = (Boolean) i9Var2.i;
                    int iOrdinal = wjbVar.ordinal();
                    iz2 iz2Var2 = this.c;
                    float f2 = this.d;
                    Modifier modifier3 = this.e;
                    Modifier modifier4 = this.X;
                    if (iOrdinal != 0) {
                        lia liaVar = null;
                        liaVar = null;
                        if (iOrdinal == 1) {
                            qc5Var2.e0(-541062605);
                            lia liaVar2 = (lia) qc5Var2.k(sd6.d);
                            if (liaVar2 != null && liaVar2.a.a == sf6.a) {
                                liaVar = liaVar2;
                            }
                            Boolean bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2) && liaVar != null) {
                                qc5Var2.e0(-540892415);
                                rd6 rd6Var = this.g.d;
                                ds0 ds0VarE = ljb.e(i9Var2);
                                qi qiVar = rd6.C;
                                ljb.a(iz2Var2, this.f, rd6Var, liaVar, f2, ds0VarE, modifier4, modifier3, qc5Var2, 4608);
                                qc5Var2 = qc5Var2;
                                qc5Var2.q(false);
                            } else if (rg6.d(bool, bool2) || !llf.f(iz2Var2)) {
                                qc5Var2.e0(-540243430);
                                ljb.c(true, f2, ljb.e(i9Var2), ljb.j(i9Var2), modifier3, xse.k(-549952738, new fc8(iz2Var2, modifier4, 5), qc5Var2), qc5Var2, 196614);
                                qc5Var2.q(false);
                            } else {
                                qc5Var2.e0(-540676345);
                                llf.c(nxc.b, f2, ljb.e(i9Var2), ljb.j(i9Var2), modifier3, xse.k(-2096336615, new fc8(iz2Var2, modifier4, 4), qc5Var2), qc5Var2, 196614);
                                qc5Var2.q(false);
                            }
                            qc5Var2.q(false);
                        } else {
                            if (iOrdinal != 2) {
                                throw ih1.n(qc5Var2, -571672416, false);
                            }
                            qc5Var2.e0(-539866749);
                            Double d = this.Y.y;
                            if (d == null || this.Z.j0 == null) {
                                d = null;
                            }
                            r28 r28Var = ipb.a;
                            vjb vjbVar = (vjb) i9Var2.f;
                            ljb.d(ipb.a(vjbVar != null ? vjbVar.a : null), modifier3, xse.k(1325805506, new n1b(i2, iz2Var2, d, modifier4), qc5Var2), qc5Var2, 384);
                            qc5Var2.q(false);
                        }
                    } else {
                        qc5Var2.e0(-571671779);
                        if (llf.f(iz2Var2)) {
                            qc5Var2.e0(-541940091);
                            llf.c(nxc.a, f2, ljb.e(i9Var2), ljb.j(i9Var2), modifier3, xse.k(1262119915, new fc8(iz2Var2, modifier4, 2), qc5Var2), qc5Var2, 196614);
                            qc5Var2.q(false);
                        } else {
                            qc5Var2.e0(-541503332);
                            ljb.c(false, f2, ljb.e(i9Var2), ljb.j(i9Var2), modifier3, xse.k(-966172441, new fc8(iz2Var2, modifier4, 3), qc5Var2), qc5Var2, 196614);
                            qc5Var2.q(false);
                        }
                        qc5Var2.q(false);
                    }
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
        }
    }

    public /* synthetic */ gjb(du9 du9Var, z80 z80Var, i9 i9Var, iz2 iz2Var, float f, Modifier modifier, nr4 nr4Var, Modifier modifier2, pc6 pc6Var) {
        this.Z = du9Var;
        this.g = z80Var;
        this.b = i9Var;
        this.c = iz2Var;
        this.d = f;
        this.e = modifier;
        this.f = nr4Var;
        this.X = modifier2;
        this.Y = pc6Var;
    }
}
