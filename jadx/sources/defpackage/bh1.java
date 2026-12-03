package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bh1 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public Object h;

    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 java.lang.Object, still in use, count: 2, list:
          (r2v8 java.lang.Object) from 0x01be: PHI (r2 I:??) = (r2v5 java.lang.Object), (r2v8 java.lang.Object) binds: [B:99:0x01bd, B:125:0x01be] A[DONT_GENERATE, DONT_INLINE]
          (r2v8 java.lang.Object) from 0x01b2: CHECK_CAST (lxb) (r2v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public bh1(defpackage.iz2 r5, int r6) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.<init>(iz2, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077 A[Catch: all -> 0x0074, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:5:0x003d, B:7:0x0050, B:9:0x005c, B:11:0x0060, B:17:0x006e, B:18:0x0071, B:22:0x0077), top: B:72:0x003d, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r18v1, types: [af1, nc] */
    public static m27 b(bh1 bh1Var, a37 a37Var, pg1 pg1Var, r34 r34Var) {
        m27 m27VarB;
        Collection collectionUnmodifiableCollection;
        Object obj;
        boolean zContains;
        oc ocVar;
        c96 c96Var = c96.f;
        dcf.a("CX:bindToLifecycle-internal");
        try {
            abf.b();
            bi1 bi1Var = (bi1) bh1Var.d;
            bi1Var.getClass();
            af1 af1VarC = pg1Var.c(bi1Var.a.c());
            af1VarC.getClass();
            af1VarC.p(true);
            nc ncVarE = bh1Var.e(pg1Var);
            Object obj2 = null;
            ue1 ue1VarC = i1f.c(ncVarE, null);
            q27 q27Var = (q27) bh1Var.e;
            q27Var.getClass();
            synchronized (q27Var.a) {
                try {
                    m27VarB = (m27) q27Var.b.get(new zi0(System.identityHashCode(a37Var), ue1VarC));
                    if (m27VarB != null) {
                        wh1 wh1Var = m27VarB.c;
                        if (wh1Var.a.a.l() || ((ocVar = wh1Var.b) != null && ocVar.a.l())) {
                            q27Var.l(m27VarB);
                            m27VarB = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            q27 q27Var2 = (q27) bh1Var.e;
            q27Var2.getClass();
            synchronized (q27Var2.a) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(q27Var2.b.values());
            }
            for (gkc gkcVar : (List) r34Var.g) {
                for (Object obj3 : collectionUnmodifiableCollection) {
                    obj3.getClass();
                    m27 m27Var = (m27) obj3;
                    synchronized (m27Var.a) {
                        obj = obj2;
                        zContains = ((ArrayList) m27Var.c.y()).contains(gkcVar);
                    }
                    if (zContains && !rg6.d(m27Var.i(), a37Var)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{gkcVar}, 1)));
                    }
                    obj2 = obj;
                }
            }
            ?? r18 = obj2;
            if (m27VarB == null) {
                q27 q27Var3 = (q27) bh1Var.e;
                q27Var3.getClass();
                bi1 bi1Var2 = (bi1) bh1Var.d;
                bi1Var2.getClass();
                hxa hxaVar = bi1Var2.k;
                if (hxaVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                wh1 wh1Var2 = new wh1(af1VarC, r18, ncVarE, r18, c96Var, c96Var, (pd1) hxaVar.c, (zw9) hxaVar.e, (hlc) hxaVar.d);
                bi1 bi1Var3 = (bi1) bh1Var.d;
                bi1Var3.getClass();
                m27VarB = q27Var3.b(a37Var, wh1Var2, (m1a) bi1Var3.o.getValue());
            }
            if (!((List) r34Var.g).isEmpty()) {
                q27 q27Var4 = (q27) bh1Var.e;
                q27Var4.getClass();
                bi1 bi1Var4 = (bi1) bh1Var.d;
                bi1Var4.getClass();
                i9 i9Var = bi1Var4.g;
                if (i9Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                q27Var4.a(m27VarB, r34Var, (pd1) i9Var.f);
                ((HashSet) bh1Var.h).add(new zi0(System.identityHashCode(a37Var), ue1VarC));
            }
            Trace.endSection();
            return m27VarB;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (defpackage.pj1.g(r0, r6, r1) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.kf3 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.g
            clb r0 = (defpackage.clb) r0
            boolean r1 = r7 instanceof defpackage.yw8
            if (r1 == 0) goto L17
            r1 = r7
            yw8 r1 = (defpackage.yw8) r1
            int r2 = r1.c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.c = r2
            goto L1c
        L17:
            yw8 r1 = new yw8
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r6 = r1.a
            int r7 = r1.c
            r2 = 0
            r3 = 1
            r4 = 2
            zh3 r5 = defpackage.zh3.a
            if (r7 == 0) goto L39
            if (r7 == r3) goto L35
            if (r7 != r4) goto L2f
            defpackage.mwc.g(r6)
            goto L5a
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L35:
            defpackage.mwc.g(r6)
            goto L4b
        L39:
            defpackage.mwc.g(r6)
            n60 r6 = new n60
            r7 = 3
            r6.<init>(r4, r2, r7)
            r1.c = r3
            java.lang.Object r6 = defpackage.pj1.g(r0, r6, r1)
            if (r6 != r5) goto L4b
            goto L59
        L4b:
            n60 r6 = new n60
            r7 = 4
            r6.<init>(r4, r2, r7)
            r1.c = r4
            java.lang.Object r6 = defpackage.pj1.g(r0, r6, r1)
            if (r6 != r5) goto L5a
        L59:
            return r5
        L5a:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.a(kf3):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        r4 = (java.lang.String) defpackage.jv2.P(r5.b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(defpackage.ww8 r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.c
            g23 r0 = (defpackage.g23) r0
            r1 = 0
            if (r0 != 0) goto L8
            goto L31
        L8:
            java.lang.Object r4 = r4.b
            f00 r4 = (defpackage.f00) r4
            java.lang.String r2 = r5.a
            java.lang.String r3 = "permission.asked."
            java.lang.String r2 = r3.concat(r2)
            w10 r4 = r4.a
            v8 r4 = r4.d
            t8 r4 = r4.d
            java.lang.String r4 = r4.d(r2)
            java.lang.String r2 = "1"
            boolean r4 = defpackage.rg6.d(r4, r2)
            if (r4 != 0) goto L27
            goto L31
        L27:
            java.util.List r4 = r5.b
            java.lang.Object r4 = defpackage.jv2.P(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L32
        L31:
            return r1
        L32:
            int r5 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r5 >= r2) goto L41
            java.lang.String r2 = "android.permission.POST_NOTIFICATIONS"
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 == 0) goto L41
            goto L7d
        L41:
            r1 = 32
            if (r5 < r1) goto L4a
            boolean r1 = r0.shouldShowRequestPermissionRationale(r4)
            goto L7d
        L4a:
            r1 = 31
            if (r5 != r1) goto L79
            android.app.Application r5 = r0.getApplication()     // Catch: java.lang.Throwable -> L74
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L74
            java.lang.Class<android.content.pm.PackageManager> r1 = android.content.pm.PackageManager.class
            java.lang.String r2 = "shouldShowRequestPermissionRationale"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L74
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L74
            java.lang.Object[] r2 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L74
            java.lang.Object r5 = r1.invoke(r5, r2)     // Catch: java.lang.Throwable -> L74
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L74
            boolean r4 = r5.booleanValue()     // Catch: java.lang.Throwable -> L74
        L72:
            r1 = r4
            goto L7d
        L74:
            boolean r4 = r0.shouldShowRequestPermissionRationale(r4)
            goto L72
        L79:
            boolean r1 = r0.shouldShowRequestPermissionRationale(r4)
        L7d:
            r4 = r1 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.c(ww8):boolean");
    }

    public dd1 d(pg1 pg1Var) {
        Iterator it = pg1Var.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ti0 ti0Var = x17.b;
            if (!rg6.d(ti0Var, ti0Var)) {
                synchronized (dv4.a) {
                }
                ((Context) this.f).getClass();
            }
        }
        return ed1.a;
    }

    public nc e(pg1 pg1Var) {
        Object ncVar;
        dcf.a("CX:getCameraInfo");
        try {
            bi1 bi1Var = (bi1) this.d;
            bi1Var.getClass();
            ye1 ye1VarQ = pg1Var.c(bi1Var.a.c()).q();
            ye1VarQ.getClass();
            dd1 dd1VarD = d(pg1Var);
            String strG = ye1VarQ.g();
            strG.getClass();
            ue1 ue1VarB = i1f.b(strG, null, dd1VarD.a);
            synchronized (this.a) {
                ncVar = ((HashMap) this.g).get(ue1VarB);
                if (ncVar == null) {
                    ncVar = new nc(ye1VarQ, dd1VarD);
                    ((HashMap) this.g).put(ue1VarB, ncVar);
                }
            }
            nc ncVar2 = (nc) ncVar;
            Trace.endSection();
            return ncVar2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void f(bi1 bi1Var, Context context) {
        ig1 ig1Var;
        synchronized (this.a) {
            this.d = bi1Var;
            this.f = context;
            if (bi1Var != null && (ig1Var = bi1Var.n) != null) {
                ScheduledExecutorService scheduledExecutorServiceE = pn7.e();
                scheduledExecutorServiceE.getClass();
                ig1Var.n.add(new gg1(this, scheduledExecutorServiceE));
                ((dl5) scheduledExecutorServiceE).execute(new dg1(ig1Var, this));
            }
        }
    }

    public boolean g(ww8 ww8Var) {
        ww8Var.getClass();
        List list = ww8Var.b;
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            if (pj1.a((Application) this.a, (String) it.next()) == 0) {
                z = true;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        if (!arrayList.isEmpty()) {
            if (ww8Var == ww8.d || ww8Var == ww8.g) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                }
                return false;
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (!((Boolean) obj2).booleanValue()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public String h() {
        ww8 ww8Var = ww8.d;
        if (g(ww8Var)) {
            return "when_in_use";
        }
        return c(ww8Var) ? "denied" : "undetermined";
    }

    public String i() {
        if (Build.VERSION.SDK_INT < 33) {
            return new gg8((Application) this.a).a.areNotificationsEnabled() ? "granted" : "denied";
        }
        ww8 ww8Var = ww8.c;
        if (g(ww8Var)) {
            return "granted";
        }
        return c(ww8Var) ? "denied" : "undetermined";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(ww8 ww8Var, kf3 kf3Var) {
        zw8 zw8Var;
        ww8 ww8Var2;
        l78 l78Var;
        Throwable th;
        l78 l78Var2;
        if (kf3Var instanceof zw8) {
            zw8Var = (zw8) kf3Var;
            int i = zw8Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zw8Var.e = i - Integer.MIN_VALUE;
            } else {
                zw8Var = new zw8(this, kf3Var);
            }
        } else {
            zw8Var = new zw8(this, kf3Var);
        }
        Object objG = zw8Var.c;
        int i2 = zw8Var.e;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                if (g(ww8Var)) {
                    return new ax8(true, false);
                }
                n78 n78Var = (n78) this.f;
                zw8Var.a = ww8Var;
                zw8Var.b = n78Var;
                zw8Var.e = 1;
                if (n78Var.f(zw8Var) != zh3Var) {
                    ww8Var2 = ww8Var;
                    l78Var = n78Var;
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l78Var2 = zw8Var.b;
                try {
                    mwc.g(objG);
                    ax8 ax8Var = (ax8) objG;
                    ((n78) l78Var2).h(null);
                    return ax8Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            }
            l78Var = zw8Var.b;
            ww8Var2 = zw8Var.a;
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            yk5 yk5Var = in7.a.f;
            cy5 cy5Var = new cy5(this, ww8Var2, jf3Var, 25);
            zw8Var.a = null;
            zw8Var.b = l78Var;
            zw8Var.e = 2;
            objG = wye.g(yk5Var, cy5Var, zw8Var);
            if (objG != zh3Var) {
                l78Var2 = l78Var;
                ax8 ax8Var2 = (ax8) objG;
                ((n78) l78Var2).h(null);
                return ax8Var2;
            }
            return zh3Var;
        } catch (Throwable th3) {
            l78 l78Var3 = l78Var;
            th = th3;
            l78Var2 = l78Var3;
            ((n78) l78Var2).h(null);
            throw th;
        }
    }

    public void k(int i) {
        ng1 ng1Var;
        bi1 bi1Var = (bi1) this.d;
        if (bi1Var != null) {
            bi1Var.getClass();
            i9 i9Var = bi1Var.g;
            if (i9Var == null) {
                oq3.j("CameraX not initialized yet.");
                return;
            }
            pd1 pd1Var = (pd1) i9Var.f;
            synchronized (pd1Var.b) {
                pd1Var.e = i;
                ng1Var = pd1Var.c;
            }
            if (ng1Var == null) {
                return;
            }
            pd1Var.f = i == 2;
            Iterator it = ng1Var.c().iterator();
            it.getClass();
            while (it.hasNext()) {
                af1 af1Var = (af1) it.next();
                cf1 cf1Var = af1Var instanceof cf1 ? (cf1) af1Var : null;
                if (cf1Var != null) {
                    if (i == 1) {
                        llc llcVar = cf1Var.a;
                        synchronized (llcVar.k) {
                            llcVar.o = true;
                        }
                    } else if (i != 2) {
                        continue;
                    } else {
                        llc llcVar2 = cf1Var.a;
                        synchronized (llcVar2.k) {
                            llcVar2.o = false;
                        }
                    }
                }
            }
        }
    }

    public xw8 l(ww8 ww8Var) {
        ww8Var.getClass();
        if (g(ww8Var)) {
            return xw8.a;
        }
        return c(ww8Var) ? xw8.b : xw8.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object m(String str, int i, long j, ob1 ob1Var, af0 af0Var, kf3 kf3Var) throws Throwable {
        xg1 xg1Var;
        ob1 ob1Var2;
        af0 af0Var2;
        long j2;
        int i2;
        String str2;
        if (kf3Var instanceof xg1) {
            xg1Var = (xg1) kf3Var;
            int i3 = xg1Var.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xg1Var.X = i3 - Integer.MIN_VALUE;
            } else {
                xg1Var = new xg1(this, kf3Var);
            }
        } else {
            xg1Var = new xg1(this, kf3Var);
        }
        Object objG = xg1Var.f;
        zh3 zh3Var = zh3.a;
        int i4 = xg1Var.X;
        jf3 jf3Var = null;
        if (i4 == 0) {
            mwc.g(objG);
            ub1 ub1Var = (ub1) this.b;
            xg1Var.a = str;
            xg1Var.b = ob1Var;
            xg1Var.c = af0Var;
            xg1Var.d = i;
            xg1Var.e = j;
            xg1Var.X = 1;
            synchronized (ub1Var.f) {
                gf1 gf1Var = (gf1) ub1Var.f.get(str);
                objG = gf1Var != null ? gf1Var : wye.g(ub1Var.b.d, new m6(ub1Var, str, jf3Var, 22), xg1Var);
            }
            if (objG != zh3Var) {
                ob1Var2 = ob1Var;
                af0Var2 = af0Var;
                j2 = j;
                i2 = i;
                str2 = str;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                mwc.g(objG);
                return objG;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = xg1Var.e;
        int i5 = xg1Var.d;
        af0 af0Var3 = xg1Var.c;
        ob1 ob1Var3 = xg1Var.b;
        String str3 = xg1Var.a;
        mwc.g(objG);
        af0Var2 = af0Var3;
        j2 = j3;
        ob1Var2 = ob1Var3;
        str2 = str3;
        i2 = i5;
        oxb oxbVar = (oxb) this.e;
        rb1 rb1Var = (rb1) this.c;
        vb1 vb1Var = (vb1) this.d;
        f7c f7cVar = (f7c) this.g;
        mf1 mf1Var = (mf1) this.f;
        ah1 ah1Var = new ah1(this, str2, new bk(str2, (gf1) objG, i2, j2, oxbVar, rb1Var, ob1Var2, vb1Var, f7cVar, af0Var2, mf1Var.a, mf1Var.b), jf3Var, 0);
        xg1Var.a = null;
        xg1Var.b = null;
        xg1Var.c = null;
        xg1Var.X = 2;
        wrb wrbVar = new wrb(xg1Var, xg1Var.getContext());
        Object objC = pif.c(wrbVar, true, wrbVar, ah1Var);
        return objC == zh3Var ? zh3Var : objC;
    }

    public void n() {
        dcf.a("CX:unbindAll");
        try {
            abf.b();
            k(0);
            q27 q27Var = (q27) this.e;
            q27Var.getClass();
            q27Var.k((HashSet) this.h);
        } finally {
            Trace.endSection();
        }
    }

    public bh1(Application application, f00 f00Var) {
        this.a = application;
        this.b = f00Var;
        this.f = new n78();
        this.g = anf.a(Boolean.FALSE);
        na9.X.f.a(new l00(this, 2));
    }

    public bh1(vo2 vo2Var, vo2 vo2Var2, eu1 eu1Var, sc2 sc2Var, vo2 vo2Var3, sc2 sc2Var2, z63 z63Var, eu1 eu1Var2, z63 z63Var2, z63 z63Var3, z63 z63Var4) {
        this.a = eu1Var;
        this.b = sc2Var;
        this.c = sc2Var2;
        this.d = z63Var;
        this.e = eu1Var2;
        this.f = z63Var2;
        this.g = z63Var3;
        this.h = z63Var4;
    }

    public bh1(int i) {
        switch (i) {
            case 3:
                this.a = new Object();
                this.c = o56.c;
                this.g = new HashMap();
                this.h = new HashSet();
                break;
            default:
                this.a = new int[16];
                this.b = new int[16];
                this.c = new int[16];
                this.d = new int[16];
                this.e = new int[16];
                this.f = new int[16];
                this.g = new int[16];
                this.h = new int[16];
                break;
        }
    }

    public bh1(pz0 pz0Var, ub1 ub1Var, rb1 rb1Var, vb1 vb1Var, oxb oxbVar, mf1 mf1Var, f7c f7cVar) {
        ub1Var.getClass();
        rb1Var.getClass();
        vb1Var.getClass();
        oxbVar.getClass();
        f7cVar.getClass();
        this.a = pz0Var;
        this.b = ub1Var;
        this.c = rb1Var;
        this.d = vb1Var;
        this.e = oxbVar;
        this.f = mf1Var;
        this.g = f7cVar;
        this.h = zif.b();
    }
}
