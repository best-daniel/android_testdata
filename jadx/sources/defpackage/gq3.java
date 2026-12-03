package defpackage;

import androidx.datastore.core.CorruptionException;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gq3 implements op3 {
    public final hxa Y;
    public final xub Z;
    public final dz4 a;
    public final fi3 b;
    public final xh3 c;
    public final yp3 d;
    public int f;
    public ekb g;
    public final xub y1;
    public final ny7 z1;
    public final n78 e = new n78();
    public final pm7 X = new pm7(19);

    public gq3(dz4 dz4Var, List list, fi3 fi3Var, xh3 xh3Var) {
        this.a = dz4Var;
        this.b = fi3Var;
        this.c = xh3Var;
        jf3 jf3Var = null;
        this.d = new yp3(new ib3(this, jf3Var, 2), 5);
        this.Y = new hxa(this, list);
        final int i = 0;
        this.Z = new xub(new ma5(this) { // from class: pp3
            public final /* synthetic */ gq3 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() throws IOException {
                int i2 = i;
                gq3 gq3Var = this.b;
                switch (i2) {
                    case 0:
                        dz4 dz4Var2 = gq3Var.a;
                        File canonicalFile = ((File) dz4Var2.b.invoke()).getCanonicalFile();
                        synchronized (dz4.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = dz4.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new gz4(canonicalFile, (k7b) dz4Var2.a.invoke(canonicalFile), new cz4(canonicalFile, 0));
                    default:
                        return ((gz4) gq3Var.Z.getValue()).b;
                }
            }
        });
        final int i2 = 1;
        this.y1 = new xub(new ma5(this) { // from class: pp3
            public final /* synthetic */ gq3 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() throws IOException {
                int i3 = i2;
                gq3 gq3Var = this.b;
                switch (i3) {
                    case 0:
                        dz4 dz4Var2 = gq3Var.a;
                        File canonicalFile = ((File) dz4Var2.b.invoke()).getCanonicalFile();
                        synchronized (dz4.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = dz4.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new gz4(canonicalFile, (k7b) dz4Var2.a.invoke(canonicalFile), new cz4(canonicalFile, 0));
                    default:
                        return ((gz4) gq3Var.Z.getValue()).b;
                }
            }
        });
        ze2 ze2Var = new ze2(this, 18);
        uj3 uj3Var = new uj3(3);
        v83 v83Var = new v83(this, jf3Var, 14);
        ny7 ny7Var = new ny7();
        ny7Var.a = xh3Var;
        ny7Var.b = v83Var;
        ny7Var.c = a4f.a(Integer.MAX_VALUE, null, null, 6);
        ny7Var.d = new uf5(11);
        dm6 dm6Var = (dm6) xh3Var.t().get(pt2.f);
        if (dm6Var != null) {
            dm6Var.invokeOnCompletion(new fc4(20, ze2Var, ny7Var, uj3Var));
        }
        this.z1 = ny7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        zp3 zp3Var;
        n78 n78Var;
        if (kf3Var instanceof zp3) {
            zp3Var = (zp3) kf3Var;
            int i = zp3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zp3Var.d = i - Integer.MIN_VALUE;
            } else {
                zp3Var = new zp3(this, kf3Var);
            }
        } else {
            zp3Var = new zp3(this, kf3Var);
        }
        Object obj = zp3Var.b;
        int i2 = zp3Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            n78 n78Var2 = this.e;
            zp3Var.a = n78Var2;
            zp3Var.d = 1;
            Object objF = n78Var2.f(zp3Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
            n78Var = n78Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n78Var = zp3Var.a;
            mwc.g(obj);
        }
        try {
            int i3 = this.f - 1;
            this.f = i3;
            if (i3 == 0) {
                ekb ekbVar = this.g;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                this.g = null;
            }
            return iic.a;
        } finally {
            n78Var.h(null);
        }
    }

    public final k7b b() {
        return (k7b) this.y1.getValue();
    }

    @Override // defpackage.op3
    public final Object c(bb5 bb5Var, kf3 kf3Var) {
        ojc ojcVar = (ojc) kf3Var.getContext().get(tsf.A1);
        if (ojcVar != null) {
            ojcVar.a(this);
        }
        return wye.g(new ojc(ojcVar, this), new ib3(this, bb5Var, (jf3) null, 3), kf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(kx7 kx7Var, kf3 kf3Var) {
        aq3 aq3Var;
        i13 i13Var;
        if (kf3Var instanceof aq3) {
            aq3Var = (aq3) kf3Var;
            int i = aq3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aq3Var.d = i - Integer.MIN_VALUE;
            } else {
                aq3Var = new aq3(this, kf3Var);
            }
        } else {
            aq3Var = new aq3(this, kf3Var);
        }
        Object ev9Var = aq3Var.b;
        int i2 = aq3Var.d;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(ev9Var);
            i13 i13Var2 = kx7Var.b;
            try {
                lh3 lh3VarPlus = kx7Var.d.plus(aq3Var.getContext());
                v83 v83Var = new v83(this, kx7Var, jf3Var, 12);
                aq3Var.a = i13Var2;
                aq3Var.d = 1;
                Object objG = wye.g(lh3VarPlus, v83Var, aq3Var);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
                ev9Var = objG;
                i13Var = i13Var2;
            } catch (Throwable th) {
                th = th;
                i13Var = i13Var2;
                ev9Var = new ev9(th);
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i13Var = aq3Var.a;
            try {
                mwc.g(ev9Var);
            } catch (Throwable th2) {
                th = th2;
                ev9Var = new ev9(th);
            }
        }
        Throwable thA = gv9.a(ev9Var);
        if (thA == null) {
            i13Var.S(ev9Var);
        } else {
            i13Var.g0(thA);
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(kf3 kf3Var) {
        bq3 bq3Var;
        n78 n78Var;
        if (kf3Var instanceof bq3) {
            bq3Var = (bq3) kf3Var;
            int i = bq3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bq3Var.d = i - Integer.MIN_VALUE;
            } else {
                bq3Var = new bq3(this, kf3Var);
            }
        } else {
            bq3Var = new bq3(this, kf3Var);
        }
        Object obj = bq3Var.b;
        int i2 = bq3Var.d;
        int i3 = 1;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(obj);
            n78 n78Var2 = this.e;
            bq3Var.a = n78Var2;
            bq3Var.d = 1;
            Object objF = n78Var2.f(bq3Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
            n78Var = n78Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n78Var = bq3Var.a;
            mwc.g(obj);
        }
        try {
            int i4 = this.f + 1;
            this.f = i4;
            if (i4 == 1) {
                this.g = wye.e(this.c, null, null, new up3(this, jf3Var, i3), 3);
            }
            return iic.a;
        } finally {
            n78Var.h(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r1.J(r0) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.kf3 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.cq3
            if (r0 == 0) goto L13
            r0 = r7
            cq3 r0 = (defpackage.cq3) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            cq3 r0 = new cq3
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 1
            zh3 r4 = defpackage.zh3.a
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            int r0 = r0.a
            defpackage.mwc.g(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5c
        L2c:
            r7 = move-exception
            goto L63
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            r6 = 0
            return r6
        L35:
            defpackage.mwc.g(r7)
            goto L49
        L39:
            defpackage.mwc.g(r7)
            k7b r7 = r6.b()
            r0.d = r3
            java.lang.Integer r7 = r7.a()
            if (r7 != r4) goto L49
            goto L5b
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            hxa r1 = r6.Y     // Catch: java.lang.Throwable -> L5f
            r0.a = r7     // Catch: java.lang.Throwable -> L5f
            r0.d = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r1.J(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r4) goto L5c
        L5b:
            return r4
        L5c:
            iic r6 = defpackage.iic.a
            return r6
        L5f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L63:
            vl9 r1 = new vl9
            r1.<init>(r7, r0)
            pm7 r6 = r6.X
            r6.Y(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.f(kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        if (r11 == r7) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(boolean r10, defpackage.jf3 r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.dq3
            if (r0 == 0) goto L13
            r0 = r11
            dq3 r0 = (defpackage.dq3) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            dq3 r0 = new dq3
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            pm7 r2 = r9.X
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            zh3 r7 = defpackage.zh3.a
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            defpackage.mwc.g(r11)
            goto La4
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r9)
            return r6
        L37:
            defpackage.mwc.g(r11)
            goto L8d
        L3b:
            boolean r10 = r0.a
            ukb r1 = r0.b
            defpackage.mwc.g(r11)
            goto L5f
        L43:
            defpackage.mwc.g(r11)
            ukb r1 = r2.N()
            boolean r11 = r1 instanceof defpackage.yhc
            if (r11 != 0) goto Lb8
            k7b r11 = r9.b()
            r0.b = r1
            r0.a = r10
            r0.e = r5
            java.lang.Integer r11 = r11.a()
            if (r11 != r7) goto L5f
            goto La3
        L5f:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r5 = r1 instanceof defpackage.ko3
            if (r5 == 0) goto L6f
            r8 = r1
            ko3 r8 = (defpackage.ko3) r8
            int r8 = r8.a
            goto L70
        L6f:
            r8 = -1
        L70:
            if (r5 == 0) goto L75
            if (r11 != r8) goto L75
            return r1
        L75:
            if (r10 == 0) goto L90
            k7b r10 = r9.b()
            ea r11 = new ea
            r1 = 10
            r11.<init>(r9, r6, r1)
            r0.b = r6
            r0.e = r4
            java.lang.Object r11 = r10.b(r11, r0)
            if (r11 != r7) goto L8d
            goto La3
        L8d:
            lr8 r11 = (defpackage.lr8) r11
            goto La6
        L90:
            k7b r10 = r9.b()
            m71 r11 = new m71
            r11.<init>(r9, r8, r6, r4)
            r0.b = r6
            r0.e = r3
            java.lang.Object r11 = r10.c(r11, r0)
            if (r11 != r7) goto La4
        La3:
            return r7
        La4:
            lr8 r11 = (defpackage.lr8) r11
        La6:
            java.lang.Object r9 = r11.a
            ukb r9 = (defpackage.ukb) r9
            java.lang.Object r10 = r11.b
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb7
            r2.Y(r9)
        Lb7:
            return r9
        Lb8:
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.oq3.j(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq3.g(boolean, jf3):java.lang.Object");
    }

    @Override // defpackage.op3
    public final u25 getData() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009a A[Catch: CorruptionException -> 0x005b, TryCatch #0 {CorruptionException -> 0x005b, blocks: (B:20:0x0056, B:55:0x00f1, B:25:0x0060, B:52:0x00d6, B:33:0x0075, B:41:0x009a, B:43:0x00a0, B:37:0x007e, B:49:0x00c7), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:62:0x0118, B:64:0x012a, B:65:0x012f), top: B:80:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012f A[Catch: all -> 0x0153, TRY_LEAVE, TryCatch #1 {all -> 0x0153, blocks: (B:62:0x0118, B:64:0x012a, B:65:0x012f), top: B:80:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0147  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(boolean z, kf3 kf3Var) {
        eq3 eq3Var;
        oo9 oo9Var;
        CorruptionException corruptionException;
        oo9 oo9Var2;
        mo9 mo9Var;
        Throwable th;
        CorruptionException corruptionException2;
        da daVar;
        Object objB;
        oo9 oo9Var3;
        mo9 mo9Var2;
        int iHashCode;
        Integer numA;
        boolean z2;
        int i;
        Object obj;
        if (kf3Var instanceof eq3) {
            eq3Var = (eq3) kf3Var;
            int i2 = eq3Var.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eq3Var.X = i2 - Integer.MIN_VALUE;
            } else {
                eq3Var = new eq3(this, kf3Var);
            }
        } else {
            eq3Var = new eq3(this, kf3Var);
        }
        eq3 eq3Var2 = eq3Var;
        Object objA = eq3Var2.f;
        int i3 = eq3Var2.X;
        int i4 = 3;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        try {
            switch (i3) {
                case 0:
                    mwc.g(objA);
                    if (z) {
                        eq3Var2.a = z;
                        eq3Var2.X = 1;
                        objA = ((gz4) this.Z.getValue()).a(new wp3(3, (jf3) null), eq3Var2);
                        if (objA != zh3Var) {
                            if (objA != null) {
                                iHashCode = objA.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            k7b k7bVarB = b();
                            eq3Var2.b = objA;
                            eq3Var2.a = z;
                            eq3Var2.e = iHashCode;
                            eq3Var2.X = 2;
                            numA = k7bVarB.a();
                            if (numA != zh3Var) {
                                int i5 = iHashCode;
                                z2 = z;
                                i = i5;
                                obj = objA;
                                objA = numA;
                                return new ko3(obj, i, ((Number) objA).intValue());
                            }
                        }
                    } else {
                        k7b k7bVarB2 = b();
                        eq3Var2.a = z;
                        eq3Var2.X = 3;
                        objA = k7bVarB2.a();
                        if (objA != zh3Var) {
                            int iIntValue = ((Number) objA).intValue();
                            k7b k7bVarB3 = b();
                            m71 m71Var = new m71(this, iIntValue, jf3Var, i4);
                            eq3Var2.a = z;
                            eq3Var2.X = 4;
                            objA = k7bVarB3.c(m71Var, eq3Var2);
                            if (objA == zh3Var) {
                            }
                            return (ko3) objA;
                        }
                    }
                    return zh3Var;
                case 1:
                    z = eq3Var2.a;
                    mwc.g(objA);
                    if (objA != null) {
                        iHashCode = objA.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    k7b k7bVarB4 = b();
                    eq3Var2.b = objA;
                    eq3Var2.a = z;
                    eq3Var2.e = iHashCode;
                    eq3Var2.X = 2;
                    numA = k7bVarB4.a();
                    if (numA != zh3Var) {
                        int i6 = iHashCode;
                        z2 = z;
                        i = i6;
                        obj = objA;
                        objA = numA;
                        return new ko3(obj, i, ((Number) objA).intValue());
                    }
                    return zh3Var;
                case 2:
                    i = eq3Var2.e;
                    z2 = eq3Var2.a;
                    obj = eq3Var2.b;
                    try {
                        mwc.g(objA);
                        return new ko3(obj, i, ((Number) objA).intValue());
                    } catch (CorruptionException e) {
                        e = e;
                        z = z2;
                        oo9 oo9Var4 = new oo9();
                        eq3Var2.b = e;
                        eq3Var2.c = oo9Var4;
                        eq3Var2.d = oo9Var4;
                        eq3Var2.a = z;
                        eq3Var2.X = 5;
                        Object objC = this.b.c(e);
                        if (objC != zh3Var) {
                            oo9Var = oo9Var4;
                            corruptionException = e;
                            objA = objC;
                            oo9Var2 = oo9Var;
                            oo9Var2.a = objA;
                            mo9Var = new mo9();
                            try {
                                daVar = new da(oo9Var, this, mo9Var, jf3Var, 2);
                                eq3Var2.b = corruptionException;
                                eq3Var2.c = oo9Var;
                                eq3Var2.d = mo9Var;
                                eq3Var2.X = 6;
                                if (z) {
                                    objB = daVar.invoke(eq3Var2);
                                } else {
                                    objB = b().b(new fa(daVar, null, 6), eq3Var2);
                                }
                                if (objB != zh3Var) {
                                    oo9Var3 = oo9Var;
                                    mo9Var2 = mo9Var;
                                    Object obj2 = oo9Var3.a;
                                    return new ko3(obj2, obj2 != null ? obj2.hashCode() : 0, mo9Var2.a);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                corruptionException2 = corruptionException;
                                yqf.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return zh3Var;
                    }
                case 3:
                    z = eq3Var2.a;
                    mwc.g(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    k7b k7bVarB5 = b();
                    m71 m71Var2 = new m71(this, iIntValue2, jf3Var, i4);
                    eq3Var2.a = z;
                    eq3Var2.X = 4;
                    objA = k7bVarB5.c(m71Var2, eq3Var2);
                    if (objA == zh3Var) {
                        return zh3Var;
                    }
                    return (ko3) objA;
                case 4:
                    boolean z3 = eq3Var2.a;
                    mwc.g(objA);
                    return (ko3) objA;
                case 5:
                    z = eq3Var2.a;
                    oo9 oo9Var5 = (oo9) eq3Var2.d;
                    oo9 oo9Var6 = eq3Var2.c;
                    CorruptionException corruptionException3 = (CorruptionException) eq3Var2.b;
                    mwc.g(objA);
                    oo9Var = oo9Var6;
                    oo9Var2 = oo9Var5;
                    corruptionException = corruptionException3;
                    oo9Var2.a = objA;
                    mo9Var = new mo9();
                    daVar = new da(oo9Var, this, mo9Var, jf3Var, 2);
                    eq3Var2.b = corruptionException;
                    eq3Var2.c = oo9Var;
                    eq3Var2.d = mo9Var;
                    eq3Var2.X = 6;
                    if (z) {
                        objB = daVar.invoke(eq3Var2);
                    } else {
                        objB = b().b(new fa(daVar, null, 6), eq3Var2);
                    }
                    if (objB != zh3Var) {
                        oo9Var3 = oo9Var;
                        mo9Var2 = mo9Var;
                        Object obj3 = oo9Var3.a;
                        return new ko3(obj3, obj3 != null ? obj3.hashCode() : 0, mo9Var2.a);
                    }
                    return zh3Var;
                case 6:
                    mo9Var2 = (mo9) eq3Var2.d;
                    oo9Var3 = eq3Var2.c;
                    corruptionException2 = (CorruptionException) eq3Var2.b;
                    try {
                        mwc.g(objA);
                        Object obj4 = oo9Var3.a;
                        return new ko3(obj4, obj4 != null ? obj4.hashCode() : 0, mo9Var2.a);
                    } catch (Throwable th3) {
                        th = th3;
                        yqf.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CorruptionException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z, kf3 kf3Var) {
        fq3 fq3Var;
        mo9 mo9Var;
        if (kf3Var instanceof fq3) {
            fq3Var = (fq3) kf3Var;
            int i = fq3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fq3Var.d = i - Integer.MIN_VALUE;
            } else {
                fq3Var = new fq3(this, kf3Var);
            }
        } else {
            fq3Var = new fq3(this, kf3Var);
        }
        Object obj2 = fq3Var.b;
        int i2 = fq3Var.d;
        if (i2 == 0) {
            mwc.g(obj2);
            mo9 mo9Var2 = new mo9();
            gz4 gz4Var = (gz4) this.Z.getValue();
            ut1 ut1Var = new ut1(mo9Var2, this, obj, z, null);
            fq3Var.a = mo9Var2;
            fq3Var.d = 1;
            Object objB = gz4Var.b(ut1Var, fq3Var);
            zh3 zh3Var = zh3.a;
            if (objB == zh3Var) {
                return zh3Var;
            }
            mo9Var = mo9Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mo9Var = fq3Var.a;
            mwc.g(obj2);
        }
        return new Integer(mo9Var.a);
    }
}
