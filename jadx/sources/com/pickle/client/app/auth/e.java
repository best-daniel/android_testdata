package com.pickle.client.app.auth;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static final e a = new e();

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r11.a(r8, r9, r5, r12) == r4) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ki7 r8, java.lang.String r9, defpackage.hj7 r10, defpackage.bk7 r11, defpackage.kf3 r12) throws com.pickle.client.app.auth.IdentitySignInFailure.Unavailable, com.pickle.client.app.auth.IdentitySignInFailure.IdentityConflict, com.pickle.client.app.auth.IdentitySignInFailure.Failed {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.x16
            if (r0 == 0) goto L14
            r0 = r12
            x16 r0 = (defpackage.x16) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.d = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            x16 r0 = new x16
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r7 = r12.b
            int r0 = r12.d
            r1 = 2
            r2 = 1
            r3 = 0
            zh3 r4 = defpackage.zh3.a
            if (r0 == 0) goto L39
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2d
            defpackage.mwc.g(r7)
            goto L67
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            return r3
        L33:
            bk7 r11 = r12.a
            defpackage.mwc.g(r7)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            goto L4c
        L39:
            defpackage.mwc.g(r7)
            li7 r7 = new li7     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            r7.<init>(r8, r9)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            r12.a = r11     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            r12.d = r2     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            java.lang.Object r7 = r10.c(r7, r12)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            if (r7 != r4) goto L4c
            goto L66
        L4c:
            fk7 r7 = (defpackage.fk7) r7     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L8a
            boolean r8 = r7 instanceof defpackage.ck7
            if (r8 == 0) goto L6a
            ck7 r7 = (defpackage.ck7) r7
            mh6 r8 = r7.a
            ht9 r9 = r7.b
            double r5 = r7.c
            r12.a = r3
            r12.d = r1
            r7 = r11
            r10 = r5
            java.lang.Object r7 = r7.a(r8, r9, r10, r12)
            if (r7 != r4) goto L67
        L66:
            return r4
        L67:
            a26 r7 = defpackage.a26.a
            return r7
        L6a:
            boolean r8 = r7 instanceof defpackage.dk7
            if (r8 == 0) goto L78
            y16 r8 = new y16
            dk7 r7 = (defpackage.dk7) r7
            java.lang.String r7 = r7.a
            r8.<init>(r7)
            return r8
        L78:
            boolean r8 = r7 instanceof defpackage.ek7
            if (r8 == 0) goto L86
            z16 r8 = new z16
            ek7 r7 = (defpackage.ek7) r7
            yna r7 = r7.a
            r8.<init>(r7)
            return r8
        L86:
            defpackage.x21.d()
            return r3
        L8a:
            r0 = move-exception
            r7 = r0
            java.lang.String r8 = r7.a
            java.lang.String r9 = "identity_conflict"
            boolean r8 = defpackage.rg6.d(r8, r9)
            if (r8 != 0) goto La8
            java.lang.Integer r7 = r7.b
            if (r7 == 0) goto La5
            int r7 = r7.intValue()
            r8 = 503(0x1f7, float:7.05E-43)
            if (r7 != r8) goto La5
            com.pickle.client.app.auth.IdentitySignInFailure$Unavailable r7 = com.pickle.client.app.auth.IdentitySignInFailure.Unavailable.b
            goto Laa
        La5:
            com.pickle.client.app.auth.IdentitySignInFailure$Failed r7 = com.pickle.client.app.auth.IdentitySignInFailure.Failed.b
            goto Laa
        La8:
            com.pickle.client.app.auth.IdentitySignInFailure$IdentityConflict r7 = com.pickle.client.app.auth.IdentitySignInFailure.IdentityConflict.b
        Laa:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.app.auth.e.a(ki7, java.lang.String, hj7, bk7, kf3):java.lang.Object");
    }
}
