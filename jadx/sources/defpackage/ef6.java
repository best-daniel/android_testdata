package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ef6 implements bb5 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ rd6 Z;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ r28 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ w03 g;
    public final /* synthetic */ ykb y1;
    public final /* synthetic */ ykb z1;

    public /* synthetic */ ef6(boolean z, String str, r28 r28Var, boolean z2, String str2, w03 w03Var, boolean z3, boolean z4, rd6 rd6Var, ykb ykbVar, ykb ykbVar2) {
        this.b = z;
        this.c = str;
        this.d = r28Var;
        this.e = z2;
        this.f = str2;
        this.g = w03Var;
        this.X = z3;
        this.Y = z4;
        this.Z = rd6Var;
        this.y1 = ykbVar;
        this.z1 = ykbVar2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        boolean zBooleanValue = true;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    boolean z = this.b;
                    boolean zH = qc5Var.h(z);
                    Object objS = qc5Var.S();
                    if (zH || objS == s43.a) {
                        objS = new it1(z, 19);
                        qc5Var.o0(objS);
                    }
                    sd6.a((Function1) objS, xse.k(-1486275352, new ef6(this.e, this.c, this.d, z, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1), qc5Var), qc5Var, 48);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    if (this.b) {
                        qc5Var2.e0(-811116491);
                    } else {
                        qc5Var2.e0(1913499023);
                        zBooleanValue = ((Boolean) qc5Var2.k(pd6.c)).booleanValue();
                    }
                    qc5Var2.q(false);
                    we9 we9VarA = pd6.c.a(Boolean.valueOf(zBooleanValue));
                    final String str = this.c;
                    final r28 r28Var = this.d;
                    final boolean z2 = this.e;
                    final String str2 = this.f;
                    final w03 w03Var = this.g;
                    final boolean z3 = this.X;
                    final boolean z4 = this.Y;
                    final rd6 rd6Var = this.Z;
                    final ykb ykbVar = this.y1;
                    final ykb ykbVar2 = this.z1;
                    jjf.a(we9VarA, xse.k(-1716686424, new bb5() { // from class: ae6
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj3, Object obj4) {
                            Modifier modifierB;
                            Composer composer3 = (Composer) obj3;
                            int iIntValue3 = ((Integer) obj4).intValue();
                            qc5 qc5Var3 = (qc5) composer3;
                            if (qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                r28 r28Var2 = r28Var;
                                Modifier modifierE = pf6.E(str, r28Var2 != null ? (w28) r28Var2.b.get("main") : null, qc5Var3);
                                boolean z5 = z2;
                                j48 j48Var = s43.a;
                                r08 r08Var = r08.b;
                                if (z5) {
                                    qc5Var3.e0(-468205673);
                                    String str3 = str2;
                                    boolean zG = qc5Var3.g(str3);
                                    Object objS2 = qc5Var3.S();
                                    if (zG || objS2 == j48Var) {
                                        objS2 = new ie6(str3, 0);
                                        qc5Var3.o0(objS2);
                                    }
                                    modifierB = sta.b(r08Var, false, (Function1) objS2);
                                    qc5Var3.q(false);
                                } else {
                                    qc5Var3.e0(-468204016);
                                    qc5Var3.q(false);
                                    modifierB = r08Var;
                                }
                                Modifier modifierE2 = modifierE.e(modifierB);
                                js7 js7VarC = my0.c(mm5.a, false);
                                int iHashCode = Long.hashCode(qc5Var3.T);
                                gx8 gx8VarM = qc5Var3.m();
                                Modifier modifierF = gjf.f(qc5Var3, modifierE2);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var3.i0();
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var);
                                } else {
                                    qc5Var3.r0();
                                }
                                bjf.j(l43.f, qc5Var3, js7VarC);
                                bjf.j(l43.e, qc5Var3, gx8VarM);
                                bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode));
                                bjf.i(qc5Var3, l43.h);
                                bjf.j(l43.d, qc5Var3, modifierF);
                                w03 w03Var2 = w03Var;
                                Modifier modifier = r08Var;
                                iz2 iz2Var = w03Var2.d;
                                if (z3) {
                                    modifier = pf6.e;
                                }
                                pd6.f(iz2Var, modifier, null, qc5Var3, 0, 4);
                                boolean z6 = z4;
                                rd6 rd6Var2 = rd6Var;
                                if (z6) {
                                    qc5Var3.e0(473094644);
                                } else {
                                    qc5Var3.e0(569449020);
                                    List list = (List) ykbVar.getValue();
                                    qi qiVar = rd6.C;
                                    pf6.l(list, w03Var2, rd6Var2, qc5Var3, 512);
                                }
                                qc5Var3.q(false);
                                Object value = ykbVar2.getValue();
                                d98 d98Var = value instanceof d98 ? (d98) value : null;
                                if (d98Var == null) {
                                    qc5Var3.e0(473157418);
                                } else {
                                    qc5Var3.e0(569452471);
                                    d98Var.a(qc5Var3, 0);
                                }
                                qc5Var3.q(false);
                                qc5Var3.e0(569453919);
                                ListIterator listIterator = ((SnapshotStateList) rd6Var2.l.b).listIterator();
                                while (true) {
                                    wn5 wn5Var = (wn5) listIterator;
                                    if (!wn5Var.hasNext()) {
                                        break;
                                    }
                                    oc6 oc6Var = (oc6) wn5Var.next();
                                    qc5Var3.c0(569456222, oc6Var.b);
                                    y68 y68VarB = m0f.b((clb) oc6Var.b.i.a, qc5Var3, 0);
                                    boolean zI = qc5Var3.i(oc6Var);
                                    Object objS3 = qc5Var3.S();
                                    if (zI || objS3 == j48Var) {
                                        objS3 = new yz5(oc6Var, 7);
                                        qc5Var3.o0(objS3);
                                    }
                                    sd6.a((Function1) objS3, xse.k(2000254165, new zv3(12, oc6Var, y68VarB), qc5Var3), qc5Var3, 48);
                                    qc5Var3.q(false);
                                }
                                qc5Var3.q(false);
                                qc5Var3.q(true);
                            } else {
                                qc5Var3.Y();
                            }
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, 56);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ef6(boolean z, boolean z2, String str, r28 r28Var, String str2, w03 w03Var, boolean z3, boolean z4, rd6 rd6Var, y68 y68Var, y68 y68Var2) {
        this.b = z;
        this.e = z2;
        this.c = str;
        this.d = r28Var;
        this.f = str2;
        this.g = w03Var;
        this.X = z3;
        this.Y = z4;
        this.Z = rd6Var;
        this.y1 = y68Var;
        this.z1 = y68Var2;
    }
}
