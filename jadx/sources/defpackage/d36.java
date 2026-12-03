package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d36 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;

    public /* synthetic */ d36(ej ejVar, du9 du9Var, oo9 oo9Var, z80 z80Var, nr4 nr4Var, qv2 qv2Var, Modifier modifier, Modifier modifier2, long j) {
        this.d = ejVar;
        this.e = du9Var;
        this.f = oo9Var;
        this.g = z80Var;
        this.X = nr4Var;
        this.Y = qv2Var;
        this.c = modifier;
        this.Z = modifier2;
        this.b = j;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws IOException {
        boolean z;
        int i = this.a;
        long j = this.b;
        iic iicVar = iic.a;
        Object obj3 = this.Z;
        Object obj4 = this.c;
        Serializable serializable = this.f;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.g;
        Object obj8 = this.e;
        Object obj9 = this.d;
        switch (i) {
            case 0:
                ej ejVar = (ej) obj9;
                du9 du9Var = (du9) obj8;
                oo9 oo9Var = (oo9) serializable;
                z80 z80Var = (z80) obj7;
                nr4 nr4Var = (nr4) obj6;
                qv2 qv2Var = (qv2) obj5;
                Modifier modifier = (Modifier) obj4;
                Modifier modifier2 = (Modifier) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                fs0 fs0Var = mm5.a;
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c13 c13Var = (c13) ejVar.k;
                    f46 f46Var = (f46) ejVar.g;
                    c13 c13Var2 = (c13) ejVar.j;
                    if (c13Var != null) {
                        qc5Var.e0(2025671345);
                        Double d = du9Var.G;
                        float fDoubleValue = (float) (d != null ? d.doubleValue() : 17.0d);
                        Modifier modifierF = ipb.f(du9Var, 17.0d, qc5Var);
                        Modifier modifier3 = (Modifier) oo9Var.a;
                        js7 js7VarC = my0.c(fs0Var, false);
                        int iHashCode = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM = qc5Var.m();
                        Modifier modifierF2 = gjf.f(qc5Var, modifier3);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        bjf.j(l43.f, qc5Var, js7VarC);
                        bjf.j(l43.e, qc5Var, gx8VarM);
                        bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                        bjf.i(qc5Var, l43.h);
                        bjf.j(l43.d, qc5Var, modifierF2);
                        w50.a.c(c13Var.a(nr4Var), m8b.l(r08.b, fDoubleValue).e(modifierF).e(modifier), qv2Var != null ? qv2Var.a : j, qc5Var, 24576);
                        qc5Var.q(true);
                        qc5Var.q(false);
                    } else if (c13Var2 != null) {
                        qc5Var.e0(203907144);
                        a4f.c(z80Var, ejVar, c13Var2.a(nr4Var), qv2Var, ((Modifier) oo9Var.a).e(modifier), modifier2, qc5Var, 8);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(2026292647);
                        xx2 xx2Var = (xx2) ejVar.d;
                        String strA = xx2Var != null ? xx2Var.a.a(nr4Var) : null;
                        if (strA == null || strA.length() == 0) {
                            z = false;
                            qc5Var.e0(2026383818);
                            my0.a((Modifier) oo9Var.a, qc5Var, 0);
                            qc5Var.q(false);
                        } else {
                            qc5Var.e0(2026455583);
                            w50 w50Var = w50.a;
                            Float fD = w50.d((Context) qc5Var.k(AndroidCompositionLocals_androidKt.b), strA);
                            Modifier modifier4 = (Modifier) oo9Var.a;
                            js7 js7VarC2 = my0.c(fs0Var, false);
                            int iHashCode2 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM2 = qc5Var.m();
                            Modifier modifierF3 = gjf.f(qc5Var, modifier4);
                            m43.r.getClass();
                            f63 f63Var2 = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var2);
                            } else {
                                qc5Var.r0();
                            }
                            bjf.j(l43.f, qc5Var, js7VarC2);
                            bjf.j(l43.e, qc5Var, gx8VarM2);
                            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                            bjf.i(qc5Var, l43.h);
                            bjf.j(l43.d, qc5Var, modifierF3);
                            w50Var.a(strA, a4f.g(f46Var, fD).e(modifier).e(modifier2), qv2Var, a4f.d(f46Var), null, qc5Var, 196608, 16);
                            qc5Var.q(true);
                            z = false;
                            qc5Var.q(false);
                        }
                        qc5Var.q(z);
                    }
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                ((Integer) obj2).getClass();
                uof.a((String) obj9, (String) obj8, (String) serializable, (String) obj7, (dt0) obj6, (bg6) obj5, (g9c) obj3, this.b, (Modifier) obj4, (Composer) obj, bc3.h(262145));
                return iicVar;
            default:
                jo9 jo9Var = (jo9) obj9;
                no9 no9Var = (no9) obj8;
                cm9 cm9Var = (cm9) obj7;
                no9 no9Var2 = (no9) obj6;
                no9 no9Var3 = (no9) obj5;
                oo9 oo9Var2 = (oo9) serializable;
                oo9 oo9Var3 = (oo9) obj4;
                oo9 oo9Var4 = (oo9) obj3;
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    if (iIntValue2 != 10) {
                        return iicVar;
                    }
                    if (jLongValue >= 4) {
                        cm9Var.skip(4L);
                        wmf.g(cm9Var, (int) (jLongValue - 4), new e5d(oo9Var2, cm9Var, oo9Var3, oo9Var4));
                        return iicVar;
                    }
                    ms4.o("bad zip: NTFS extra too short");
                } else if (jo9Var.a) {
                    ms4.o("bad zip: zip64 extra repeated");
                } else {
                    jo9Var.a = true;
                    if (jLongValue >= j) {
                        long jF = no9Var.a;
                        if (jF == 4294967295L) {
                            jF = cm9Var.f();
                        }
                        no9Var.a = jF;
                        no9Var2.a = no9Var2.a == 4294967295L ? cm9Var.f() : 0L;
                        no9Var3.a = no9Var3.a == 4294967295L ? cm9Var.f() : 0L;
                        return iicVar;
                    }
                    ms4.o("bad zip: zip64 extra too short");
                }
                return null;
        }
    }

    public /* synthetic */ d36(jo9 jo9Var, long j, no9 no9Var, cm9 cm9Var, no9 no9Var2, no9 no9Var3, oo9 oo9Var, oo9 oo9Var2, oo9 oo9Var3) {
        this.d = jo9Var;
        this.b = j;
        this.e = no9Var;
        this.g = cm9Var;
        this.X = no9Var2;
        this.Y = no9Var3;
        this.f = oo9Var;
        this.c = oo9Var2;
        this.Z = oo9Var3;
    }

    public /* synthetic */ d36(String str, String str2, String str3, String str4, dt0 dt0Var, bg6 bg6Var, g9c g9cVar, long j, Modifier modifier, int i) {
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.X = dt0Var;
        this.Y = bg6Var;
        this.Z = g9cVar;
        this.b = j;
        this.c = modifier;
    }
}
