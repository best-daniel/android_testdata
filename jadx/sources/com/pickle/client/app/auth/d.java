package com.pickle.client.app.auth;

import defpackage.bk7;
import defpackage.hj7;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final /* synthetic */ int c = 0;
    public final bk7 a;
    public final hj7 b;

    static {
        MediaType mediaType = hj7.h;
    }

    public d(bk7 bk7Var, hj7 hj7Var) {
        this.a = bk7Var;
        this.b = hj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r9 == r5) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.g23 r8, defpackage.kf3 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.lh5
            if (r0 == 0) goto L13
            r0 = r9
            lh5 r0 = (defpackage.lh5) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            lh5 r0 = new lh5
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.a
            int r1 = r0.c
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mwc.g(r9)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            goto L5f
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            return r4
        L31:
            defpackage.mwc.g(r9)
            goto L4e
        L35:
            defpackage.mwc.g(r9)
            fv3 r9 = defpackage.q84.a
            yk5 r9 = defpackage.in7.a
            yk5 r9 = r9.f
            v83 r1 = new v83
            r6 = 26
            r1.<init>(r7, r8, r4, r6)
            r0.c = r3
            java.lang.Object r9 = defpackage.wye.g(r9, r1, r0)
            if (r9 != r5) goto L4e
            goto L5e
        L4e:
            java.lang.String r9 = (java.lang.String) r9
            cqb r8 = defpackage.cqb.a     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            hj7 r1 = r7.b     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            bk7 r7 = r7.a     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            r0.c = r2     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            java.lang.Object r9 = r8.b(r9, r1, r7, r0)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            if (r9 != r5) goto L5f
        L5e:
            return r5
        L5f:
            b26 r9 = (defpackage.b26) r9     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L62
            return r9
        L62:
            com.pickle.client.app.auth.GoogleSignInFailure$Failed r7 = com.pickle.client.app.auth.GoogleSignInFailure.Failed.b
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.app.auth.d.a(g23, kf3):java.lang.Object");
    }
}
