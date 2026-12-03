package defpackage;

import android.util.Log;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.c;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class apa {
    public static final Set A = x40.O(new String[]{"approve_transfer", "enter_transfer_code"});
    public final zwa a;
    public final e6 b;
    public final dpa c;
    public final int d;
    public final c14 e;
    public final uf5 f;
    public final ug5 g;
    public final yaa h;
    public final poa i;
    public final yaa j;
    public final oz k;
    public final OkHttpClient l;
    public final xh3 m;
    public final Function1 n;
    public final qoa o;
    public final clb p;
    public final am9 q;
    public dpa r;
    public cqa s;
    public String t;
    public int u;
    public r26 v;
    public String w;
    public ekb x;
    public int y;
    public final cf3 z;

    public apa(zwa zwaVar, e6 e6Var, dpa dpaVar, dpa dpaVar2, int i, c14 c14Var, uf5 uf5Var, yy yyVar, ug5 ug5Var, yaa yaaVar, poa poaVar, yaa yaaVar2, oz ozVar, OkHttpClient okHttpClient, cf3 cf3Var) {
        du2 du2Var = new du2(zwaVar, 1);
        zwaVar.getClass();
        e6Var.getClass();
        okHttpClient.getClass();
        cf3Var.getClass();
        this.a = zwaVar;
        this.b = e6Var;
        this.c = dpaVar2;
        this.d = i;
        this.e = c14Var;
        this.f = uf5Var;
        this.g = ug5Var;
        this.h = yaaVar;
        this.i = poaVar;
        this.j = yaaVar2;
        this.k = ozVar;
        this.l = okHttpClient;
        this.m = cf3Var;
        this.n = du2Var;
        this.o = new qoa(yyVar);
        clb clbVarA = anf.a(new js6());
        this.p = clbVarA;
        this.q = qj1.c(clbVarA);
        poaVar.e = new b9a(this, 8);
        this.r = dpaVar;
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.z = qkf.a(jkf.u(xrbVarB, ut3.c));
    }

    public static void f(apa apaVar, String str) {
        apaVar.getClass();
        wye.e(apaVar.m, null, null, new iw8(apaVar, str, cn4.a, null, 15), 3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0040 -> B:21:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.kf3 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.soa
            if (r0 == 0) goto L13
            r0 = r5
            soa r0 = (defpackage.soa) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            soa r0 = new soa
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ekb r1 = r0.a
            defpackage.mwc.g(r5)
            goto L43
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.mwc.g(r5)
        L31:
            ekb r1 = r4.x
            if (r1 != 0) goto L36
            goto L47
        L36:
            r0.a = r1
            r0.d = r2
            java.lang.Object r5 = r1.join(r0)
            zh3 r3 = defpackage.zh3.a
            if (r5 != r3) goto L43
            return r3
        L43:
            ekb r5 = r4.x
            if (r5 != r1) goto L31
        L47:
            iic r4 = defpackage.iic.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.apa.a(kf3):java.lang.Object");
    }

    public final void b() {
        boolean z;
        r26 r26Var = this.v;
        if (r26Var != null) {
            ((AtomicReference) r26Var.b).set(hoa.c);
        }
        this.v = null;
        cqa cqaVar = this.s;
        if (cqaVar != null) {
            cqaVar.a();
        }
        this.s = null;
        this.t = null;
        boolean z2 = false;
        this.u = 0;
        qoa qoaVar = this.o;
        synchronized (qoaVar.b) {
            if (qoaVar.f) {
                qoaVar.f = false;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            qoaVar.a();
        }
        this.o.b(null, null);
        qoa qoaVar2 = this.o;
        synchronized (qoaVar2.b) {
            if (!qoaVar2.e.isEmpty()) {
                qoaVar2.e = cn4.a;
                z2 = true;
            }
        }
        if (z2) {
            qoaVar2.a();
        }
        clb clbVar = this.p;
        js6 js6Var = new js6();
        clbVar.getClass();
        clbVar.k(null, js6Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(String str, r7 r7Var, kf3 kf3Var) {
        toa toaVar;
        String str2;
        apa apaVar;
        String str3;
        r7 r7Var2;
        r26 r26Var;
        cqa cqaVar;
        qoa qoaVar;
        boolean zA;
        String str4;
        if (kf3Var instanceof toa) {
            toaVar = (toa) kf3Var;
            int i = toaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                toaVar.e = i - Integer.MIN_VALUE;
            } else {
                toaVar = new toa(this, kf3Var);
            }
        } else {
            toaVar = new toa(this, kf3Var);
        }
        toa toaVar2 = toaVar;
        Object obj = toaVar2.c;
        zh3 zh3Var = zh3.a;
        int i2 = toaVar2.e;
        if (i2 == 0) {
            mwc.g(obj);
            if (rg6.d(this.w, str)) {
                toaVar2.a = str;
                toaVar2.b = r7Var;
                toaVar2.e = 1;
                if (a(toaVar2) != zh3Var) {
                }
                return zh3Var;
            }
            if (r7Var.a()) {
                qoa qoaVar2 = this.o;
                qoaVar2.getClass();
                str.getClass();
                ((t8) ((uf5) qoaVar2.a.invoke(str)).a).f("secure.kv", null);
                qoa qoaVar3 = this.o;
                qoaVar3.getClass();
                ((t8) ((uf5) qoaVar3.a.invoke(str)).a).f("secure.state", null);
            }
            return iic.a;
        }
        if (i2 == 1) {
            r7Var = toaVar2.b;
            str = toaVar2.a;
            mwc.g(obj);
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7Var2 = toaVar2.b;
            str3 = toaVar2.a;
            mwc.g(obj);
            apaVar = this;
        }
        if (!rg6.d(apaVar.w, str3)) {
            return iic.a;
        }
        apaVar.y++;
        apaVar.x = null;
        r26Var = apaVar.v;
        if (r26Var != null) {
            ((AtomicReference) r26Var.b).set(hoa.c);
        }
        apaVar.v = null;
        cqaVar = apaVar.s;
        if (cqaVar != null) {
            cqaVar.a();
        }
        apaVar.s = null;
        apaVar.t = null;
        apaVar.u = 0;
        if (r7Var2.a()) {
            qoa qoaVar4 = apaVar.o;
            qoaVar4.getClass();
            str3.getClass();
            ((t8) ((uf5) qoaVar4.a.invoke(str3)).a).f("secure.kv", null);
        }
        qoaVar = apaVar.o;
        zA = r7Var2.a();
        synchronized (qoaVar.b) {
            try {
                str4 = qoaVar.c;
                if (zA && str4 != null) {
                    ((t8) ((uf5) qoaVar.a.invoke(str4)).a).f("secure.state", null);
                }
                qoaVar.c = null;
                cn4 cn4Var = cn4.a;
                qoaVar.d = cn4Var;
                qoaVar.e = cn4Var;
                qoaVar.f = false;
                qoaVar.h = null;
                qoaVar.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        qoaVar.a();
        clb clbVar = apaVar.p;
        js6 js6Var = new js6();
        clbVar.getClass();
        clbVar.k(null, js6Var);
        apaVar.w = null;
        return iic.a;
        if (!rg6.d(this.w, str)) {
            return iic.a;
        }
        int iOrdinal = r7Var.ordinal();
        if (iOrdinal == 0) {
            str2 = "sign_out";
        } else if (iOrdinal == 1) {
            str2 = "account_deleted";
        } else if (iOrdinal == 2) {
            str2 = "session_expired";
        } else {
            if (iOrdinal != 3) {
                x21.d();
                return null;
            }
            str2 = "dev_reset";
        }
        Map mapSingletonMap = Collections.singletonMap("reason", tn6.c(str2));
        mapSingletonMap.getClass();
        toaVar2.a = str;
        toaVar2.b = r7Var;
        toaVar2.e = 2;
        apaVar = this;
        if (apaVar.g("account_end", mapSingletonMap, 3.0d, toaVar2) != zh3Var) {
            r7 r7Var3 = r7Var;
            str3 = str;
            r7Var2 = r7Var3;
            if (!rg6.d(apaVar.w, str3)) {
                return iic.a;
            }
            apaVar.y++;
            apaVar.x = null;
            r26Var = apaVar.v;
            if (r26Var != null) {
                ((AtomicReference) r26Var.b).set(hoa.c);
            }
            apaVar.v = null;
            cqaVar = apaVar.s;
            if (cqaVar != null) {
                cqaVar.a();
            }
            apaVar.s = null;
            apaVar.t = null;
            apaVar.u = 0;
            if (r7Var2.a()) {
                qoa qoaVar5 = apaVar.o;
                qoaVar5.getClass();
                str3.getClass();
                ((t8) ((uf5) qoaVar5.a.invoke(str3)).a).f("secure.kv", null);
            }
            qoaVar = apaVar.o;
            zA = r7Var2.a();
            synchronized (qoaVar.b) {
                str4 = qoaVar.c;
                if (zA) {
                    ((t8) ((uf5) qoaVar.a.invoke(str4)).a).f("secure.state", null);
                }
                qoaVar.c = null;
                cn4 cn4Var2 = cn4.a;
                qoaVar.d = cn4Var2;
                qoaVar.e = cn4Var2;
                qoaVar.f = false;
                qoaVar.h = null;
                qoaVar.i = null;
                qoaVar.a();
                clb clbVar2 = apaVar.p;
                js6 js6Var2 = new js6();
                clbVar2.getClass();
                clbVar2.k(null, js6Var2);
                apaVar.w = null;
                return iic.a;
            }
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (defpackage.zmf.d(200, r2) == r8) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
    
        if (g("push", r2, 20.0d, r1) == r8) goto L39;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0087 -> B:17:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.util.Map r15, defpackage.kf3 r16) {
        /*
            r14 = this;
            r1 = r16
            boolean r2 = r1 instanceof defpackage.uoa
            if (r2 == 0) goto L15
            r2 = r1
            uoa r2 = (defpackage.uoa) r2
            int r3 = r2.e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.e = r3
            goto L1a
        L15:
            uoa r2 = new uoa
            r2.<init>(r14, r1)
        L1a:
            java.lang.Object r1 = r2.c
            int r3 = r2.e
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            zh3 r8 = defpackage.zh3.a
            if (r3 == 0) goto L50
            if (r3 == r7) goto L46
            if (r3 == r6) goto L3b
            if (r3 != r5) goto L35
            java.util.Map r0 = r2.a
            java.util.Map r0 = (java.util.Map) r0
            defpackage.mwc.g(r1)
            goto Laa
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r0)
            return r4
        L3b:
            long r9 = r2.b
            java.util.Map r3 = r2.a
            java.util.Map r3 = (java.util.Map) r3
            defpackage.mwc.g(r1)
        L44:
            r1 = r3
            goto L5b
        L46:
            long r9 = r2.b
            java.util.Map r3 = r2.a
            java.util.Map r3 = (java.util.Map) r3
            defpackage.mwc.g(r1)
            goto L74
        L50:
            defpackage.mwc.g(r1)
            long r9 = java.lang.System.currentTimeMillis()
            r11 = 8000(0x1f40, double:3.9525E-320)
            long r9 = r9 + r11
            r1 = r15
        L5b:
            long r11 = java.lang.System.currentTimeMillis()
            int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r3 >= 0) goto L8d
            r3 = r1
            java.util.Map r3 = (java.util.Map) r3
            r2.a = r3
            r2.b = r9
            r2.e = r7
            java.lang.Object r3 = r14.a(r2)
            if (r3 != r8) goto L73
            goto La9
        L73:
            r3 = r1
        L74:
            cqa r1 = r14.s
            if (r1 != 0) goto L8a
            r1 = r3
            java.util.Map r1 = (java.util.Map) r1
            r2.a = r1
            r2.b = r9
            r2.e = r6
            r11 = 200(0xc8, double:9.9E-322)
            java.lang.Object r1 = defpackage.zmf.d(r11, r2)
            if (r1 != r8) goto L44
            goto La9
        L8a:
            r1 = r2
            r2 = r3
            goto L90
        L8d:
            r13 = r2
            r2 = r1
            r1 = r13
        L90:
            cqa r3 = r14.s
            if (r3 != 0) goto L97
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L97:
            r1.a = r4
            r1.b = r9
            r1.e = r5
            r5 = r1
            java.lang.String r1 = "push"
            r3 = 4626322717216342016(0x4034000000000000, double:20.0)
            r0 = r14
            java.lang.Object r0 = r0.g(r1, r2, r3, r5)
            if (r0 != r8) goto Laa
        La9:
            return r8
        Laa:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.apa.d(java.util.Map, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0210  */
    /* JADX WARN: Code duplicated, block: B:31:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0218  */
    /* JADX WARN: Code duplicated, block: B:34:0x0223  */
    /* JADX WARN: Code duplicated, block: B:36:0x0229  */
    /* JADX WARN: Code duplicated, block: B:37:0x022b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0232  */
    /* JADX WARN: Code duplicated, block: B:45:0x0246  */
    /* JADX WARN: Code duplicated, block: B:48:0x0253  */
    /* JADX WARN: Code duplicated, block: B:51:0x0262  */
    /* JADX WARN: Code duplicated, block: B:53:0x0281  */
    /* JADX WARN: Code duplicated, block: B:54:0x0283  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c8 A[Catch: all -> 0x0303, TRY_LEAVE, TryCatch #0 {, blocks: (B:65:0x02c1, B:68:0x02c8), top: B:83:0x02c1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x02de  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0262, please report this as an issue */
    public final Object e(dpa dpaVar, String str, int i, roa roaVar, kf3 kf3Var) throws Throwable {
        voa voaVar;
        voa voaVar2;
        zh3 zh3Var;
        r26 r26Var;
        jf3 jf3Var;
        Object obj;
        roa roaVar2;
        int i2;
        cqa cqaVar;
        Integer num;
        roa roaVar3;
        cqa cqaVar2;
        dpa dpaVar2;
        String str2;
        boolean z;
        uf5 uf5Var;
        String str3;
        String strD;
        boolean z2;
        int iIntValue;
        int iMax;
        zh3 zh3Var2;
        Integer numV;
        AtomicReference atomicReference;
        hoa hoaVar;
        hoa hoaVar2;
        boolean z3;
        jf3 jf3Var2;
        ut3 ut3Var;
        woa woaVar;
        zh3 zh3Var3;
        dpa dpaVar3 = dpaVar;
        String str4 = "secure.program_version";
        uf5 uf5Var2 = this.f;
        qoa qoaVar = this.o;
        if (kf3Var instanceof voa) {
            voaVar = (voa) kf3Var;
            int i3 = voaVar.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                voaVar.Y = i3 - Integer.MIN_VALUE;
            } else {
                voaVar = new voa(this, kf3Var);
            }
        } else {
            voaVar = new voa(this, kf3Var);
        }
        voa voaVar3 = voaVar;
        Object obj2 = voaVar3.g;
        zh3 zh3Var4 = zh3.a;
        int i4 = voaVar3.Y;
        if (i4 == 0) {
            mwc.g(obj2);
            r26 r26Var2 = new r26(22);
            loa loaVar = moa.c;
            cpa cpaVar = dpaVar3.c;
            zwa zwaVar = this.a;
            ug5 ug5Var = this.g;
            yaa yaaVar = this.h;
            poa poaVar = this.i;
            fm6 fm6Var = new fm6(1, this, apa.class, "applyPublish", "applyPublish(Ljava/util/Map;)V", 0, 6);
            e6 e6Var = this.b;
            OkHttpClient okHttpClient = this.l;
            yaa yaaVar2 = this.j;
            oz ozVar = this.k;
            str.getClass();
            zwaVar.getClass();
            qoaVar.getClass();
            e6Var.getClass();
            okHttpClient.getClass();
            voaVar2 = voaVar3;
            zh3Var = zh3Var4;
            cqa cqaVar3 = new cqa(new moa(new ej2(r26Var, yaaVar, poaVar, new c(jq7.g(new lr8("platform", tn6.c("android")), new lr8("app_version", tn6.c("1.1.22")), new lr8("app_build", tn6.c("480689")), new lr8("system_version", tn6.c(ug5Var.a)), new lr8("model", tn6.c(ug5Var.b)), new lr8("server_target", tn6.c(zwaVar.a)), new lr8("user_id", tn6.c(str)), new lr8("program_origin", tn6.c(cpaVar.a)), new lr8("locale", tn6.c(Locale.getDefault().toString())), new lr8("debug_build", tn6.a(Boolean.FALSE)))), qoaVar, str, fm6Var, 2), new ioa(r26Var, e6Var, okHttpClient, yaaVar2, ozVar, null)));
            String str5 = dpaVar3.a;
            voaVar2.a = dpaVar3;
            voaVar2.b = roaVar;
            voaVar2.c = r26Var;
            voaVar2.d = cqaVar3;
            voaVar2.f = i;
            voaVar2.Y = 1;
            jf3Var = null;
            Object objG = wye.g(cqaVar3.c, new spa(cqaVar3, str5, jf3Var, 1), voaVar2);
            if (objG != zh3Var) {
                r26Var = r26Var2;
                qoaVar = qoaVar;
                obj = objG;
                roaVar2 = roaVar;
                i2 = i;
                cqaVar = cqaVar3;
            }
            r26Var = r26Var2;
            qoaVar = qoaVar;
            return zh3Var;
        }
        if (i4 == 1) {
            i2 = voaVar3.f;
            cqaVar = voaVar3.d;
            r26 r26Var3 = voaVar3.c;
            roa roaVar4 = voaVar3.b;
            dpaVar3 = voaVar3.a;
            mwc.g(obj2);
            r26Var = r26Var3;
            voaVar2 = voaVar3;
            obj = obj2;
            roaVar2 = roaVar4;
            zh3Var = zh3Var4;
            jf3Var = null;
        } else if (i4 == 2) {
            i2 = voaVar3.f;
            num = voaVar3.e;
            cqa cqaVar4 = voaVar3.d;
            r26 r26Var4 = voaVar3.c;
            roaVar3 = voaVar3.b;
            dpaVar2 = voaVar3.a;
            mwc.g(obj2);
            cqaVar2 = cqaVar4;
            str4 = "secure.program_version";
            uf5Var2 = uf5Var2;
            voaVar2 = voaVar3;
            r26Var = r26Var4;
            zh3Var = zh3Var4;
            str2 = (String) obj2;
            if (i2 != this.y) {
                cqaVar2.a();
                return Boolean.FALSE;
            }
            if (num == null) {
                Log.e("SecureExecutor", "secure program failed to evaluate");
                cqaVar2.a();
                return Boolean.FALSE;
            }
            if (dpaVar2.c == cpa.Server) {
                z = true;
            } else {
                z = false;
            }
            if (!z || roaVar3.c) {
                uf5Var = uf5Var2;
                str3 = str4;
                strD = ((t8) uf5Var.a).d(str3);
                z2 = z;
                if (strD != null || (numV = zob.v(10, strD)) == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = numV.intValue();
                }
                iMax = Math.max(iIntValue, this.d);
                zh3Var2 = zh3Var;
                if (num.intValue() < iMax) {
                    Log.e("SecureExecutor", "secure program rejected: version " + num + " is below " + iMax);
                    cqaVar2.a();
                    return Boolean.FALSE;
                }
                if (z2 && num.intValue() > iIntValue) {
                    ((t8) uf5Var.a).f(str3, String.valueOf(num.intValue()));
                }
            } else {
                zh3Var2 = zh3Var;
            }
            atomicReference = (AtomicReference) r26Var.b;
            hoaVar = hoa.a;
            hoaVar2 = hoa.b;
            while (!atomicReference.compareAndSet(hoaVar, hoaVar2) && atomicReference.get() == hoaVar) {
            }
            this.v = r26Var;
            this.s = cqaVar2;
            this.t = dpaVar2.a;
            this.u = num.intValue();
            qoaVar.b(num, str2);
            synchronized (qoaVar.b) {
                z3 = true;
                if (qoaVar.f) {
                    z3 = false;
                } else {
                    qoaVar.f = true;
                }
            }
            if (z3) {
                qoaVar.a();
            }
            cn4 cn4Var = cn4.a;
            Set set = cqa.j;
            jf3Var2 = null;
            cqaVar2.f("session_ready", cn4Var, null);
            if (roaVar3.b) {
                fv3 fv3Var = q84.a;
                ut3Var = ut3.c;
                woaVar = new woa(this, dpaVar2, jf3Var2, 0);
                voaVar2.a = null;
                voaVar2.b = null;
                voaVar2.c = null;
                voaVar2.d = null;
                voaVar2.e = null;
                voaVar2.f = i2;
                voaVar2.Y = 3;
                zh3Var3 = zh3Var2;
                if (wye.g(ut3Var, woaVar, voaVar2) == zh3Var3) {
                    return zh3Var3;
                }
            }
        } else {
            if (i4 != 3) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj2);
        }
        return Boolean.TRUE;
        num = (Integer) obj;
        fv3 fv3Var2 = q84.a;
        vf9 vf9Var = new vf9(dpaVar3, jf3Var, 4);
        voaVar2.a = dpaVar3;
        voaVar2.b = roaVar2;
        voaVar2.c = r26Var;
        voaVar2.d = cqaVar;
        voaVar2.e = num;
        voaVar2.f = i2;
        voaVar2.Y = 2;
        Object objG2 = wye.g(fv3Var2, vf9Var, voaVar2);
        if (objG2 != zh3Var) {
            dpa dpaVar4 = dpaVar3;
            roaVar3 = roaVar2;
            obj2 = objG2;
            cqaVar2 = cqaVar;
            dpaVar2 = dpaVar4;
            str2 = (String) obj2;
            if (i2 != this.y) {
                cqaVar2.a();
                return Boolean.FALSE;
            }
            if (num == null) {
                Log.e("SecureExecutor", "secure program failed to evaluate");
                cqaVar2.a();
                return Boolean.FALSE;
            }
            if (dpaVar2.c == cpa.Server) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                uf5Var = uf5Var2;
                str3 = str4;
                strD = ((t8) uf5Var.a).d(str3);
                z2 = z;
                if (strD != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                iMax = Math.max(iIntValue, this.d);
                zh3Var2 = zh3Var;
                if (num.intValue() < iMax) {
                    Log.e("SecureExecutor", "secure program rejected: version " + num + " is below " + iMax);
                    cqaVar2.a();
                    return Boolean.FALSE;
                }
                if (z2) {
                    ((t8) uf5Var.a).f(str3, String.valueOf(num.intValue()));
                }
            } else {
                uf5Var = uf5Var2;
                str3 = str4;
                strD = ((t8) uf5Var.a).d(str3);
                z2 = z;
                if (strD != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                iMax = Math.max(iIntValue, this.d);
                zh3Var2 = zh3Var;
                if (num.intValue() < iMax) {
                    Log.e("SecureExecutor", "secure program rejected: version " + num + " is below " + iMax);
                    cqaVar2.a();
                    return Boolean.FALSE;
                }
                if (z2) {
                    ((t8) uf5Var.a).f(str3, String.valueOf(num.intValue()));
                }
            }
            atomicReference = (AtomicReference) r26Var.b;
            hoaVar = hoa.a;
            hoaVar2 = hoa.b;
            while (!atomicReference.compareAndSet(hoaVar, hoaVar2)) {
            }
            this.v = r26Var;
            this.s = cqaVar2;
            this.t = dpaVar2.a;
            this.u = num.intValue();
            qoaVar.b(num, str2);
            synchronized (qoaVar.b) {
                z3 = true;
                if (qoaVar.f) {
                    z3 = false;
                } else {
                    qoaVar.f = true;
                }
                if (z3) {
                    qoaVar.a();
                }
                cn4 cn4Var2 = cn4.a;
                Set set2 = cqa.j;
                jf3Var2 = null;
                cqaVar2.f("session_ready", cn4Var2, null);
                if (roaVar3.b) {
                    fv3 fv3Var3 = q84.a;
                    ut3Var = ut3.c;
                    woaVar = new woa(this, dpaVar2, jf3Var2, 0);
                    voaVar2.a = null;
                    voaVar2.b = null;
                    voaVar2.c = null;
                    voaVar2.d = null;
                    voaVar2.e = null;
                    voaVar2.f = i2;
                    voaVar2.Y = 3;
                    zh3Var3 = zh3Var2;
                    if (wye.g(ut3Var, woaVar, voaVar2) == zh3Var3) {
                        return zh3Var3;
                    }
                }
                return Boolean.TRUE;
            }
        }
        r26Var = r26Var2;
        qoaVar = qoaVar;
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, Map map, double d, kf3 kf3Var) throws Throwable {
        xoa xoaVar;
        if (kf3Var instanceof xoa) {
            xoaVar = (xoa) kf3Var;
            int i = xoaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xoaVar.c = i - Integer.MIN_VALUE;
            } else {
                xoaVar = new xoa(this, kf3Var);
            }
        } else {
            xoaVar = new xoa(this, kf3Var);
        }
        Object obj = xoaVar.a;
        int i2 = xoaVar.c;
        iic iicVar = iic.a;
        jf3 jf3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        cqa cqaVar = this.s;
        if (cqaVar != null) {
            i13 i13VarB = zif.b();
            cqaVar.f(str, map, new eda(i13VarB, 4));
            ka1 ka1Var = new ka1(i13VarB, jf3Var, 6);
            xoaVar.c = 1;
            Object objG = sbf.g((long) (d * 1000.0d), ka1Var, xoaVar);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        }
        return iicVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00b0, please report this as an issue */
    public final Object h(String str, Map map, kf3 kf3Var) {
        yoa yoaVar;
        String str2;
        Map map2;
        String str3;
        rpa rpaVar;
        if (kf3Var instanceof yoa) {
            yoaVar = (yoa) kf3Var;
            int i = yoaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yoaVar.e = i - Integer.MIN_VALUE;
            } else {
                yoaVar = new yoa(this, kf3Var);
            }
        } else {
            yoaVar = new yoa(this, kf3Var);
        }
        Object objW = yoaVar.c;
        Object obj = zh3.a;
        int i2 = yoaVar.e;
        if (i2 == 0) {
            mwc.g(objW);
            if (this.w == null) {
                return new ppa("session_unavailable", "");
            }
            yoaVar.a = str;
            yoaVar.b = map;
            yoaVar.e = 1;
            if (a(yoaVar) != obj) {
                str2 = str;
                map2 = map;
            }
            return obj;
        }
        if (i2 == 1) {
            map2 = yoaVar.b;
            String str4 = yoaVar.a;
            mwc.g(objW);
            str2 = str4;
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Map map3 = yoaVar.b;
            str3 = yoaVar.a;
            mwc.g(objW);
        }
        rpaVar = (rpa) objW;
        if (rpaVar instanceof ppa) {
            Log.e("SecureExecutor", "secure_run " + str3 + " failed: " + ((ppa) rpaVar).a);
        }
        return rpaVar;
        cqa cqaVar = this.s;
        if (cqaVar == null) {
            return new ppa("program_unavailable", "");
        }
        yoaVar.a = str2;
        yoaVar.b = null;
        yoaVar.e = 2;
        if (cqaVar.i) {
            objW = new ppa("program_unavailable", "");
        } else {
            String strD = cqa.d(new c(map2));
            i13 i13VarB = zif.b();
            wye.e(cqaVar.d, null, null, new er5(cqaVar, str2, strD, i13VarB, (jf3) null, 23), 3);
            objW = i13VarB.w(yoaVar);
        }
        if (objW != obj) {
            str3 = str2;
            rpaVar = (rpa) objW;
            if (rpaVar instanceof ppa) {
                Log.e("SecureExecutor", "secure_run " + str3 + " failed: " + ((ppa) rpaVar).a);
            }
            return rpaVar;
        }
        return obj;
    }

    public final int i() {
        Integer numV;
        String strD = ((t8) this.f.a).d("secure.program_version");
        return Math.max((strD == null || (numV = zob.v(10, strD)) == null) ? 0 : numV.intValue(), this.d);
    }

    public final void j(boolean z) {
        int i = this.y + 1;
        this.y = i;
        this.x = null;
        if (!z) {
            b();
        }
        String str = this.w;
        if (str == null) {
            return;
        }
        this.x = wye.e(this.m, null, null, new zoa(this.r, i, this, z, str, null), 3);
    }
}
