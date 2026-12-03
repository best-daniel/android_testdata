package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eq2 {
    public static final List D;
    public static final List E;
    public int A;
    public ekb B;
    public int C;
    public final tb2 a;
    public final String b;
    public final zh1 c;
    public final xh3 d;
    public jq2 e;
    public int f;
    public boolean g;
    public boolean h;
    public uub i;
    public r92 j;
    public s92 k;
    public b1 l;
    public r92 m;
    public s92 n;
    public final d6 o;
    public final vo2 p;
    public Double q;
    public dm6 r;
    public boolean s;
    public boolean t;
    public tp2 u;
    public ekb v;
    public ekb w;
    public int x;
    public int y;
    public dm6 z;

    static {
        Double dValueOf = Double.valueOf(1.0d);
        D = kv2.n(dValueOf, Double.valueOf(3.0d), Double.valueOf(10.0d));
        E = kv2.n(dValueOf, Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    }

    public eq2(tb2 tb2Var, String str, zh1 zh1Var, xh3 xh3Var) {
        tb2Var.getClass();
        str.getClass();
        zh1Var.getClass();
        this.a = tb2Var;
        this.b = str;
        this.c = zh1Var;
        this.d = xh3Var;
        this.o = new d6(2, null, 7);
        this.p = new vo2(5);
    }

    public final void a() {
        int i = this.y;
        List list = E;
        double dC = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list.get(Math.min(i, list.size() - 1))).doubleValue();
        this.y++;
        p(up2.RETRY, dC);
    }

    public final void b() {
        int i = this.x;
        List list = D;
        if (i >= list.size()) {
            return;
        }
        double dC = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list.get(this.x)).doubleValue();
        this.x++;
        p(up2.PROVISIONAL, dC);
    }

    public final void c(z22 z22Var) {
        z22Var.getClass();
        if (this.e == z22Var) {
            return;
        }
        this.e = z22Var;
        this.g = false;
        this.x = 0;
        this.y = 0;
        k(up2.ATTACH);
    }

    public final void d() {
        jq2 jq2Var = this.e;
        if (jq2Var == null || this.t || this.z != null) {
            return;
        }
        oo9 oo9Var = new oo9();
        ekb ekbVarE = wye.e(this.d, null, bi3.b, new fd1(this, jq2Var, oo9Var, (jf3) null, 3), 1);
        oo9Var.a = ekbVarE;
        this.z = ekbVarE;
        ekbVarE.start();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x019c  */
    /* JADX WARN: Code duplicated, block: B:78:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019e, code lost:
    
        if (defpackage.iic.a == r5) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0047, code lost:
    
        if (r2 != r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.jq2 r22, defpackage.n92 r23, defpackage.kf3 r24) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq2.e(jq2, n92, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0154  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0195  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:137:0x0164 A[EXC_TOP_SPLITTER, PHI: r1 r11 r12
      0x0164: PHI (r1v7 int) = (r1v19 int), (r1v27 int) binds: [B:106:0x0161, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r11v7 int) = (r11v8 int), (r11v21 int) binds: [B:106:0x0161, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r12v21 n92) = (r12v27 n92), (r12v58 n92) binds: [B:106:0x0161, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6 A[PHI: r11
      0x00c6: PHI (r11v12 int) = (r11v3 int), (r11v13 int), (r11v13 int), (r11v13 int) binds: [B:59:0x00c2, B:124:0x019d, B:127:0x01a5, B:129:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb A[Catch: all -> 0x0059, PHI: r11 r12
      0x00eb: PHI (r11v11 int) = (r11v12 int), (r11v18 int) binds: [B:66:0x00e7, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r12v37 java.lang.Object) = (r12v44 java.lang.Object), (r12v1 java.lang.Object) binds: [B:66:0x00e7, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0059, blocks: (B:65:0x00d4, B:68:0x00eb, B:24:0x0054), top: B:135:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109 A[Catch: all -> 0x004f, TRY_ENTER, TryCatch #4 {all -> 0x004f, blocks: (B:78:0x0109, B:81:0x0117, B:19:0x004a), top: B:139:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x0117 A[Catch: all -> 0x004f, PHI: r11 r12
      0x0117: PHI (r11v9 int) = (r11v10 int), (r11v19 int) binds: [B:79:0x0114, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r12v29 java.lang.Object) = (r12v35 java.lang.Object), (r12v1 java.lang.Object) binds: [B:79:0x0114, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x004f, blocks: (B:78:0x0109, B:81:0x0117, B:19:0x004a), top: B:139:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0174 -> B:112:0x0177). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(int r11, defpackage.kf3 r12) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq2.f(int, kf3):java.lang.Object");
    }

    public final void g(t42 t42Var) {
        t42Var.getClass();
        String str = t42Var.a;
        Integer num = t42Var.c;
        rp2 rp2Var = t42Var.d;
        if (num == null || rp2Var == null) {
            if (num == null) {
                if (str.equals("call") || str.equals("agent_request") || str.equals("agent_request_state")) {
                    o(up2.HINT);
                    return;
                }
                return;
            }
            return;
        }
        Integer num2 = t42Var.e;
        boolean z = false;
        if (num2 != null && num2.intValue() <= Math.max(this.f, this.A)) {
            z = true;
        }
        boolean z2 = z;
        if (z2 && num.intValue() > this.A) {
            this.A = num.intValue();
        }
        this.B = wye.e(this.d, null, null, new xp2(this.B, z2, this, num, rp2Var, null), 3);
        String str2 = t42Var.b;
        if ((str.equals("call") || str.equals("agent_request") || rg6.d(str2, "chat") || str.equals("reaction") || str.equals("agent_request_state")) && num.intValue() > this.f && !z2) {
            o(up2.LIVE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(kf3 kf3Var) {
        yp2 yp2Var;
        Object ev9Var;
        if (kf3Var instanceof yp2) {
            yp2Var = (yp2) kf3Var;
            int i = yp2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yp2Var.c = i - Integer.MIN_VALUE;
            } else {
                yp2Var = new yp2(this, kf3Var);
            }
        } else {
            yp2Var = new yp2(this, kf3Var);
        }
        Object objG = yp2Var.a;
        int i2 = yp2Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                tb2 tb2Var = this.a;
                String str = this.b;
                yp2Var.c = 1;
                objG = tb2Var.G(str, yp2Var);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objG);
            }
            ev9Var = (n92) objG;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        xze.o(yp2Var.getContext());
        n92 n92Var = (n92) (ev9Var instanceof ev9 ? null : ev9Var);
        iic iicVar = iic.a;
        if (n92Var == null) {
            return iicVar;
        }
        int i3 = n92Var.c;
        this.f = i3;
        this.A = Math.max(this.A, i3);
        return iicVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        if (r7 == r5) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.kf3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.zp2
            if (r0 == 0) goto L13
            r0 = r7
            zp2 r0 = (defpackage.zp2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            zp2 r0 = new zp2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mwc.g(r7)
            return r7
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L31:
            defpackage.mwc.g(r7)
            goto L67
        L35:
            defpackage.mwc.g(r7)
            r6.t = r4
            ekb r7 = r6.v
            if (r7 == 0) goto L41
            r7.cancel(r2)
        L41:
            r6.v = r2
            ekb r7 = r6.w
            if (r7 == 0) goto L4a
            r7.cancel(r2)
        L4a:
            r6.w = r2
            dm6 r7 = r6.r
            if (r7 == 0) goto L53
            r7.cancel(r2)
        L53:
            dm6 r7 = r6.z
            if (r7 == 0) goto L5a
            r7.cancel(r2)
        L5a:
            dm6 r7 = r6.r
            if (r7 == 0) goto L69
            r0.c = r4
            java.lang.Object r7 = r7.join(r0)
            if (r7 != r5) goto L67
            goto L75
        L67:
            iic r7 = (defpackage.iic) r7
        L69:
            dm6 r6 = r6.z
            if (r6 == 0) goto L77
            r0.c = r3
            java.lang.Object r6 = r6.join(r0)
            if (r6 != r5) goto L76
        L75:
            return r5
        L76:
            return r6
        L77:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq2.i(kf3):java.lang.Object");
    }

    public final void j(tp2 tp2Var) {
        tp2 tp2Var2;
        if (this.e == null || this.t) {
            return;
        }
        if (this.r != null) {
            if (tp2Var.b == null || (tp2Var2 = this.u) == null || tp2Var2.b != null) {
                this.u = tp2Var;
                return;
            }
            return;
        }
        oo9 oo9Var = new oo9();
        ekb ekbVarE = wye.e(this.d, null, bi3.b, new fs1(this, tp2Var, oo9Var, (jf3) null, 20), 1);
        oo9Var.a = ekbVarE;
        this.r = ekbVarE;
        ekbVarE.start();
    }

    public final void k(up2 up2Var) {
        up2Var.getClass();
        j(new tp2(up2Var, null));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ce A[PHI: r9
      0x00ce: PHI (r9v2 java.lang.Object) = (r9v1 java.lang.Object), (r9v0 java.lang.Object), (r9v0 java.lang.Object), (r9v0 java.lang.Object) binds: [B:44:0x00c9, B:42:0x00c6, B:36:0x009d, B:18:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(jq2 jq2Var, String str, kf3 kf3Var) {
        aq2 aq2Var;
        Object obj;
        String str2;
        eq2 eq2Var;
        if (kf3Var instanceof aq2) {
            aq2Var = (aq2) kf3Var;
            int i = aq2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aq2Var.e = i - Integer.MIN_VALUE;
            } else {
                aq2Var = new aq2(this, kf3Var);
            }
        } else {
            aq2Var = new aq2(this, kf3Var);
        }
        Object objG = aq2Var.c;
        int i2 = aq2Var.e;
        String str3 = this.b;
        Object ev9Var = iic.a;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                this.q = null;
                this.f = 0;
                this.A = 0;
                aq2Var.a = str;
                aq2Var.b = this;
                aq2Var.e = 1;
                Object objG2 = ((z22) jq2Var).g(str3, aq2Var);
                if (objG2 != zh3Var) {
                    str2 = str;
                    objG = objG2;
                    eq2Var = this;
                }
                return zh3Var;
            }
            if (i2 == 1) {
                eq2Var = (eq2) aq2Var.b;
                str2 = aq2Var.a;
                mwc.g(objG);
            } else {
                if (i2 == 2 || i2 == 3) {
                    mwc.g(objG);
                    xze.o(aq2Var.getContext());
                    aq2Var.a = null;
                    aq2Var.b = ev9Var;
                    aq2Var.e = 4;
                    objG = this.a.G(str3, aq2Var);
                    if (objG != zh3Var) {
                        obj = ev9Var;
                    }
                    return zh3Var;
                }
                if (i2 != 4) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = aq2Var.b;
                mwc.g(objG);
            }
            n92 n92Var = (n92) objG;
            int i3 = n92Var != null ? n92Var.c : 0;
            this.f = i3;
            this.A = i3;
            mwc.g(obj);
            return n92Var;
            uo2 uo2Var = (uo2) objG;
            if (rg6.d(str2, "rewind")) {
                tb2 tb2Var = eq2Var.a;
                String str4 = eq2Var.b;
                aq2Var.a = null;
                aq2Var.b = null;
                aq2Var.e = 2;
                tb2Var.getClass();
                Object objR = tb2Var.R(new ia2(tb2Var, str4, uo2Var, 1), aq2Var);
                if (objR != zh3Var) {
                    objR = ev9Var;
                }
                if (objR != zh3Var) {
                    xze.o(aq2Var.getContext());
                    aq2Var.a = null;
                    aq2Var.b = ev9Var;
                    aq2Var.e = 4;
                    objG = this.a.G(str3, aq2Var);
                    if (objG != zh3Var) {
                        obj = ev9Var;
                        n92 n92Var2 = (n92) objG;
                        if (n92Var2 != null) {
                        }
                        this.f = i3;
                        this.A = i3;
                        mwc.g(obj);
                        return n92Var2;
                    }
                }
            } else {
                tb2 tb2Var2 = eq2Var.a;
                String str5 = eq2Var.b;
                boolean zD = rg6.d(str2, "log_epoch");
                aq2Var.a = null;
                aq2Var.b = null;
                aq2Var.e = 3;
                tb2Var2.getClass();
                Object objR2 = tb2Var2.R(new tp(tb2Var2, str5, uo2Var, zD, 2), aq2Var);
                if (objR2 != zh3Var) {
                    objR2 = ev9Var;
                }
                if (objR2 != zh3Var) {
                    xze.o(aq2Var.getContext());
                    aq2Var.a = null;
                    aq2Var.b = ev9Var;
                    aq2Var.e = 4;
                    objG = this.a.G(str3, aq2Var);
                    if (objG != zh3Var) {
                        obj = ev9Var;
                        n92 n92Var3 = (n92) objG;
                        if (n92Var3 != null) {
                        }
                        this.f = i3;
                        this.A = i3;
                        mwc.g(obj);
                        return n92Var3;
                    }
                }
            }
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(kf3 kf3Var) {
        bq2 bq2Var;
        if (kf3Var instanceof bq2) {
            bq2Var = (bq2) kf3Var;
            int i = bq2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bq2Var.c = i - Integer.MIN_VALUE;
            } else {
                bq2Var = new bq2(this, kf3Var);
            }
        } else {
            bq2Var = new bq2(this, kf3Var);
        }
        Object objQ = bq2Var.a;
        int i2 = bq2Var.c;
        if (i2 == 0) {
            mwc.g(objQ);
            this.C++;
            bq2Var.c = 1;
            objQ = q(up2.ROOM_ENTERED, bq2Var);
            Object obj = zh3.a;
            if (objQ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objQ);
        }
        return Boolean.valueOf(((Boolean) objQ).booleanValue() && this.C == 0);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0133: MOVE (r9 I:??[long, double]) = (r14 I:??[long, double]) (LINE:308), block:B:44:0x012f */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x013f: MOVE (r9 I:??[long, double]) = (r14 I:??[long, double]) (LINE:320), block:B:46:0x013b */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00c3: MOVE (r16 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:196), block:B:29:0x00c1 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00cf: MOVE (r16 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:208), block:B:33:0x00cd */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00da: MOVE (r16 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:219), block:B:36:0x00d8 */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16861. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final java.lang.Object n(defpackage.tp2 r24, defpackage.kf3 r25) {
        /*
            Method dump skipped, instruction units count: 1686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq2.n(tp2, kf3):java.lang.Object");
    }

    public final void o(up2 up2Var) {
        if (this.e == null || this.t || this.v != null) {
            return;
        }
        jf3 jf3Var = null;
        this.v = wye.e(this.d, null, null, new fs1((Object) this, jf3Var, false, (Object) up2Var, 21), 3);
    }

    public final void p(up2 up2Var, double d) {
        if (this.e == null || this.t) {
            return;
        }
        ekb ekbVar = this.w;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.w = wye.e(this.d, null, null, new ob0(this, d, up2Var, (jf3) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(up2 up2Var, kf3 kf3Var) {
        dq2 dq2Var;
        Object objJoin;
        zh3 zh3Var;
        if (kf3Var instanceof dq2) {
            dq2Var = (dq2) kf3Var;
            int i = dq2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dq2Var.c = i - Integer.MIN_VALUE;
            } else {
                dq2Var = new dq2(this, kf3Var);
            }
        } else {
            dq2Var = new dq2(this, kf3Var);
        }
        Object obj = dq2Var.a;
        int i2 = dq2Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            if (this.e == null || this.t) {
                return Boolean.FALSE;
            }
            k(up2Var);
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        do {
            dm6 dm6Var = this.r;
            if (dm6Var == null) {
                return Boolean.valueOf(this.s);
            }
            dq2Var.c = 1;
            objJoin = dm6Var.join(dq2Var);
            zh3Var = zh3.a;
        } while (objJoin != zh3Var);
        return zh3Var;
    }
}
