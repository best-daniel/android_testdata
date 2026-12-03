package com.pickle.client.app.auth;

import android.content.Context;
import defpackage.bk7;
import defpackage.cf3;
import defpackage.f6f;
import defpackage.fv3;
import defpackage.hj7;
import defpackage.jkf;
import defpackage.q84;
import defpackage.qkf;
import defpackage.ut3;
import defpackage.x21;
import defpackage.xrb;
import defpackage.zwa;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public final bk7 a;
    public final hj7 b;
    public final Context c;
    public final String d;
    public final boolean e;
    public final cf3 f;

    public i(Context context, zwa zwaVar, bk7 bk7Var, hj7 hj7Var) {
        String str;
        zwaVar.getClass();
        this.a = bk7Var;
        this.b = hj7Var;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.c = applicationContext;
        int iOrdinal = zwaVar.ordinal();
        if (iOrdinal == 0) {
            str = "2011952821";
        } else if (iOrdinal == 1) {
            str = "2011952423";
        } else {
            if (iOrdinal != 2) {
                x21.d();
                throw null;
            }
            str = "2011952451";
        }
        String str2 = str.length() > 0 ? str : null;
        this.d = str2;
        this.e = str2 != null;
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.f = qkf.a(jkf.u(xrbVarB, ut3.c));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0099, code lost:
    
        if (r15 == r11) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.g23 r14, defpackage.kf3 r15) throws com.pickle.client.app.auth.IdentitySignInFailure.Unavailable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.l47
            if (r0 == 0) goto L14
            r0 = r15
            l47 r0 = (defpackage.l47) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.d = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            l47 r0 = new l47
            r0.<init>(r13, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.b
            int r0 = r6.d
            r7 = 17
            r8 = 3
            cf3 r9 = r13.f
            r1 = 2
            r2 = 1
            r10 = 0
            zh3 r11 = defpackage.zh3.a
            if (r0 == 0) goto L45
            if (r0 == r2) goto L3f
            if (r0 != r1) goto L39
            java.lang.String r14 = r6.a
            defpackage.mwc.g(r15)     // Catch: java.lang.Throwable -> L35
            goto L9c
        L35:
            r0 = move-exception
            r15 = r0
            goto La8
        L39:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r13)
            return r10
        L3f:
            java.lang.String r14 = r6.a
            defpackage.mwc.g(r15)
            goto L65
        L45:
            defpackage.mwc.g(r15)
            java.lang.String r15 = r13.d
            if (r15 == 0) goto Lb1
            fv3 r0 = defpackage.q84.a
            yk5 r0 = defpackage.in7.a
            yk5 r0 = r0.f
            ib3 r3 = new ib3
            r3.<init>(r13, r14, r15, r10)
            r6.a = r15
            r6.d = r2
            java.lang.Object r14 = defpackage.wye.g(r0, r3, r6)
            if (r14 != r11) goto L62
            goto L9b
        L62:
            r12 = r15
            r15 = r14
            r14 = r12
        L65:
            com.linecorp.linesdk.auth.LineLoginResult r15 = (com.linecorp.linesdk.auth.LineLoginResult) r15
            v37 r0 = r15.a     // Catch: java.lang.Throwable -> L35
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L77
            if (r0 == r2) goto L74
            com.pickle.client.app.auth.IdentitySignInFailure$Failed r15 = com.pickle.client.app.auth.IdentitySignInFailure.Failed.b     // Catch: java.lang.Throwable -> L35
            throw r15     // Catch: java.lang.Throwable -> L35
        L74:
            com.pickle.client.app.auth.IdentitySignInFailure$Cancelled r15 = com.pickle.client.app.auth.IdentitySignInFailure.Cancelled.b     // Catch: java.lang.Throwable -> L35
            throw r15     // Catch: java.lang.Throwable -> L35
        L77:
            com.linecorp.linesdk.LineIdToken r15 = r15.d     // Catch: java.lang.Throwable -> L35
            if (r15 == 0) goto L7f
            java.lang.String r15 = r15.a     // Catch: java.lang.Throwable -> L35
            r3 = r15
            goto L80
        L7f:
            r3 = r10
        L80:
            if (r3 == 0) goto La5
            int r15 = r3.length()     // Catch: java.lang.Throwable -> L35
            if (r15 == 0) goto La5
            r15 = r1
            com.pickle.client.app.auth.e r1 = com.pickle.client.app.auth.e.a     // Catch: java.lang.Throwable -> L35
            ki7 r2 = defpackage.ki7.LINE     // Catch: java.lang.Throwable -> L35
            hj7 r4 = r13.b     // Catch: java.lang.Throwable -> L35
            bk7 r5 = r13.a     // Catch: java.lang.Throwable -> L35
            r6.a = r14     // Catch: java.lang.Throwable -> L35
            r6.d = r15     // Catch: java.lang.Throwable -> L35
            java.lang.Object r15 = r1.a(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L35
            if (r15 != r11) goto L9c
        L9b:
            return r11
        L9c:
            vp3 r0 = new vp3
            r0.<init>(r13, r14, r10, r7)
            defpackage.wye.e(r9, r10, r10, r0, r8)
            return r15
        La5:
            com.pickle.client.app.auth.IdentitySignInFailure$Failed r15 = com.pickle.client.app.auth.IdentitySignInFailure.Failed.b     // Catch: java.lang.Throwable -> L35
            throw r15     // Catch: java.lang.Throwable -> L35
        La8:
            vp3 r0 = new vp3
            r0.<init>(r13, r14, r10, r7)
            defpackage.wye.e(r9, r10, r10, r0, r8)
            throw r15
        Lb1:
            com.pickle.client.app.auth.IdentitySignInFailure$Unavailable r13 = com.pickle.client.app.auth.IdentitySignInFailure.Unavailable.b
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.app.auth.i.a(g23, kf3):java.lang.Object");
    }
}
