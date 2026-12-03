package defpackage;

import android.util.Log;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.concurrent.futures.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 implements kd1 {
    public final z15 b;
    public final w45 c;
    public final mmb d;
    public final n5d e;
    public final ma1 f;
    public final llc g;
    public final plc h;

    public hd1(qf1 qf1Var, ir4 ir4Var, z15 z15Var, w45 w45Var, mmb mmbVar, gac gacVar, zl7 zl7Var, j5d j5dVar, n5d n5dVar, ma1 ma1Var, llc llcVar, plc plcVar, dsc dscVar) {
        qf1Var.getClass();
        ir4Var.getClass();
        z15Var.getClass();
        w45Var.getClass();
        mmbVar.getClass();
        gacVar.getClass();
        zl7Var.getClass();
        j5dVar.getClass();
        n5dVar.getClass();
        ma1Var.getClass();
        llcVar.getClass();
        plcVar.getClass();
        dscVar.getClass();
        this.b = z15Var;
        this.c = w45Var;
        this.d = mmbVar;
        this.e = n5dVar;
        this.f = ma1Var;
        this.g = llcVar;
        this.h = plcVar;
    }

    @Override // defpackage.kd1
    public final void a() {
        this.e.a();
    }

    @Override // defpackage.kd1
    public final void b(pxa pxaVar) {
        this.e.b(pxaVar);
    }

    @Override // defpackage.kd1
    public final void c(s63 s63Var) {
        s63Var.getClass();
        sb1 sb1Var = new sb1(1);
        s63Var.f(new q00(1, sb1Var, s63Var));
        pm7 pm7Var = new pm7(wm8.c(sb1Var.b));
        ma1 ma1Var = this.f;
        ma1Var.getClass();
        na1 na1Var = ma1Var.a;
        na1Var.a(pm7Var);
        p2f.f(ikf.c(na1Var.b(ma1Var.d, true), "addCaptureRequestOptions"));
    }

    @Override // defpackage.kd1
    public final void d(int i) {
        boolean z = true;
        this.b.d(i, true);
        if (i != 1 && i != 0) {
            z = false;
        }
        this.e.e(z);
    }

    @Override // defpackage.kd1
    public final void e(l36 l36Var) {
        this.b.h = l36Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [bi3, java.util.concurrent.CancellationException, jf3, lh3] */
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
    @Override // defpackage.kd1
    public final n67 f(lk4 lk4Var) {
        i13 i13Var;
        q91 q91VarC;
        List list;
        List listM;
        Object obj;
        wx3 wx3VarC;
        w45 w45Var = this.c;
        plc plcVar = w45Var.d;
        Integer num = w45Var.j;
        Integer num2 = w45Var.i;
        Integer num3 = w45Var.h;
        h5d h5dVar = w45Var.e;
        i13 i13VarB = zif.b();
        okc okcVar = w45Var.f;
        if (okcVar != null) {
            ekb ekbVar = w45Var.p;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            ekb ekbVar2 = w45Var.q;
            if (ekbVar2 != null) {
                ekbVar2.cancel(null);
            }
            i13 i13Var2 = w45Var.o;
            if (i13Var2 != null) {
                ch0.v(i13Var2, "Cancelled by another startFocusAndMetering()");
            }
            i13 i13Var3 = w45Var.n;
            if (i13Var3 != null) {
                ch0.v(i13Var3, "Cancelled by another startFocusAndMetering()");
            }
            w45Var.n = i13VarB;
            List list2 = (List) lk4Var.c;
            list2.getClass();
            List listK = lq3.k(list2, num2.intValue(), h5dVar.i(), w45Var.c(), 2, w45Var.b);
            List list3 = (List) lk4Var.b;
            list3.getClass();
            List listK2 = lq3.k(list3, num3.intValue(), h5dVar.i(), w45Var.c(), 1, w45Var.b);
            List list4 = (List) lk4Var.d;
            list4.getClass();
            List listK3 = lq3.k(list4, num.intValue(), h5dVar.i(), w45Var.c(), 4, w45Var.b);
            if (listK.isEmpty() && listK2.isEmpty() && listK3.isEmpty()) {
                i13VarB.g0(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                q91VarC = ikf.c(i13VarB, "Deferred.asListenableFuture");
            } else {
                if (!listK2.isEmpty()) {
                    xkb xkbVar = w45Var.c;
                    synchronized (xkbVar.d) {
                        xkbVar.l = 1;
                    }
                    xkbVar.f();
                }
                if (num2.intValue() > 0) {
                    if (listK.isEmpty()) {
                        listK = x40.M(he1.a);
                    }
                    list = listK;
                } else {
                    list = null;
                }
                if (num3.intValue() > 0) {
                    listM = listK2.isEmpty() ? x40.M(he1.a) : listK2;
                } else {
                    listM = null;
                }
                if (num.intValue() <= 0) {
                    listK3 = null;
                } else if (listK3.isEmpty()) {
                    listK3 = x40.M(he1.a);
                }
                if (listK2.isEmpty() || !w45Var.k) {
                    obj = null;
                    List list5 = listM;
                    List list6 = listK3;
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "startFocusAndMetering: updating 3A regions only");
                    }
                    wx3VarC = okcVar.c(list, list5, list6);
                } else {
                    long j = lk4Var.a;
                    if (j <= 0 || j >= 5000) {
                        j = 5000;
                    }
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "startFocusAndMetering: updating 3A regions & triggering AF");
                    }
                    sh7 sh7Var = num3.intValue() > 0 ? new sh7(1) : null;
                    List list7 = pd.b;
                    ArrayList arrayList = w45Var.l;
                    pd pdVar = new pd((arrayList != null && (arrayList.contains(new pd(1)) || arrayList.contains(new pd(1)))) ? 1 : 0);
                    long jConvert = TimeUnit.NANOSECONDS.convert(j, TimeUnit.MILLISECONDS);
                    sh7 sh7Var2 = sh7Var;
                    obj = null;
                    wx3VarC = okcVar.a(list, listM, listK3, sh7Var2, pdVar, jConvert);
                }
                ?? r7 = obj;
                wx3 wx3Var = wx3VarC;
                i13Var = i13VarB;
                wx3Var.invokeOnCompletion(new tp(i13VarB, wx3Var, w45Var, true ^ listK2.isEmpty(), 3));
                ekb ekbVar3 = w45Var.p;
                if (ekbVar3 != 0) {
                    ekbVar3.cancel(r7);
                }
                w45Var.p = wye.e(plcVar.e, r7, r7, new ka1(i13Var, r7, 4), 3);
                long j2 = lk4Var.a;
                if (j2 > 0) {
                    ekb ekbVar4 = w45Var.q;
                    if (ekbVar4 != 0) {
                        ekbVar4.cancel(r7);
                    }
                    w45Var.q = wye.e(plcVar.e, r7, r7, new s1(j2, w45Var, okcVar, i13Var, null, 2), 3);
                }
            }
            return p2f.f(q91VarC);
        }
        i13Var = i13VarB;
        ch0.v(i13Var, "Camera is not active.");
        q91VarC = ikf.c(i13Var, "Deferred.asListenableFuture");
        return p2f.f(q91VarC);
    }

    @Override // defpackage.kd1
    public final n67 g(ArrayList arrayList, int i, int i2) {
        mmb mmbVar = this.d;
        mmbVar.getClass();
        i13 i13VarB = zif.b();
        wye.e(mmbVar.b.e, null, null, new df2(arrayList, i, i2, i13VarB, mmbVar, null), 3);
        return p2f.f(ikf.c(i13VarB, "Deferred.asListenableFuture"));
    }

    @Override // defpackage.kd1
    public final s63 h() {
        pm7 pm7Var;
        na1 na1Var = this.f.a;
        synchronized (na1Var.a) {
            tb1 tb1VarA = na1Var.c.a();
            sb1 sb1Var = new sb1(1);
            tb1VarA.f(new q00(1, sb1Var, tb1VarA));
            pm7Var = new pm7(wm8.c(sb1Var.b));
        }
        return pm7Var;
    }

    @Override // defpackage.kd1
    public final void i() {
        ma1 ma1Var = this.f;
        na1 na1Var = ma1Var.a;
        synchronized (na1Var.a) {
            na1Var.c = new sb1(0);
        }
        p2f.f(ikf.c(ma1Var.a.b(ma1Var.d, true), "clearCaptureRequestOptions"));
    }

    @Override // defpackage.kd1
    public final n67 j(int i) {
        lkc lkcVarG = this.g.g();
        if (lkcVarG == null) {
            return new o56(new CameraControl$OperationCanceledException("Camera is not active."), 1);
        }
        cf3 cf3Var = this.h.e;
        b bVar = new b();
        bVar.c = new zt9();
        q91 q91Var = new q91(bVar);
        bVar.b = q91Var;
        bVar.a = gd1.class;
        try {
            bVar.a = wye.e(cf3Var, null, null, new fd1(bVar, (jf3) null, lkcVarG, i, this), 3);
            return q91Var;
        } catch (Exception e) {
            q91Var.c(e);
            return q91Var;
        }
    }
}
