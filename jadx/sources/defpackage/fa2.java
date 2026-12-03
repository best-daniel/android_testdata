package defpackage;

import android.app.Application;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa2 {
    public static final List O;
    public static final List P;
    public ekb A;
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ekb F;
    public int G;
    public ekb H;
    public boolean I;
    public ekb J;
    public final y65 K;
    public final d6 L;
    public v92 M;
    public final y72 N;
    public final zh1 a;
    public final uf5 b;
    public final xh3 c;
    public tb2 d;
    public String e;
    public final clb f;
    public final am9 g;
    public yl1 h;
    public z63 i;
    public xy j;
    public yy k;
    public yy l;
    public xy m;
    public y53 n;
    public yy o;
    public dz p;
    public sb0 q;
    public boolean r;
    public z22 s;
    public j32 t;
    public boolean u;
    public final HashSet v;
    public final HashMap w;
    public final HashMap x;
    public final uub y;
    public Integer z;

    static {
        Double dValueOf = Double.valueOf(1.0d);
        Double dValueOf2 = Double.valueOf(2.0d);
        Double dValueOf3 = Double.valueOf(4.0d);
        Double dValueOf4 = Double.valueOf(8.0d);
        Double dValueOf5 = Double.valueOf(15.0d);
        Double dValueOf6 = Double.valueOf(30.0d);
        O = kv2.n(dValueOf, dValueOf2, dValueOf3, dValueOf4, dValueOf5, dValueOf6);
        P = kv2.n(dValueOf, dValueOf2, dValueOf3, dValueOf4, dValueOf5, dValueOf6);
    }

    public fa2(zh1 zh1Var, uf5 uf5Var, cf3 cf3Var) {
        zh1Var.getClass();
        cf3Var.getClass();
        this.a = zh1Var;
        this.b = uf5Var;
        this.c = cf3Var;
        clb clbVarA = anf.a(null);
        this.f = clbVarA;
        this.g = qj1.c(clbVarA);
        this.r = true;
        this.v = new HashSet();
        this.w = new HashMap();
        this.x = new HashMap();
        this.y = new uub();
        this.K = new y65(P);
        this.L = new d6(2, null, 5);
        this.N = new y72(3);
    }

    public static void b(fa2 fa2Var, z22 z22Var, j32 j32Var) {
        fa2Var.s = z22Var;
        fa2Var.t = j32Var;
        for (Map.Entry entry : fa2Var.w.entrySet()) {
            String str = (String) entry.getKey();
            ((eq2) entry.getValue()).c(z22Var);
            fa2Var.a(str);
        }
        fa2Var.u(false, false);
    }

    public final void a(String str) {
        z22 z22Var;
        j32 j32Var;
        lo2 lo2Var;
        eq2 eq2Var = (eq2) this.w.get(str);
        if (eq2Var == null || !eq2Var.g || this.u || (z22Var = this.s) == null || (j32Var = this.t) == null || (lo2Var = (lo2) this.x.get(str)) == null) {
            return;
        }
        lo2Var.e = j32Var;
        lo2Var.f = z22Var;
        lo2Var.g = true;
        lo2Var.l(false);
        lo2Var.g();
        lo2Var.f();
    }

    public final void c(tb2 tb2Var) {
        sb0 sb0Var = this.q;
        if (sb0Var == null) {
            return;
        }
        sb0Var.k = tb2Var;
        sb0Var.l = new az(this, 1);
        if (tb2Var == null) {
            return;
        }
        sb0Var.k();
        xh3 xh3Var = sb0Var.a;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, in7.a, null, new r1(sb0Var, tb2Var, null, 12), 2);
    }

    public final void d() {
        this.B++;
        this.C = false;
        this.E = false;
        ekb ekbVar = this.A;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.A = null;
        ekb ekbVar2 = this.F;
        if (ekbVar2 != null) {
            ekbVar2.cancel(null);
        }
        this.F = null;
        this.G = 0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0126 A[PHI: r2 r12 r13
      0x0126: PHI (r2v11 tb2) = (r2v10 tb2), (r2v12 tb2), (r2v12 tb2) binds: [B:69:0x0124, B:75:0x0143, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x0126: PHI (r12v10 boolean) = (r12v9 boolean), (r12v11 boolean), (r12v11 boolean) binds: [B:69:0x0124, B:75:0x0143, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x0126: PHI (r13v10 java.util.Iterator) = (r13v9 java.util.Iterator), (r13v11 java.util.Iterator), (r13v11 java.util.Iterator) binds: [B:69:0x0124, B:75:0x0143, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013a, code lost:
    
        if (r14 == r1) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [fa2] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0124 -> B:70:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x013a -> B:74:0x013d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.tb2 r11, java.lang.String r12, boolean r13, defpackage.kf3 r14) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa2.e(tb2, java.lang.String, boolean, kf3):java.lang.Object");
    }

    public final void f() {
        yl1 yl1Var;
        this.v.clear();
        d();
        ekb ekbVar = this.H;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.H = null;
        ekb ekbVar2 = this.J;
        if (ekbVar2 != null) {
            ekbVar2.cancel(null);
        }
        this.J = null;
        this.I = false;
        this.K.a = 0;
        Set setKeySet = this.w.keySet();
        setKeySet.getClass();
        for (Object obj : jv2.v0(setKeySet)) {
            obj.getClass();
            p((String) obj);
        }
        if (this.d != null && (yl1Var = this.h) != null) {
            yl1Var.invoke(null, null);
        }
        sb0 sb0Var = this.q;
        if (sb0Var != null) {
            sb0Var.k = null;
        }
        tb2 tb2Var = this.d;
        if (tb2Var != null && !tb2Var.h) {
            tb2Var.h = true;
            for (gh8 gh8Var : jv2.v0(tb2Var.f)) {
                gh8Var.c.j(null);
                ekb ekbVar3 = gh8Var.d;
                if (ekbVar3 != null) {
                    ekbVar3.cancel(null);
                }
                gh8Var.b.invoke(gh8Var);
            }
            tb2Var.f.clear();
            qkf.c(tb2Var.e, null);
            tb2Var.a.b();
            tb2Var.c.close();
        }
        this.d = null;
        this.e = null;
        this.z = null;
    }

    public final void g(String str) {
        str.getClass();
        tb2 tb2Var = this.d;
        if (tb2Var != null && this.w.get(str) == null) {
            k(tb2Var, str);
        }
    }

    public final boolean h() {
        return (this.u && this.v.isEmpty()) ? false : true;
    }

    public final String i() {
        return (String) this.f.getValue();
    }

    public final void j(String str, hg8 hg8Var) {
        if (g7f.j(str)) {
            int iOrdinal = hg8Var.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                if (iOrdinal == 2) {
                    o();
                    return;
                } else {
                    if (iOrdinal == 3) {
                        return;
                    }
                    x21.d();
                    return;
                }
            }
            if (this.H != null) {
                o();
                return;
            }
            tb2 tb2Var = this.d;
            if (tb2Var == null) {
                return;
            }
            wye.e(this.c, null, null, new fs1(tb2Var, str, this, (jf3) null, 6), 3);
        }
    }

    public final void k(tb2 tb2Var, String str) {
        zh1 zh1Var = this.a;
        xh3 xh3Var = this.c;
        eq2 eq2Var = new eq2(tb2Var, str, zh1Var, xh3Var);
        lo2 lo2Var = new lo2(tb2Var, str, zh1Var, xh3Var);
        eq2Var.i = this.y;
        int i = 0;
        eq2Var.j = new r92(this, str, i);
        eq2Var.k = new s92(lo2Var, i);
        int i2 = 1;
        eq2Var.n = new s92(lo2Var, i2);
        lo2Var.i = new t92(this, str, i);
        lo2Var.l = new r92(this, str, i2);
        lo2Var.j = new t92(this, str, i2);
        int i3 = 2;
        lo2Var.k = new t92(this, str, i3);
        eq2Var.m = new r92(this, str, i3);
        this.w.put(str, eq2Var);
        this.x.put(str, lo2Var);
        wye.e(xh3Var, null, null, new fs1(eq2Var, this, str, (jf3) null, 10), 3);
    }

    public final void l(String str) {
        u92 u92Var;
        u92 u92Var2;
        Object ev9Var;
        f();
        this.e = str;
        w10 w10Var = (w10) this.b.a;
        String strH = w10Var.e1;
        Application application = w10Var.a;
        if (strH == null) {
            strH = w10Var.h();
        }
        if (strH == null) {
            fv3 fv3Var = q84.a;
            yk5 yk5Var = in7.a;
            yk5Var.getClass();
            zp zpVar = new zp(":memory:", false);
            xub xubVar = p92.a;
            p92.a((vlb) zpVar.c);
            u92Var2 = new u92(new tb2(zpVar, false, yk5Var), "memory_fallback", "no_account");
        } else {
            File filesDir = application.getFilesDir();
            filesDir.getClass();
            xub xubVar2 = p92.a;
            File fileM = sz4.m(sz4.m(sz4.m(sz4.m(filesDir, "accounts"), strH), "ChatMirror"), str);
            sb0 sb0Var = w10Var.x0;
            File filesDir2 = application.getFilesDir();
            filesDir2.getClass();
            File file = new File(sz4.m(sz4.m(filesDir2, "accounts"), strH), "attachment-outbox");
            sb0Var.getClass();
            if (!file.equals(sb0Var.b)) {
                sb0Var.b = file;
                file.mkdirs();
            }
            try {
                fv3 fv3Var2 = q84.a;
                za2 za2VarC = g8f.c(fileM, in7.a);
                u92Var = new u92(za2VarC.a, za2VarC.b ? "discarded" : "opened", null);
            } catch (Throwable th) {
                fv3 fv3Var3 = q84.a;
                yk5 yk5Var2 = in7.a;
                yk5Var2.getClass();
                zp zpVar2 = new zp(":memory:", false);
                xub xubVar3 = p92.a;
                p92.a((vlb) zpVar2.c);
                u92Var = new u92(new tb2(zpVar2, false, yk5Var2), "memory_fallback", sob.f0(120, th.toString()));
            }
            u92Var2 = u92Var;
        }
        HashMap map = new HashMap();
        map.put("outcome", new r0c(u92Var2.b));
        String str2 = u92Var2.c;
        if (str2 != null) {
            map.put("reason", new r0c(sob.f0(120, str2)));
        }
        this.a.i("chat_mirror_open", map);
        tb2 tb2Var = u92Var2.a;
        this.d = tb2Var;
        try {
            ev9Var = (List) tb2Var.x(new i62(12));
        } catch (Throwable th2) {
            ev9Var = new ev9(th2);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = bn4.a;
        }
        Iterator it = ((List) ev9Var).iterator();
        while (it.hasNext()) {
            k(tb2Var, (String) it.next());
        }
        c(tb2Var);
        yl1 yl1Var = this.h;
        if (yl1Var != null) {
            yl1Var.invoke(tb2Var, this.e);
        }
        wye.e(this.c, null, null, new fs1((Object) this, (jf3) null, false, (Object) tb2Var, 9), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object m(kf3 kf3Var) {
        aa2 aa2Var;
        Iterator it;
        iic iicVar = iic.a;
        if (kf3Var instanceof aa2) {
            aa2Var = (aa2) kf3Var;
            int i = aa2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aa2Var.d = i - Integer.MIN_VALUE;
            } else {
                aa2Var = new aa2(this, kf3Var);
            }
        } else {
            aa2Var = new aa2(this, kf3Var);
        }
        Object obj = aa2Var.b;
        zh3 zh3Var = zh3.a;
        int i2 = aa2Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            if (!h()) {
                d();
                tb2 tb2Var = this.d;
                if (tb2Var != null) {
                    tb2Var.g = true;
                }
                Collection collectionValues = this.w.values();
                collectionValues.getClass();
                it = jv2.v0(collectionValues).iterator();
            }
            return iicVar;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = aa2Var.a;
        mwc.g(obj);
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            eq2 eq2Var = (eq2) next;
            if (h()) {
                break;
            }
            aa2Var.a = it;
            aa2Var.d = 1;
            if (eq2Var.i(aa2Var) == zh3Var) {
                return zh3Var;
            }
        }
        return iicVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:36|94|37|(4:40|28|41|(1:43)(3:44|45|(1:48)))|47) */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0134, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f1 -> B:87:0x00fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x013c -> B:32:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0177 -> B:32:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x017b -> B:32:0x007b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.tb2 r23, defpackage.jq2 r24, defpackage.kf3 r25) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa2.n(tb2, jq2, kf3):java.lang.Object");
    }

    public final void o() {
        z22 z22Var;
        tb2 tb2Var = this.d;
        if (tb2Var == null || (z22Var = this.s) == null || !h()) {
            return;
        }
        ekb ekbVar = this.J;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.J = null;
        this.I = true;
        if (this.H != null) {
            return;
        }
        ekb ekbVarE = wye.e(this.c, null, bi3.b, new fs1(this, tb2Var, z22Var, jf3Var, 11), 1);
        this.H = ekbVarE;
        ekbVarE.start();
    }

    public final void p(String str) {
        HashMap map = this.w;
        eq2 eq2Var = (eq2) map.get(str);
        if (eq2Var != null) {
            eq2Var.e = null;
            eq2Var.g = false;
            ekb ekbVar = eq2Var.v;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            eq2Var.v = null;
            ekb ekbVar2 = eq2Var.w;
            if (ekbVar2 != null) {
                ekbVar2.cancel(null);
            }
            eq2Var.w = null;
            dm6 dm6Var = eq2Var.r;
            if (dm6Var != null) {
                dm6Var.cancel(null);
            }
            dm6 dm6Var2 = eq2Var.z;
            if (dm6Var2 != null) {
                dm6Var2.cancel(null);
            }
        }
        map.remove(str);
        HashMap map2 = this.x;
        lo2 lo2Var = (lo2) map2.get(str);
        if (lo2Var != null) {
            lo2Var.a();
        }
        map2.remove(str);
    }

    public final String q(String str) {
        if (str.equals(i())) {
            return "character";
        }
        tb2 tb2Var = this.d;
        if (tb2Var != null) {
            return (String) tb2Var.x(new ja2(tb2Var, str, 4));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3 A[Catch: Exception -> 0x01d7, CancellationException -> 0x02a6, TryCatch #5 {Exception -> 0x01d7, blocks: (B:98:0x01cd, B:100:0x01d3, B:103:0x01d9, B:105:0x01dd), top: B:143:0x01cd }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01dd A[Catch: Exception -> 0x01d7, CancellationException -> 0x02a6, TRY_LEAVE, TryCatch #5 {Exception -> 0x01d7, blocks: (B:98:0x01cd, B:100:0x01d3, B:103:0x01d9, B:105:0x01dd), top: B:143:0x01cd }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0202  */
    /* JADX WARN: Code duplicated, block: B:118:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x020b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0211  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f A[LOOP:2: B:125:0x0219->B:127:0x021f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0294  */
    /* JADX WARN: Code duplicated, block: B:151:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[Catch: Exception -> 0x0118, CancellationException -> 0x02a6, TryCatch #4 {Exception -> 0x0118, blocks: (B:50:0x00f3, B:53:0x0102, B:54:0x0108, B:56:0x010e, B:60:0x011e, B:61:0x0122, B:63:0x0128, B:46:0x00e7, B:38:0x009b), top: B:141:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e A[Catch: Exception -> 0x0118, CancellationException -> 0x02a6, LOOP:0: B:54:0x0108->B:56:0x010e, LOOP_END, TryCatch #4 {Exception -> 0x0118, blocks: (B:50:0x00f3, B:53:0x0102, B:54:0x0108, B:56:0x010e, B:60:0x011e, B:61:0x0122, B:63:0x0128, B:46:0x00e7, B:38:0x009b), top: B:141:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0128 A[Catch: Exception -> 0x0118, CancellationException -> 0x02a6, TRY_LEAVE, TryCatch #4 {Exception -> 0x0118, blocks: (B:50:0x00f3, B:53:0x0102, B:54:0x0108, B:56:0x010e, B:60:0x011e, B:61:0x0122, B:63:0x0128, B:46:0x00e7, B:38:0x009b), top: B:141:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0138 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0148 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0150 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x016d A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0188 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8 A[Catch: Exception -> 0x0140, CancellationException -> 0x02a6, TryCatch #1 {Exception -> 0x0140, blocks: (B:90:0x01a5, B:91:0x01b2, B:93:0x01b8, B:95:0x01c6, B:65:0x0130, B:67:0x0138, B:71:0x0142, B:73:0x0148, B:75:0x0150, B:77:0x0156, B:79:0x0163, B:80:0x0167, B:82:0x016d, B:84:0x017d, B:86:0x0188), top: B:137:0x0130 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r23v0, types: [fa2] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    public final Object r(kf3 kf3Var) {
        ca2 ca2Var;
        boolean z;
        iic iicVar;
        ?? r14;
        ?? r3;
        boolean z2;
        ?? r15;
        ?? r4;
        boolean z3;
        ekb ekbVar;
        double dDoubleValue;
        qn2 qn2Var;
        tb2 tb2Var;
        List<nn2> list;
        double d;
        List list2;
        boolean z4;
        Iterator it;
        eq2 eq2Var;
        z63 z63Var;
        xy xyVar;
        tb2 tb2Var2;
        boolean z5;
        ha2 ha2Var;
        Iterator it2;
        Integer num;
        eq2 eq2Var2;
        Integer num2;
        int iIntValue;
        tb2 tb2Var3;
        qn2 qn2Var2;
        List list3;
        tb2 tb2Var4;
        z22 z22Var;
        if (kf3Var instanceof ca2) {
            ca2Var = (ca2) kf3Var;
            int i = ca2Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca2Var.X = i - Integer.MIN_VALUE;
            } else {
                ca2Var = new ca2(this, kf3Var);
            }
        } else {
            ca2Var = new ca2(this, kf3Var);
        }
        Object objW = ca2Var.f;
        int i2 = ca2Var.X;
        up2 up2Var = up2.HINT;
        HashMap map = this.w;
        iic iicVar2 = iic.a;
        boolean z6 = true;
        zh3 zh3Var = zh3.a;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            mwc.g(objW);
                            tb2Var = this.d;
                            if (tb2Var == null || (z22Var = this.s) == null) {
                                return iicVar2;
                            }
                            try {
                                xze.o(ca2Var.getContext());
                                z4 = this.E;
                                this.E = false;
                                iicVar = iicVar2;
                                try {
                                    dDoubleValue = ((Number) this.N.invoke()).doubleValue();
                                    this.D = true;
                                    ca2Var.a = tb2Var;
                                    ca2Var.d = z4;
                                    ca2Var.e = dDoubleValue;
                                    ca2Var.X = 1;
                                    objW = z22Var.f(ca2Var);
                                    if (objW != zh3Var) {
                                        tb2Var3 = tb2Var;
                                        z4 = z4;
                                    }
                                    return zh3Var;
                                } catch (Exception e) {
                                    e = e;
                                    z2 = z6;
                                    z5 = z4;
                                    tb2Var2 = tb2Var;
                                    z = false;
                                    r4 = z5;
                                    r15 = tb2Var2;
                                    xze.o(ca2Var.getContext());
                                    if (this.d != r15) {
                                        return iicVar;
                                    }
                                    if (this.E) {
                                        z3 = z2;
                                    } else {
                                        z3 = z2;
                                    }
                                    this.E = z3;
                                    if (r4 != 0) {
                                        for (Object obj : map.values()) {
                                            obj.getClass();
                                            ((eq2) obj).k(up2Var);
                                        }
                                    }
                                    this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                                    int i3 = this.G;
                                    List list4 = O;
                                    double dC = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list4.get(Math.min(i3, list4.size() - 1))).doubleValue();
                                    this.G++;
                                    ekbVar = this.F;
                                    if (ekbVar != null) {
                                        ekbVar.cancel(null);
                                    }
                                    this.F = wye.e(this.c, null, null, new w92(dC, (fa2) this, (jf3) null), 3);
                                    return iicVar;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z = false;
                                iicVar = iicVar2;
                                z2 = true;
                                r4 = 0;
                                r15 = tb2Var;
                                xze.o(ca2Var.getContext());
                                if (this.d != r15) {
                                    return iicVar;
                                }
                                if (this.E || r4 != 0) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                                this.E = z3;
                                if (r4 != 0) {
                                    while (r2.hasNext()) {
                                        obj.getClass();
                                        ((eq2) obj).k(up2Var);
                                    }
                                }
                                this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                                int i4 = this.G;
                                List list5 = O;
                                double dC2 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list5.get(Math.min(i4, list5.size() - 1))).doubleValue();
                                this.G++;
                                ekbVar = this.F;
                                if (ekbVar != null) {
                                    ekbVar.cancel(null);
                                }
                                this.F = wye.e(this.c, null, null, new w92(dC2, (fa2) this, (jf3) null), 3);
                                return iicVar;
                            }
                        }
                        try {
                            try {
                                if (i2 == 1) {
                                    double d2 = ca2Var.e;
                                    boolean z7 = ca2Var.d;
                                    tb2 tb2Var5 = ca2Var.a;
                                    mwc.g(objW);
                                    iicVar = iicVar2;
                                    dDoubleValue = d2;
                                    z4 = z7;
                                    tb2Var3 = tb2Var5;
                                } else {
                                    if (i2 == 2) {
                                        double d3 = ca2Var.e;
                                        boolean z8 = ca2Var.d;
                                        List list6 = ca2Var.c;
                                        qn2 qn2Var3 = ca2Var.b;
                                        tb2 tb2Var6 = ca2Var.a;
                                        mwc.g(objW);
                                        iicVar = iicVar2;
                                        dDoubleValue = d3;
                                        qn2Var = qn2Var3;
                                        tb2Var = tb2Var6;
                                        list = list6;
                                        z4 = z8;
                                        ha2Var = (ha2) objW;
                                        xze.o(ca2Var.getContext());
                                        if (this.d != tb2Var) {
                                            return iicVar;
                                        }
                                        it2 = ha2Var.b.iterator();
                                        while (it2.hasNext()) {
                                            p((String) it2.next());
                                        }
                                        for (nn2 nn2Var : list) {
                                            z2 = z6;
                                            try {
                                                if (map.get(nn2Var.a) == null) {
                                                    k(tb2Var, nn2Var.a);
                                                }
                                                z6 = z2;
                                            } catch (Exception e3) {
                                                e = e3;
                                                z5 = z4;
                                                tb2Var2 = tb2Var;
                                                z = false;
                                                r4 = z5;
                                                r15 = tb2Var2;
                                                xze.o(ca2Var.getContext());
                                                if (this.d != r15) {
                                                    return iicVar;
                                                }
                                                if (this.E) {
                                                    z3 = z2;
                                                } else {
                                                    z3 = z2;
                                                }
                                                this.E = z3;
                                                if (r4 != 0) {
                                                    while (r2.hasNext()) {
                                                        obj.getClass();
                                                        ((eq2) obj).k(up2Var);
                                                    }
                                                }
                                                this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                                                int i5 = this.G;
                                                List list7 = O;
                                                double dC3 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list7.get(Math.min(i5, list7.size() - 1))).doubleValue();
                                                this.G++;
                                                ekbVar = this.F;
                                                if (ekbVar != null) {
                                                    ekbVar.cancel(null);
                                                }
                                                this.F = wye.e(this.c, null, null, new w92(dC3, (fa2) this, (jf3) null), 3);
                                                return iicVar;
                                            }
                                        }
                                        z2 = z6;
                                        num = qn2Var.b;
                                        if (num != null) {
                                            int iIntValue2 = num.intValue();
                                            num2 = this.z;
                                            if (num2 != null) {
                                                iIntValue = num2.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            this.z = new Integer(Math.max(iIntValue, iIntValue2));
                                        }
                                        if (!z4) {
                                            ca2Var.a = tb2Var;
                                            ca2Var.b = null;
                                            ca2Var.c = list;
                                            ca2Var.d = z4;
                                            ca2Var.e = dDoubleValue;
                                            ca2Var.X = 3;
                                            objW = tb2Var.w(new i62(10), ca2Var);
                                            if (objW != zh3Var) {
                                                list2 = list;
                                                d = dDoubleValue;
                                                z4 = z4;
                                                tb2Var = tb2Var;
                                            }
                                            return zh3Var;
                                        }
                                        for (nn2 nn2Var2 : list) {
                                            eq2Var2 = (eq2) map.get(nn2Var2.a);
                                            if (eq2Var2 != null) {
                                                eq2Var2.j(new tp2(up2Var, nn2Var2));
                                            }
                                        }
                                        z = false;
                                        this.G = 0;
                                        z63Var = this.i;
                                        if (z63Var != null) {
                                            z63Var.invoke();
                                        }
                                        xyVar = this.j;
                                        if (xyVar == null) {
                                            return iicVar;
                                        }
                                        xyVar.invoke(list, new Double(dDoubleValue));
                                        return iicVar;
                                    }
                                    if (i2 != 3) {
                                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    d = ca2Var.e;
                                    boolean z9 = ca2Var.d;
                                    list2 = ca2Var.c;
                                    tb2 tb2Var7 = ca2Var.a;
                                    mwc.g(objW);
                                    iicVar = iicVar2;
                                    z2 = true;
                                    z4 = z9;
                                    tb2Var = tb2Var7;
                                }
                                this.G = 0;
                                z63Var = this.i;
                                if (z63Var != null) {
                                    z63Var.invoke();
                                }
                                xyVar = this.j;
                                if (xyVar == null) {
                                    return iicVar;
                                }
                                xyVar.invoke(list, new Double(dDoubleValue));
                                return iicVar;
                            } catch (Exception e4) {
                                e = e4;
                                r4 = z4;
                                r15 = tb2Var;
                                xze.o(ca2Var.getContext());
                                if (this.d != r15) {
                                    return iicVar;
                                }
                                if (this.E) {
                                    z3 = z2;
                                } else {
                                    z3 = z2;
                                }
                                this.E = z3;
                                if (r4 != 0) {
                                    while (r2.hasNext()) {
                                        obj.getClass();
                                        ((eq2) obj).k(up2Var);
                                    }
                                }
                                this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                                int i6 = this.G;
                                List list8 = O;
                                double dC4 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list8.get(Math.min(i6, list8.size() - 1))).doubleValue();
                                this.G++;
                                ekbVar = this.F;
                                if (ekbVar != null) {
                                    ekbVar.cancel(null);
                                }
                                this.F = wye.e(this.c, null, null, new w92(dC4, (fa2) this, (jf3) null), 3);
                                return iicVar;
                            }
                            xze.o(ca2Var.getContext());
                            it = ((List) objW).iterator();
                            while (it.hasNext()) {
                                eq2Var = (eq2) map.get((String) it.next());
                                if (eq2Var != null) {
                                    eq2Var.k(up2Var);
                                }
                            }
                            list = list2;
                            dDoubleValue = d;
                            z = false;
                        } catch (Exception e5) {
                            e = e5;
                            r14 = 3;
                            z = false;
                            iicVar = iicVar2;
                            r3 = i2;
                            z2 = true;
                            r4 = r3;
                            r15 = r14;
                            xze.o(ca2Var.getContext());
                            if (this.d != r15) {
                                return iicVar;
                            }
                            if (this.E) {
                                z3 = z2;
                            } else {
                                z3 = z2;
                            }
                            this.E = z3;
                            if (r4 != 0) {
                                while (r2.hasNext()) {
                                    obj.getClass();
                                    ((eq2) obj).k(up2Var);
                                }
                            }
                            this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                            int i7 = this.G;
                            List list9 = O;
                            double dC5 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list9.get(Math.min(i7, list9.size() - 1))).doubleValue();
                            this.G++;
                            ekbVar = this.F;
                            if (ekbVar != null) {
                                ekbVar.cancel(null);
                            }
                            this.F = wye.e(this.c, null, null, new w92(dC5, (fa2) this, (jf3) null), 3);
                            return iicVar;
                        }
                        ok0 ok0Var = new ok0(tb2Var4, list3, System.currentTimeMillis() / 1000.0d, 3);
                        tb2 tb2Var8 = tb2Var4;
                        Object objR = tb2Var8.R(ok0Var, ca2Var);
                        if (objR != zh3Var) {
                            qn2Var = qn2Var2;
                            objW = objR;
                            list = list3;
                            z4 = z4;
                            tb2Var = tb2Var8;
                            ha2Var = (ha2) objW;
                            xze.o(ca2Var.getContext());
                            if (this.d != tb2Var) {
                                return iicVar;
                            }
                            it2 = ha2Var.b.iterator();
                            while (it2.hasNext()) {
                                p((String) it2.next());
                            }
                            while (r0.hasNext()) {
                                z2 = z6;
                                if (map.get(nn2Var.a) == null) {
                                    k(tb2Var, nn2Var.a);
                                }
                                z6 = z2;
                            }
                            z2 = z6;
                            num = qn2Var.b;
                            if (num != null) {
                                int iIntValue3 = num.intValue();
                                num2 = this.z;
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                this.z = new Integer(Math.max(iIntValue, iIntValue3));
                            }
                            if (!z4) {
                                while (r0.hasNext()) {
                                    eq2Var2 = (eq2) map.get(nn2Var2.a);
                                    if (eq2Var2 != null) {
                                        eq2Var2.j(new tp2(up2Var, nn2Var2));
                                    }
                                }
                            } else {
                                ca2Var.a = tb2Var;
                                ca2Var.b = null;
                                ca2Var.c = list;
                                ca2Var.d = z4;
                                ca2Var.e = dDoubleValue;
                                ca2Var.X = 3;
                                objW = tb2Var.w(new i62(10), ca2Var);
                                if (objW != zh3Var) {
                                    list2 = list;
                                    d = dDoubleValue;
                                    z4 = z4;
                                    tb2Var = tb2Var;
                                    xze.o(ca2Var.getContext());
                                    it = ((List) objW).iterator();
                                    while (it.hasNext()) {
                                        eq2Var = (eq2) map.get((String) it.next());
                                        if (eq2Var != null) {
                                            eq2Var.k(up2Var);
                                        }
                                    }
                                    list = list2;
                                    dDoubleValue = d;
                                }
                            }
                            z = false;
                            this.G = 0;
                            z63Var = this.i;
                            if (z63Var != null) {
                                z63Var.invoke();
                            }
                            xyVar = this.j;
                            if (xyVar == null) {
                                return iicVar;
                            }
                            xyVar.invoke(list, new Double(dDoubleValue));
                            return iicVar;
                        }
                        return zh3Var;
                    } catch (Exception e6) {
                        e = e6;
                        r14 = tb2Var4;
                        z = false;
                        r3 = z4;
                        z2 = true;
                        r4 = r3;
                        r15 = r14;
                        xze.o(ca2Var.getContext());
                        if (this.d != r15) {
                            return iicVar;
                        }
                        if (this.E) {
                            z3 = z2;
                        } else {
                            z3 = z2;
                        }
                        this.E = z3;
                        if (r4 != 0) {
                            while (r2.hasNext()) {
                                obj.getClass();
                                ((eq2) obj).k(up2Var);
                            }
                        }
                        this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                        int i8 = this.G;
                        List list10 = O;
                        double dC6 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list10.get(Math.min(i8, list10.size() - 1))).doubleValue();
                        this.G++;
                        ekbVar = this.F;
                        if (ekbVar != null) {
                            ekbVar.cancel(null);
                        }
                        this.F = wye.e(this.c, null, null, new w92(dC6, (fa2) this, (jf3) null), 3);
                        return iicVar;
                    }
                    qn2Var2 = (qn2) objW;
                    xze.o(ca2Var.getContext());
                    list3 = qn2Var2.a;
                    ca2Var.a = tb2Var3;
                    ca2Var.b = qn2Var2;
                    ca2Var.c = list3;
                    ca2Var.d = z4;
                    ca2Var.e = dDoubleValue;
                    ca2Var.X = 2;
                    tb2Var3.getClass();
                    tb2Var4 = tb2Var3;
                } catch (Exception e7) {
                    e = e7;
                    tb2Var = tb2Var3;
                    z2 = z6;
                    z5 = z4;
                    tb2Var2 = tb2Var;
                    z = false;
                    r4 = z5;
                    r15 = tb2Var2;
                    xze.o(ca2Var.getContext());
                    if (this.d != r15) {
                        return iicVar;
                    }
                    if (this.E) {
                        z3 = z2;
                    } else {
                        z3 = z2;
                    }
                    this.E = z3;
                    if (r4 != 0) {
                        while (r2.hasNext()) {
                            obj.getClass();
                            ((eq2) obj).k(up2Var);
                        }
                    }
                    this.a.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c("room_list")), new lr8("code", new r0c(sob.f0(120, e.toString())))));
                    int i9 = this.G;
                    List list11 = O;
                    double dC7 = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list11.get(Math.min(i9, list11.size() - 1))).doubleValue();
                    this.G++;
                    ekbVar = this.F;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    this.F = wye.e(this.c, null, null, new w92(dC7, (fa2) this, (jf3) null), 3);
                    return iicVar;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (CancellationException e9) {
            throw e9;
        }
    }

    public final void s(sb0 sb0Var) {
        this.q = sb0Var;
        tb2 tb2Var = this.d;
        if (tb2Var != null) {
            c(tb2Var);
        }
    }

    public final void t(String str, boolean z) {
        str.getClass();
        if (z) {
            g(str);
        }
        eq2 eq2Var = (eq2) this.w.get(str);
        if (eq2Var == null || eq2Var.h == z) {
            return;
        }
        eq2Var.h = z;
        eq2Var.k(z ? up2.ROOM_ENTERED : up2.ROOM_LEFT);
    }

    public final void u(boolean z, boolean z2) {
        if (this.d == null || this.s == null || !h()) {
            return;
        }
        this.E = this.E || z2;
        if (this.A != null) {
            if (!z || this.D) {
                this.C = true;
                return;
            }
            return;
        }
        int i = this.B + 1;
        this.B = i;
        this.D = false;
        ekb ekbVarE = wye.e(this.c, null, bi3.b, new v11(this, i, null, 4), 1);
        this.A = ekbVarE;
        ekbVarE.start();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(kf3 kf3Var) {
        da2 da2Var;
        Object objJoin;
        zh3 zh3Var;
        if (kf3Var instanceof da2) {
            da2Var = (da2) kf3Var;
            int i = da2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                da2Var.c = i - Integer.MIN_VALUE;
            } else {
                da2Var = new da2(this, kf3Var);
            }
        } else {
            da2Var = new da2(this, kf3Var);
        }
        Object obj = da2Var.a;
        int i2 = da2Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            u(false, false);
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        do {
            ekb ekbVar = this.A;
            if (ekbVar == null) {
                return iic.a;
            }
            da2Var.c = 1;
            objJoin = ekbVar.join(da2Var);
            zh3Var = zh3.a;
        } while (objJoin != zh3Var);
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(String str, kf3 kf3Var) {
        ea2 ea2Var;
        String str2;
        Iterator it;
        if (kf3Var instanceof ea2) {
            ea2Var = (ea2) kf3Var;
            int i = ea2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ea2Var.e = i - Integer.MIN_VALUE;
            } else {
                ea2Var = new ea2(this, kf3Var);
            }
        } else {
            ea2Var = new ea2(this, kf3Var);
        }
        Object obj = ea2Var.c;
        zh3 zh3Var = zh3.a;
        int i2 = ea2Var.e;
        if (i2 == 0) {
            mwc.g(obj);
            Collection collectionValues = this.w.values();
            collectionValues.getClass();
            Iterator it2 = jv2.v0(collectionValues).iterator();
            str2 = str;
            it = it2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ea2Var.b;
            String str3 = ea2Var.a;
            mwc.g(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ea2Var.a = str2;
            ea2Var.b = it;
            ea2Var.e = 1;
            if (((eq2) next).i(ea2Var) == zh3Var) {
                return zh3Var;
            }
        }
        f();
        uf5 uf5Var = this.b;
        str2.getClass();
        File filesDir = ((w10) uf5Var.a).a.getFilesDir();
        filesDir.getClass();
        File fileM = sz4.m(sz4.m(sz4.m(filesDir, "accounts"), str2), "ChatMirror");
        if (fileM.exists()) {
            sz4.h(fileM);
        }
        ((w10) this.b.a).d.d.f("chat_mirror.last_key", null);
        LinkedHashMap linkedHashMap = u02.a;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
        }
        return iic.a;
    }
}
