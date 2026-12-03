package defpackage;

import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ds4 {
    public static final List s = kv2.n(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    public static final MediaType t;
    public final HttpUrl a;
    public final v6 b;
    public final xh3 c;
    public ekb d;
    public int e;
    public double f;
    public double g;
    public volatile RealCall h;
    public volatile Response i;
    public ekb j;
    public boolean k;
    public a73 l;
    public yy m;
    public wy n;
    public final d6 o;
    public final as4 p;
    public final cs4 q;
    public final wr4 r;

    static {
        kp9 kp9Var = MediaType.d;
        t = MediaType.Companion.a("application/json");
    }

    public ds4(HttpUrl httpUrl, bk7 bk7Var, cf3 cf3Var) {
        httpUrl.getClass();
        bk7Var.getClass();
        cf3Var.getClass();
        this.a = httpUrl;
        this.b = bk7Var;
        this.c = cf3Var;
        jf3 jf3Var = null;
        this.o = new d6(2, jf3Var, 8);
        this.p = new as4(this, null);
        int i = 0;
        this.q = new cs4(this, jf3Var, i);
        this.r = new wr4(i);
    }

    public static Object a(Response response, bs4 bs4Var) {
        ef8 ef8Var = ef8.b;
        fv3 fv3Var = q84.a;
        ut3 ut3Var = ut3.c;
        ef8Var.getClass();
        Object objG = wye.g(jkf.u(ef8Var, ut3Var), new n6(response, null, 4), bs4Var);
        return objG == zh3.a ? objG : iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bc, blocks: (B:25:0x0089, B:27:0x0091, B:28:0x0098, B:19:0x005c, B:21:0x0066, B:30:0x009e, B:32:0x00b1, B:35:0x00b8), top: B:45:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:25:0x0089, B:27:0x0091, B:28:0x0098, B:19:0x005c, B:21:0x0066, B:30:0x009e, B:32:0x00b1, B:35:0x00b8), top: B:45:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:25:0x0089, B:27:0x0091, B:28:0x0098, B:19:0x005c, B:21:0x0066, B:30:0x009e, B:32:0x00b1, B:35:0x00b8), top: B:45:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[Catch: Exception -> 0x00bc, LOOP:0: B:28:0x0098->B:35:0x00b8, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bc, blocks: (B:25:0x0089, B:27:0x0091, B:28:0x0098, B:19:0x005c, B:21:0x0066, B:30:0x009e, B:32:0x00b1, B:35:0x00b8), top: B:45:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:45:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(okhttp3.Response r12, defpackage.xh3 r13, defpackage.kf3 r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.b(okhttp3.Response, xh3, kf3):java.lang.Object");
    }

    public final void c(xwa xwaVar, xh3 xh3Var) {
        jp6 jp6VarH;
        String strE;
        jp6 jp6VarH2;
        Double dC;
        yy yyVar;
        String str = xwaVar.a;
        String str2 = xwaVar.b;
        if (str.equals("account")) {
            jp6.Companion.getClass();
            k8 k8VarE = s21.e(ep6.b(str2));
            if (k8VarE == null || (yyVar = this.m) == null) {
                return;
            }
            yyVar.invoke(k8VarE);
            return;
        }
        if (!str.equals("stream")) {
            a73 a73Var = this.l;
            if (a73Var != null) {
                a73Var.invoke(str, zob.j(str2));
                return;
            }
            return;
        }
        jp6.Companion.getClass();
        jp6 jp6VarB = ep6.b(str2);
        if (jp6VarB == null || (jp6VarH = jp6VarB.h("stream_id")) == null || (strE = jp6VarH.e()) == null || (jp6VarH2 = jp6VarB.h("expires_in")) == null || (dC = jp6VarH2.c()) == null) {
            return;
        }
        double dDoubleValue = dC.doubleValue();
        ekb ekbVar = this.j;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.j = wye.e(xh3Var, null, null, new l9(this, strE, dDoubleValue, (jf3) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (r10 == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r9, defpackage.kf3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.yr4
            if (r0 == 0) goto L13
            r0 = r10
            yr4 r0 = (defpackage.yr4) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            yr4 r0 = new yr4
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.a
            int r1 = r0.c
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mwc.g(r10)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            goto L96
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r4
        L31:
            defpackage.mwc.g(r10)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            goto L84
        L35:
            defpackage.mwc.g(r10)
            int r10 = okhttp3.RequestBody.a
            hp6 r10 = new hp6
            ip6 r1 = new ip6
            r1.<init>(r9)
            java.lang.String r9 = "stream_id"
            java.util.Map r9 = java.util.Collections.singletonMap(r9, r1)
            r9.getClass()
            r10.<init>(r9)
            byte[] r9 = r10.a()
            okhttp3.MediaType r10 = defpackage.ds4.t
            r1 = 6
            okhttp3.RequestBody$Companion$toRequestBody$3 r9 = okhttp3.RequestBody.Companion.a(r1, r10, r9)
            okhttp3.Request$Builder r10 = new okhttp3.Request$Builder
            r10.<init>()
            okhttp3.HttpUrl r1 = r8.a
            okhttp3.HttpUrl$Builder r1 = r1.f()
            java.lang.String r6 = "api/events/authorization"
            r7 = 0
            r1.c(r6, r7)
            okhttp3.HttpUrl r1 = r1.e()
            r10.a = r1
            java.lang.String r1 = "POST"
            r10.b(r1, r9)
            okhttp3.Request r9 = new okhttp3.Request
            r9.<init>(r10)
            cs4 r8 = r8.q     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            r0.c = r3     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            java.lang.Object r10 = r8.invoke(r9, r0)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            if (r10 != r5) goto L84
            goto L95
        L84:
            okhttp3.Response r10 = (okhttp3.Response) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            bg3 r8 = new bg3     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            r9 = 23
            r8.<init>(r9)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            r0.c = r2     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            java.lang.Object r10 = defpackage.s6.c(r10, r8, r0)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            if (r10 != r5) goto L96
        L95:
            return r5
        L96:
            java.lang.Double r10 = (java.lang.Double) r10     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> L9a
            return r10
        L99:
            return r4
        L9a:
            r8 = move-exception
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.d(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r14 == r6) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0071 -> B:13:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r11, double r12, defpackage.kf3 r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof defpackage.zr4
            if (r0 == 0) goto L13
            r0 = r14
            zr4 r0 = (defpackage.zr4) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            zr4 r0 = new zr4
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.d
            int r1 = r0.f
            r2 = 4627730092099895296(0x4039000000000000, double:25.0)
            r4 = 2
            r5 = 1
            zh3 r6 = defpackage.zh3.a
            if (r1 == 0) goto L43
            if (r1 == r5) goto L39
            if (r1 != r4) goto L32
            double r11 = r0.b
            java.lang.String r13 = r0.a
            defpackage.mwc.g(r14)
            r7 = r11
        L30:
            r11 = r13
            goto L74
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r10)
            r10 = 0
            return r10
        L39:
            double r11 = r0.c
            double r7 = r0.b
            java.lang.String r13 = r0.a
            defpackage.mwc.g(r14)
            goto L65
        L43:
            defpackage.mwc.g(r14)
            r14 = r0
            r0 = r12
        L48:
            double r7 = r12 - r2
            java.lang.Double r9 = new java.lang.Double
            r9.<init>(r7)
            r14.a = r11
            r14.b = r0
            r14.c = r12
            r14.f = r5
            d6 r7 = r10.o
            java.lang.Object r7 = r7.invoke(r9, r14)
            if (r7 != r6) goto L60
            goto L73
        L60:
            r7 = r12
            r13 = r11
            r11 = r7
            r7 = r0
            r0 = r14
        L65:
            r0.a = r13
            r0.b = r7
            r0.c = r11
            r0.f = r4
            java.lang.Object r14 = r10.d(r13, r0)
            if (r14 != r6) goto L30
        L73:
            return r6
        L74:
            java.lang.Double r14 = (java.lang.Double) r14
            if (r14 == 0) goto L84
            double r12 = r14.doubleValue()
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 > 0) goto L81
            goto L84
        L81:
            r14 = r0
            r0 = r7
            goto L48
        L84:
            iic r10 = defpackage.iic.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.e(java.lang.String, double, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f2 A[Catch: all -> 0x0070, PHI: r0 r5 r11 r12 r13
      0x01f2: PHI (r0v56 java.lang.Object) = (r0v16 java.lang.Object), (r0v1 java.lang.Object) binds: [B:99:0x01ee, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r5v15 int) = (r5v8 int), (r5v25 int) binds: [B:99:0x01ee, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r11v21 int) = (r11v7 int), (r11v31 int) binds: [B:99:0x01ee, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r12v15 oo9) = (r12v6 oo9), (r12v24 oo9) binds: [B:99:0x01ee, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01f2: PHI (r13v13 ??) = (r13v21 ??), (r13v22 ??) binds: [B:99:0x01ee, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0070, blocks: (B:25:0x006b, B:101:0x01f2, B:98:0x01cf), top: B:191:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:106:0x020a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0211  */
    /* JADX WARN: Code duplicated, block: B:189:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[PHI: r5 r11 r12 r13 r14
      0x0080: PHI (r5v7 int) = (r5v9 int), (r5v24 int) binds: [B:96:0x01cb, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r11v6 int) = (r11v8 int), (r11v30 int) binds: [B:96:0x01cb, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r12v5 int) = (r12v7 int), (r12v21 int) binds: [B:96:0x01cb, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r13v4 oo9) = (r13v6 oo9), (r13v19 oo9) binds: [B:96:0x01cb, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r14v3 ??) = (r14v18 ??), (r14v19 ??) binds: [B:96:0x01cb, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f A[Catch: Exception -> 0x009a, TRY_ENTER, TryCatch #3 {Exception -> 0x009a, blocks: (B:84:0x016f, B:87:0x018c, B:34:0x0095), top: B:195:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x018a  */
    /* JADX WARN: Code duplicated, block: B:87:0x018c A[Catch: Exception -> 0x009a, PHI: r0 r5 r11 r12 r13 r14
      0x018c: PHI (r0v17 java.lang.Object) = (r0v45 java.lang.Object), (r0v1 java.lang.Object) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r5v9 int) = (r5v10 int), (r5v23 int) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r11v8 int) = (r11v15 int), (r11v29 int) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r12v7 int) = (r12v10 int), (r12v20 int) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r13v6 oo9) = (r13v8 oo9), (r13v18 oo9) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r14v4 ??) = (r14v16 ??), (r14v17 ??) binds: [B:85:0x0188, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x009a, blocks: (B:84:0x016f, B:87:0x018c, B:34:0x0095), top: B:195:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v20, types: [okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v5, types: [okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r14v5, types: [okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [okhttp3.Request$Builder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x01ee -> B:101:0x01f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.kf3 r21) {
        /*
            Method dump skipped, instruction units count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.f(kf3):java.lang.Object");
    }

    public final void g() {
        if (this.d != null) {
            return;
        }
        this.e = 0;
        this.d = wye.e(this.c, null, null, new cs4(this, null, 1), 3);
    }

    public final void h() {
        ekb ekbVar = this.d;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.d = null;
        this.k = false;
        RealCall realCall = this.h;
        Response response = this.i;
        this.h = null;
        this.i = null;
        if (realCall != null) {
            realCall.cancel();
        } else if (response != null) {
            xh3 xh3Var = this.c;
            fv3 fv3Var = q84.a;
            wye.e(xh3Var, ut3.c, null, new n6(response, jf3Var, 5), 2);
        }
    }
}
