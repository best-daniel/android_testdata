package defpackage;

import com.pickle.client.protocol.account.AccountAuthorizationError;
import io.jsonwebtoken.Claims;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk7 implements v6 {
    public static final jj7 s = new jj7();
    public final hj7 b;
    public final s07 c;
    public final File d;
    public final oz e;
    public final OkHttpClient f;
    public final Function1 g;
    public final ma5 h;
    public final ma5 i;
    public zh1 j;
    public final n78 k;
    public final Object l;
    public final n78 m;
    public mh6 n;
    public boolean o;
    public Double p;
    public List q;
    public long r;

    public bk7(hj7 hj7Var, s07 s07Var, File file, lka lkaVar, oz ozVar, OkHttpClient okHttpClient, zwa zwaVar) {
        s04 s04Var = new s04(file, 1);
        cz4 cz4Var = new cz4(file, 1);
        vn6 vn6Var = new vn6(18);
        lkaVar.getClass();
        okHttpClient.getClass();
        zwaVar.getClass();
        this.b = hj7Var;
        this.c = s07Var;
        this.d = file;
        this.e = ozVar;
        this.f = okHttpClient;
        this.g = s04Var;
        this.h = cz4Var;
        this.i = vn6Var;
        this.k = new n78();
        this.l = new Object();
        this.m = new n78();
        jka jkaVar = lkaVar instanceof jka ? (jka) lkaVar : null;
        this.n = jkaVar != null ? jkaVar.a : null;
        this.o = !lkaVar.equals(kka.a);
        this.q = bn4.a;
    }

    public final Object a(mh6 mh6Var, ht9 ht9Var, double d, kf3 kf3Var) {
        Object objG = wye.g(ef8.b, new nj7(this, mh6Var, jj7.c(d, mh6Var.c), ht9Var, null), kf3Var);
        return objG == zh3.a ? objG : iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, kf3 kf3Var) {
        oj7 oj7Var;
        ew ewVar;
        Object objG;
        Function1 function1;
        if (kf3Var instanceof oj7) {
            oj7Var = (oj7) kf3Var;
            int i = oj7Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj7Var.X = i - Integer.MIN_VALUE;
            } else {
                oj7Var = new oj7(this, kf3Var);
            }
        } else {
            oj7Var = new oj7(this, kf3Var);
        }
        Object objG2 = oj7Var.f;
        zh3 zh3Var = zh3.a;
        int i2 = oj7Var.X;
        int i3 = 1;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG2);
            if (!jj7.d(str)) {
                return null;
            }
            if (!zob.t(str, "loc.", false)) {
                ht9 ht9VarL = l(str);
                if (ht9VarL != null) {
                    return new ij7(str, "", new yz5(ht9VarL, 24));
                }
                throw AccountAuthorizationError.AppKeyUnavailable.a;
            }
            ewVar = this.b.g;
            if (ewVar == null) {
                throw AccountAuthorizationError.AppKeyUnavailable.a;
            }
            oj7Var.a = str;
            oj7Var.b = ewVar;
            oj7Var.X = 1;
            objG = wye.g(ewVar.h, new zv(ewVar, jf3Var, i3), oj7Var);
            if (objG != zh3Var) {
            }
            return zh3Var;
        }
        if (i2 == 1) {
            ew ewVar2 = oj7Var.b;
            String str2 = oj7Var.a;
            mwc.g(objG2);
            ewVar = ewVar2;
            str = str2;
            objG = objG2;
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = oj7Var.e;
            bk7 bk7Var = oj7Var.d;
            function1 = oj7Var.c;
            mwc.g(objG2);
            str = str3;
            this = bk7Var;
        }
        jz jzVar = new jz(13, function1);
        this.getClass();
        return new ij7(str, (String) objG2, jzVar);
        Function1 function2 = (Function1) objG;
        if (function2 == null) {
            throw AccountAuthorizationError.AppKeyUnavailable.a;
        }
        oj7Var.a = null;
        oj7Var.b = null;
        oj7Var.c = function2;
        oj7Var.d = this;
        oj7Var.e = str;
        oj7Var.X = 2;
        objG2 = wye.g(ewVar.h, new cw(ewVar, null), oj7Var);
        if (objG2 != zh3Var) {
            function1 = function2;
            jz jzVar2 = new jz(13, function1);
            this.getClass();
            return new ij7(str, (String) objG2, jzVar2);
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r10 == r6) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r8, defpackage.kf3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.pj7
            if (r0 == 0) goto L13
            r0 = r10
            pj7 r0 = (defpackage.pj7) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            pj7 r0 = new pj7
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            zh3 r6 = defpackage.zh3.a
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.mwc.g(r10)
            return r10
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            return r2
        L34:
            defpackage.mwc.g(r10)
            goto L5f
        L38:
            long r8 = r0.a
            defpackage.mwc.g(r10)
            goto L4c
        L3e:
            defpackage.mwc.g(r10)
            r0.a = r8
            r0.d = r5
            java.lang.Object r10 = r7.i(r0)
            if (r10 != r6) goto L4c
            goto L79
        L4c:
            lj7 r10 = (defpackage.lj7) r10
            mh6 r1 = r10.a
            if (r1 != 0) goto L62
            long r1 = r10.b
            r0.a = r8
            r0.d = r4
            java.io.Serializable r10 = r7.g(r1, r0)
            if (r10 != r6) goto L5f
            goto L79
        L5f:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            throw r10
        L62:
            java.lang.String r1 = r1.c
            boolean r10 = r7.h(r10, r1, r8)
            if (r10 == 0) goto L6f
            java.lang.String r7 = defpackage.jj7.a(r1)
            return r7
        L6f:
            r0.a = r8
            r0.d = r3
            java.lang.Object r7 = r7.k(r2, r8, r0)
            if (r7 != r6) goto L7a
        L79:
            return r6
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.c(long, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r9 == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r8, defpackage.kf3 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.qj7
            if (r0 == 0) goto L13
            r0 = r9
            qj7 r0 = (defpackage.qj7) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            qj7 r0 = new qj7
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            r2 = 3
            r3 = 1
            r4 = 2
            r5 = 0
            zh3 r6 = defpackage.zh3.a
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L38
            if (r1 == r4) goto L34
            if (r1 != r2) goto L2e
            defpackage.mwc.g(r9)
            return r9
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            return r5
        L34:
            defpackage.mwc.g(r9)
            goto L5f
        L38:
            java.lang.String r8 = r0.a
            defpackage.mwc.g(r9)
            goto L4c
        L3e:
            defpackage.mwc.g(r9)
            r0.a = r8
            r0.d = r3
            java.lang.Object r9 = r7.i(r0)
            if (r9 != r6) goto L4c
            goto Lb7
        L4c:
            lj7 r9 = (defpackage.lj7) r9
            mh6 r1 = r9.a
            if (r1 != 0) goto L62
            long r8 = r9.b
            r0.a = r5
            r0.d = r4
            java.io.Serializable r9 = r7.g(r8, r0)
            if (r9 != r6) goto L5f
            goto Lb7
        L5f:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L62:
            java.lang.String r9 = r1.c
            java.lang.String r3 = defpackage.jj7.a(r9)
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto Lab
            r3 = 0
            java.lang.String r4 = "Bearer "
            boolean r3 = defpackage.zob.t(r8, r4, r3)
            if (r3 != 0) goto L79
        L77:
            r3 = r5
            goto L8f
        L79:
            java.lang.String r3 = defpackage.sob.S(r8, r4)
            jp6 r3 = defpackage.jj7.b(r3)
            if (r3 == 0) goto L77
            java.lang.String r4 = "sub"
            jp6 r3 = r3.h(r4)
            if (r3 == 0) goto L77
            java.lang.String r3 = r3.e()
        L8f:
            java.lang.String r1 = r1.a
            boolean r1 = defpackage.rg6.d(r3, r1)
            if (r1 == 0) goto La8
            ht9 r1 = r7.l(r9)
            if (r1 != 0) goto La3
            boolean r1 = defpackage.jj7.d(r9)
            if (r1 != 0) goto Lab
        La3:
            java.lang.String r7 = defpackage.jj7.a(r9)
            return r7
        La8:
            com.pickle.client.protocol.account.AccountAuthorizationError$SessionEnded r7 = com.pickle.client.protocol.account.AccountAuthorizationError.SessionEnded.a
            throw r7
        Lab:
            r0.a = r5
            r0.d = r2
            r1 = 0
            java.lang.Object r7 = r7.k(r8, r1, r0)
            if (r7 != r6) goto Lb8
        Lb7:
            return r6
        Lb8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.d(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, kf3 kf3Var) throws Throwable {
        rj7 rj7Var;
        n78 n78Var;
        l78 l78Var;
        long j2;
        Throwable th;
        l78 l78Var2;
        ut3 ut3Var;
        l78 l78Var3;
        if (kf3Var instanceof rj7) {
            rj7Var = (rj7) kf3Var;
            int i = rj7Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj7Var.e = i - Integer.MIN_VALUE;
            } else {
                rj7Var = new rj7(this, kf3Var);
            }
        } else {
            rj7Var = new rj7(this, kf3Var);
        }
        Object obj = rj7Var.c;
        int i2 = rj7Var.e;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (i2 == 0) {
                    mwc.g(obj);
                    n78Var = this.m;
                    rj7Var.b = n78Var;
                    rj7Var.a = j;
                    rj7Var.e = 1;
                    if (n78Var.f(rj7Var) != zh3Var) {
                    }
                    l78Var = n78Var;
                    return zh3Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l78 l78Var4 = rj7Var.b;
                    try {
                        mwc.g(obj);
                        l78Var3 = l78Var4;
                        ((n78) l78Var3).h(null);
                        return iic.a;
                    } catch (Throwable th2) {
                        th = th2;
                        l78Var2 = l78Var4;
                        ((n78) l78Var2).h(null);
                        throw th;
                    }
                }
                j = rj7Var.a;
                l78 l78Var5 = rj7Var.b;
                mwc.g(obj);
                l78Var = l78Var5;
                sj7 sj7Var = new sj7(this, j2, jf3Var, 0);
                rj7Var.b = l78Var;
                rj7Var.a = j2;
                rj7Var.e = 2;
                if (wye.g(ut3Var, sj7Var, rj7Var) != zh3Var) {
                    l78Var3 = l78Var;
                    ((n78) l78Var3).h(null);
                    return iic.a;
                }
                l78Var = n78Var;
                return zh3Var;
            } catch (Throwable th3) {
                th = th3;
                l78Var2 = l78Var;
                ((n78) l78Var2).h(null);
                throw th;
            }
            fv3 fv3Var = q84.a;
            ut3Var = ut3.c;
        } catch (Throwable th4) {
            th = th4;
        }
        l78Var = n78Var;
        j2 = j;
    }

    public final Object f(Long l, kf3 kf3Var) {
        synchronized (this.l) {
            if (l != null) {
                if (this.r != l.longValue()) {
                    return iic.a;
                }
            }
            long j = this.r + 1;
            this.r = j;
            jf3 jf3Var = null;
            this.n = null;
            this.o = true;
            this.p = null;
            this.q = bn4.a;
            Object objG = wye.g(ef8.b, new ir(this, j, jf3Var, 10), kf3Var);
            return objG == zh3.a ? objG : iic.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable g(long j, kf3 kf3Var) {
        tj7 tj7Var;
        if (kf3Var instanceof tj7) {
            tj7Var = (tj7) kf3Var;
            int i = tj7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tj7Var.c = i - Integer.MIN_VALUE;
            } else {
                tj7Var = new tj7(this, kf3Var);
            }
        } else {
            tj7Var = new tj7(this, kf3Var);
        }
        Object obj = tj7Var.a;
        int i2 = tj7Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            Long l = new Long(j);
            tj7Var.c = 1;
            Object objF = f(l, tj7Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return AccountAuthorizationError.SessionEnded.a;
    }

    public final boolean h(lj7 lj7Var, String str, long j) {
        jp6 jp6VarH;
        Double dC;
        Double d = lj7Var.c;
        if (d == null || d.doubleValue() - ((Number) this.i.invoke()).doubleValue() <= 30.0d) {
            return false;
        }
        if (l(str) == null && jj7.d(str)) {
            return false;
        }
        if (j <= 0) {
            return true;
        }
        jp6 jp6VarB = jj7.b(str);
        return (jp6VarB == null || (jp6VarH = jp6VarB.h(Claims.EXPIRATION)) == null || (dC = jp6VarH.c()) == null || dC.doubleValue() <= ((double) j)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        if (defpackage.wye.g(r8, r2, r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.kf3 r8) throws com.pickle.client.protocol.account.AccountAuthorizationError.AppKeyUnavailable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.uj7
            if (r0 == 0) goto L13
            r0 = r8
            uj7 r0 = (defpackage.uj7) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            uj7 r0 = new uj7
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.a
            zh3 r1 = defpackage.zh3.a
            int r2 = r0.c
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.mwc.g(r8)
            goto L8e
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            return r5
        L31:
            defpackage.mwc.g(r8)
            goto L53
        L35:
            defpackage.mwc.g(r8)
            lj7 r8 = r7.o()
            boolean r2 = r8.d
            if (r2 == 0) goto L41
            return r8
        L41:
            fv3 r8 = defpackage.q84.a
            ut3 r8 = defpackage.ut3.c
            vj7 r2 = new vj7
            r2.<init>(r7, r5, r4)
            r0.c = r4
            java.lang.Object r8 = defpackage.wye.g(r8, r2, r0)
            if (r8 != r1) goto L53
            goto L8d
        L53:
            lka r8 = (defpackage.lka) r8
            kka r2 = defpackage.kka.a
            boolean r2 = defpackage.rg6.d(r8, r2)
            if (r2 != 0) goto L95
            java.lang.Object r2 = r7.l
            monitor-enter(r2)
            boolean r6 = r7.o     // Catch: java.lang.Throwable -> L6b
            if (r6 != 0) goto L78
            boolean r6 = r8 instanceof defpackage.jka     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6d
            jka r8 = (defpackage.jka) r8     // Catch: java.lang.Throwable -> L6b
            goto L6e
        L6b:
            r7 = move-exception
            goto L93
        L6d:
            r8 = r5
        L6e:
            if (r8 == 0) goto L73
            mh6 r8 = r8.a     // Catch: java.lang.Throwable -> L6b
            goto L74
        L73:
            r8 = r5
        L74:
            r7.n = r8     // Catch: java.lang.Throwable -> L6b
            r7.o = r4     // Catch: java.lang.Throwable -> L6b
        L78:
            monitor-exit(r2)
            fv3 r8 = defpackage.q84.a
            yk5 r8 = defpackage.in7.a
            yk5 r8 = r8.f
            vj7 r2 = new vj7
            r4 = 0
            r2.<init>(r7, r5, r4)
            r0.c = r3
            java.lang.Object r8 = defpackage.wye.g(r8, r2, r0)
            if (r8 != r1) goto L8e
        L8d:
            return r1
        L8e:
            lj7 r7 = r7.o()
            return r7
        L93:
            monitor-exit(r2)
            throw r7
        L95:
            com.pickle.client.protocol.account.AccountAuthorizationError$AppKeyUnavailable r7 = com.pickle.client.protocol.account.AccountAuthorizationError.AppKeyUnavailable.a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.i(kf3):java.lang.Object");
    }

    public final boolean j() {
        mh6 mh6Var;
        synchronized (this.l) {
            mh6Var = this.n;
        }
        if (mh6Var == null || rg6.d((String) this.c.b, mh6Var.a)) {
            return false;
        }
        boolean z = ((String) this.c.b) != null;
        this.c.a(mh6Var.a);
        zh1 zh1Var = this.j;
        if (zh1Var != null) {
            Map mapSingletonMap = Collections.singletonMap("had_latch", new o0c(z));
            mapSingletonMap.getClass();
            zh1Var.i("login_latch_reconciled", mapSingletonMap);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object k(String str, long j, kf3 kf3Var) throws Throwable {
        wj7 wj7Var;
        String str2;
        n78 n78Var;
        long j2;
        l78 l78Var;
        l78 l78Var2;
        l78 l78Var3;
        String strA;
        l78 l78Var4;
        if (kf3Var instanceof wj7) {
            wj7Var = (wj7) kf3Var;
            int i = wj7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wj7Var.f = i - Integer.MIN_VALUE;
            } else {
                wj7Var = new wj7(this, kf3Var);
            }
        } else {
            wj7Var = new wj7(this, kf3Var);
        }
        wj7 wj7Var2 = wj7Var;
        Object objG = wj7Var2.d;
        int i2 = wj7Var2.f;
        Object obj = zh3.a;
        try {
            try {
                if (i2 == 0) {
                    mwc.g(objG);
                    str2 = str;
                    wj7Var2.a = str2;
                    n78Var = this.k;
                    wj7Var2.b = n78Var;
                    j2 = j;
                    wj7Var2.c = j2;
                    wj7Var2.f = 1;
                    if (n78Var.f(wj7Var2) != obj) {
                    }
                    l78Var = n78Var;
                    return obj;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        l78 l78Var5 = wj7Var2.b;
                        mwc.g(objG);
                        throw ((Throwable) objG);
                    }
                    if (i2 != 3) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l78 l78Var6 = wj7Var2.b;
                    mwc.g(objG);
                    l78Var3 = l78Var6;
                    strA = (String) objG;
                    l78Var4 = l78Var3;
                    ((n78) l78Var4).h(null);
                    return strA;
                }
                long j3 = wj7Var2.c;
                l78 l78Var7 = wj7Var2.b;
                String str3 = wj7Var2.a;
                mwc.g(objG);
                str2 = str3;
                j2 = j3;
                l78Var = l78Var7;
                lj7 lj7VarO = o();
                long j4 = lj7VarO.b;
                mh6 mh6Var = lj7VarO.a;
                if (mh6Var != null) {
                    String str4 = mh6Var.c;
                    if (jj7.a(str4).equals(str2) || !h(lj7VarO, str4, j2)) {
                        ef8 ef8Var = ef8.b;
                        xj7 xj7Var = new xj7(this, mh6Var, j4, null);
                        wj7Var2.a = null;
                        wj7Var2.b = l78Var2;
                        wj7Var2.c = j2;
                        wj7Var2.f = 3;
                        objG = wye.g(ef8Var, xj7Var, wj7Var2);
                        if (objG != obj) {
                            l78Var3 = l78Var2;
                            strA = (String) objG;
                            l78Var4 = l78Var3;
                        }
                    } else {
                        strA = jj7.a(str4);
                        l78Var4 = l78Var2;
                    }
                    ((n78) l78Var4).h(null);
                    return strA;
                }
                wj7Var2.a = null;
                wj7Var2.b = l78Var2;
                wj7Var2.c = j2;
                wj7Var2.f = 2;
                objG = g(j4, wj7Var2);
                if (objG != obj) {
                    throw ((Throwable) objG);
                }
                l78Var = n78Var;
                return obj;
            } catch (Throwable th) {
                th = th;
                ((n78) l78Var2).h(null);
                throw th;
            }
            l78Var = n78Var;
            l78Var2 = l78Var;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final ht9 l(String str) {
        Object objPrevious;
        ht9 ht9Var;
        Double d;
        double dDoubleValue = ((Number) this.i.invoke()).doubleValue();
        synchronized (this.l) {
            try {
                List list = this.q;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    kj7 kj7Var = (kj7) objPrevious;
                    if (rg6.d(kj7Var.a, str) && ((d = kj7Var.c) == null || d.doubleValue() > dDoubleValue)) {
                        break;
                        break;
                    }
                }
                kj7 kj7Var2 = (kj7) objPrevious;
                ht9Var = kj7Var2 != null ? kj7Var2.b : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ht9Var;
    }

    public final void m(wy wyVar) {
        this.c.c = wyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (defpackage.wye.g(r7, r3, r0) == r5) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.kf3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.yj7
            if (r0 == 0) goto L13
            r0 = r7
            yj7 r0 = (defpackage.yj7) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            yj7 r0 = new yj7
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mwc.g(r7)
            goto L64
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r4
        L31:
            java.lang.String r1 = r0.a
            defpackage.mwc.g(r7)
            goto L52
        L37:
            defpackage.mwc.g(r7)
            lj7 r7 = r6.o()
            mh6 r7 = r7.a
            if (r7 == 0) goto L46
            java.lang.String r7 = r7.b
            r1 = r7
            goto L47
        L46:
            r1 = r4
        L47:
            r0.a = r1
            r0.d = r3
            java.lang.Object r7 = r6.f(r4, r0)
            if (r7 != r5) goto L52
            goto L63
        L52:
            ef8 r7 = defpackage.ef8.b
            zj7 r3 = new zj7
            r3.<init>(r1, r6, r4)
            r0.a = r4
            r0.d = r2
            java.lang.Object r6 = defpackage.wye.g(r7, r3, r0)
            if (r6 != r5) goto L64
        L63:
            return r5
        L64:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.n(kf3):java.lang.Object");
    }

    public final lj7 o() {
        lj7 lj7Var;
        synchronized (this.l) {
            lj7Var = new lj7(this.n, this.r, this.p, this.o);
        }
        return lj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object p(mh6 mh6Var, long j, kf3 kf3Var) throws Throwable {
        ak7 ak7Var;
        l78 l78Var;
        long j2;
        mh6 mh6Var2;
        l78 l78Var2;
        if (kf3Var instanceof ak7) {
            ak7Var = (ak7) kf3Var;
            int i = ak7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ak7Var.f = i - Integer.MIN_VALUE;
            } else {
                ak7Var = new ak7(this, kf3Var);
            }
        } else {
            ak7Var = new ak7(this, kf3Var);
        }
        ak7 ak7Var2 = ak7Var;
        Object objG = ak7Var2.d;
        int i2 = ak7Var2.f;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                ak7Var2.a = mh6Var;
                n78 n78Var = this.m;
                ak7Var2.b = n78Var;
                ak7Var2.c = j;
                ak7Var2.f = 1;
                if (n78Var.f(ak7Var2) != zh3Var) {
                    l78Var = n78Var;
                    j2 = j;
                    mh6Var2 = mh6Var;
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l78Var2 = ak7Var2.b;
                try {
                    mwc.g(objG);
                    Boolean bool = (Boolean) objG;
                    bool.getClass();
                    ((n78) l78Var2).h(null);
                    return bool;
                } catch (Throwable th) {
                    th = th;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            }
            j2 = ak7Var2.c;
            l78 l78Var3 = ak7Var2.b;
            mh6 mh6Var3 = ak7Var2.a;
            mwc.g(objG);
            l78Var = l78Var3;
            mh6Var2 = mh6Var3;
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            mj7 mj7Var = new mj7(this, j2, mh6Var2, null, 1);
            ak7Var2.a = null;
            ak7Var2.b = l78Var;
            ak7Var2.c = j2;
            ak7Var2.f = 2;
            objG = wye.g(ut3Var, mj7Var, ak7Var2);
            if (objG != zh3Var) {
                l78Var2 = l78Var;
                Boolean bool2 = (Boolean) objG;
                bool2.getClass();
                ((n78) l78Var2).h(null);
                return bool2;
            }
            return zh3Var;
        } catch (Throwable th2) {
            th = th2;
            l78Var2 = l78Var;
            ((n78) l78Var2).h(null);
            throw th;
        }
    }

    public final void q(mh6 mh6Var) throws Exception {
        byte[] bArr = (byte[]) this.g.invoke(zob.j(ym6.d.d(mh6.Companion.serializer(), mh6Var)));
        File file = this.d;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(file.getParentFile(), ksb.p(file.getName(), ".tmp"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("sealed file rename failed");
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fcf.e(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            file2.delete();
            throw e;
        }
    }
}
