package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ fv1(uc2 uc2Var, boolean z, g9c g9cVar, r28 r28Var, ea0 ea0Var, yc0 yc0Var, boolean z2, ma5 ma5Var, int i) {
        this.b = uc2Var;
        this.c = z;
        this.d = g9cVar;
        this.e = r28Var;
        this.f = ea0Var;
        this.Z = yc0Var;
        this.g = z2;
        this.X = ma5Var;
        this.Y = i;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00e6  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i = this.a;
        int i2 = this.Y;
        iic iicVar = iic.a;
        Object obj3 = this.X;
        Object obj4 = this.Z;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        Object obj8 = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                sv1.m((uc2) obj8, this.c, (g9c) obj7, (r28) obj6, (ea0) obj5, this.g, (z23) obj4, (ma5) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                sv1.b((uc2) obj8, this.c, (g9c) obj7, (r28) obj6, (ea0) obj5, (yc0) obj4, this.g, (ma5) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                nwd.n((pf2) obj8, (ma5) obj3, this.c, this.g, (g9c) obj7, (r28) obj6, (ma5) obj5, (ma5) obj4, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 3:
                l3c l3cVar = (l3c) obj8;
                t17 t17Var = (t17) obj7;
                Function1 function1 = (Function1) obj6;
                t3c t3cVar = (t3c) obj5;
                qh8 qh8Var = (qh8) obj4;
                p24 p24Var = (p24) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    xg3 xg3Var = new xg3(t17Var, function1, t3cVar, qh8Var, p24Var, this.Y);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, r08.b);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, xg3Var);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    qc5Var.q(true);
                    wk5 wk5VarA = t17Var.a();
                    wk5 wk5Var = wk5.a;
                    boolean z2 = this.c;
                    if (wk5VarA != wk5Var && t17Var.c() != null) {
                        uv6 uv6VarC = t17Var.c();
                        uv6VarC.getClass();
                        z = uv6VarC.r() && z2;
                    }
                    xjf.c(l3cVar, z, qc5Var, 0);
                    if (t17Var.a() == wk5.c && !this.g && z2) {
                        qc5Var.e0(-714666198);
                        xjf.d(l3cVar, qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(-714589318);
                        qc5Var.q(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                i1a.t((lha) obj8, (hha) obj7, (cy2) obj6, (tc6) obj5, (Map) obj4, this.c, this.g, (Function1) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ fv1(uc2 uc2Var, boolean z, g9c g9cVar, r28 r28Var, ea0 ea0Var, boolean z2, z23 z23Var, ma5 ma5Var, int i) {
        this.b = uc2Var;
        this.c = z;
        this.d = g9cVar;
        this.e = r28Var;
        this.f = ea0Var;
        this.g = z2;
        this.Z = z23Var;
        this.X = ma5Var;
        this.Y = i;
    }

    public /* synthetic */ fv1(pf2 pf2Var, ma5 ma5Var, boolean z, boolean z2, g9c g9cVar, r28 r28Var, ma5 ma5Var2, ma5 ma5Var3, int i) {
        this.b = pf2Var;
        this.X = ma5Var;
        this.c = z;
        this.g = z2;
        this.d = g9cVar;
        this.e = r28Var;
        this.f = ma5Var2;
        this.Z = ma5Var3;
        this.Y = i;
    }

    public /* synthetic */ fv1(lha lhaVar, hha hhaVar, cy2 cy2Var, tc6 tc6Var, Map map, boolean z, boolean z2, Function1 function1, int i) {
        this.b = lhaVar;
        this.d = hhaVar;
        this.e = cy2Var;
        this.f = tc6Var;
        this.Z = map;
        this.c = z;
        this.g = z2;
        this.X = function1;
        this.Y = i;
    }

    public /* synthetic */ fv1(l3c l3cVar, t17 t17Var, boolean z, boolean z2, Function1 function1, t3c t3cVar, qh8 qh8Var, p24 p24Var, int i) {
        this.b = l3cVar;
        this.d = t17Var;
        this.c = z;
        this.g = z2;
        this.e = function1;
        this.f = t3cVar;
        this.Z = qh8Var;
        this.X = p24Var;
        this.Y = i;
    }
}
