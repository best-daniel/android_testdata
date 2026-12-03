package defpackage;

import android.view.View;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h4c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h4c(j5c j5cVar, ru ruVar, z47 z47Var) {
        this.a = 2;
        this.b = ruVar;
        this.c = z47Var;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        jhb jhbVarC;
        jhb jhbVarC2;
        k5c k5cVarB;
        jhb jhbVar;
        k5c k5cVarB2;
        jhb jhbVar2;
        k5c k5cVarB3;
        jhb jhbVar3;
        f5c f5cVar;
        ko koVarJ;
        e5c e5cVar;
        int i = 2;
        int i2 = 0;
        int i3 = 3;
        jhb jhbVarC3 = 0;
        jhbVarC3 = 0;
        switch (this.a) {
            case 0:
                p24 p24Var = (p24) this.b;
                ws6 ws6Var = (ws6) this.c;
                float fS = p24Var.S((int) (4294967295L & ((xa6) obj).a));
                if (ws6Var != null) {
                    ws6Var.e(Double.valueOf(fS));
                }
                return iic.a;
            case 1:
                String str = (String) this.b;
                ve3 ve3Var = (ve3) this.c;
                eua euaVar = (eua) obj;
                euaVar.getClass();
                if (str != null) {
                    cua.c(str, euaVar);
                }
                if (ve3Var != null) {
                    cua.d(euaVar, ve3Var);
                }
                return iic.a;
            case 2:
                ru ruVar = (ru) this.b;
                q58 q58Var = ((z47) this.c).b;
                j1c j1cVar = (j1c) obj;
                x47 x47Var = (x47) ruVar.a;
                k5c k5cVarB4 = x47Var.b();
                jhb jhbVar4 = k5cVarB4 != null ? k5cVarB4.a : null;
                if ((((obb) q58Var).k() & 1) == 0 || (k5cVarB3 = x47Var.b()) == null) {
                    jhbVarC = null;
                } else {
                    jhbVar3 = k5cVarB3.b;
                }
                if (jhbVar4 != null) {
                    jhbVarC = jhbVar3;
                    jhbVarC = jhbVar4.c(jhbVarC);
                }
                jhbVarC = jhbVar3;
                if ((((obb) q58Var).k() & 2) == 0 || (k5cVarB2 = x47Var.b()) == null) {
                    jhbVarC2 = null;
                } else {
                    jhbVar2 = k5cVarB2.c;
                }
                if (jhbVarC != null) {
                    jhbVarC2 = jhbVar2;
                    jhbVarC2 = jhbVarC.c(jhbVarC2);
                }
                jhbVarC2 = jhbVar2;
                if ((((obb) q58Var).k() & 4) != 0 && (k5cVarB = x47Var.b()) != null) {
                    jhbVar = k5cVarB.d;
                }
                if (jhbVarC2 != null) {
                    jhbVarC3 = jhbVar;
                    jhbVarC3 = jhbVarC2.c(jhbVarC3);
                }
                jhbVarC3 = jhbVar;
                j1cVar.b = j1cVar.a.c(new fc4(25, new jo9(), ruVar, jhbVarC3));
                return iic.a;
            case 3:
                j5c j5cVar = (j5c) this.b;
                ru ruVar2 = (ru) this.c;
                fw9 fw9Var = (fw9) obj;
                su suVar = j5cVar.b;
                y68 y68Var = j5cVar.a;
                f5c f5cVar2 = (f5c) ((tbb) y68Var).getValue();
                if (rg6.d(suVar, (f5cVar2 == null || (e5cVar = f5cVar2.a) == null) ? null : e5cVar.a) && (f5cVar = (f5c) ((tbb) y68Var).getValue()) != null) {
                    m48 m48Var = f5cVar.b;
                    ru ruVarC = j5c.c(ruVar2, f5cVar);
                    if (ruVarC == null) {
                        koVarJ = null;
                    } else {
                        int i4 = ruVarC.c;
                        int i5 = ruVarC.b;
                        koVarJ = f5cVar.j(i5, i4);
                        fn9 fn9VarB = f5cVar.b(i5);
                        int i6 = i4 - 1;
                        koVarJ.n(((((long) Float.floatToRawIntBits(fn9VarB.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(m48Var.d(i5) == m48Var.d(i6) ? Math.min(f5cVar.b(i6).a, fn9VarB.a) : 0.0f)) << 32)) ^ (-9223372034707292160L));
                    }
                } else {
                    koVarJ = null;
                }
                ln5 ln5Var = koVarJ != null ? new ln5(koVarJ, 1) : null;
                if (ln5Var != null) {
                    fw9Var.r(ln5Var);
                    fw9Var.e(true);
                }
                return iic.a;
            case 4:
                List list = (List) this.b;
                List list2 = (List) this.c;
                o09 o09Var = (o09) obj;
                if (list != null) {
                    int size = list.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        lr8 lr8Var = (lr8) list.get(i7);
                        o09.l(o09Var, (p09) lr8Var.a, ((pa6) lr8Var.b).a);
                    }
                }
                if (list2 != null) {
                    int size2 = list2.size();
                    while (i2 < size2) {
                        lr8 lr8Var2 = (lr8) list2.get(i2);
                        p09 p09Var = (p09) lr8Var2.a;
                        ma5 ma5Var = (ma5) lr8Var2.b;
                        o09.l(o09Var, p09Var, ma5Var != null ? ((pa6) ma5Var.invoke()).a : 0L);
                        i2++;
                    }
                }
                return iic.a;
            case 5:
                ((fv7) this.b).j(((jb5) this.c).apply(obj));
                return iic.a;
            case 6:
                wye.e((xh3) this.b, null, bi3.d, new hn1((fdc) this.c, null), 1);
                return new wo(5);
            case 7:
                aq0 aq0Var = (aq0) this.b;
                ((tqa) aq0Var).I0(new bcb(new h4c(10, Thread.currentThread(), (xh3) this.c)));
                return new qz6(aq0Var, 17);
            case 8:
                fdc fdcVar = (fdc) this.b;
                fdc fdcVar2 = (fdc) this.c;
                fdcVar.j.add(fdcVar2);
                return new ip(28, fdcVar, fdcVar2);
            case 9:
                return new ip(29, (fdc) this.b, (bdc) this.c);
            case 10:
                Object obj2 = this.b;
                xh3 xh3Var = (xh3) this.c;
                ma5 ma5Var2 = (ma5) obj;
                if (obj2 == Thread.currentThread()) {
                    ma5Var2.invoke();
                } else {
                    wye.e(xh3Var, null, null, new lg2(ma5Var2, jhbVarC3, i), 3);
                }
                return iic.a;
            case 11:
                fdc fdcVar3 = (fdc) this.b;
                edc edcVar = (edc) this.c;
                fdcVar3.i.add(edcVar);
                return new mdc(i2, fdcVar3, edcVar);
            case 12:
                u5c u5cVar = (u5c) this.b;
                qfc qfcVar = (qfc) this.c;
                tfc tfcVar = (tfc) obj;
                synchronized (((sm6) u5cVar.b)) {
                    try {
                        boolean zB = tfcVar.b();
                        s9b s9bVar = (s9b) u5cVar.c;
                        if (zB) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return iic.a;
            case 13:
                njc njcVar = (njc) this.b;
                Function1 function1 = (Function1) this.c;
                ((Long) obj).getClass();
                float f = njcVar.e;
                njcVar.e = 0.0f;
                function1.invoke(Float.valueOf(f));
                return iic.a;
            case 14:
                llc llcVar = (llc) this.b;
                qm6 qm6Var = (qm6) this.c;
                synchronized (llcVar.k) {
                    llcVar.w.remove(qm6Var);
                }
                return iic.a;
            default:
                s0d s0dVar = (s0d) this.b;
                View view = (View) this.c;
                s0dVar.a(view);
                return new mdc(i3, s0dVar, view);
        }
    }

    public /* synthetic */ h4c(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
