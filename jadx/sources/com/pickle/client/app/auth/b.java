package com.pickle.client.app.auth;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends utb implements bb5 {
    public int a;
    public final /* synthetic */ GoogleOAuthActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(GoogleOAuthActivity googleOAuthActivity, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = googleOAuthActivity;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new b(this.b, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r15 == r5) goto L26;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws com.pickle.client.app.auth.GoogleSignInFailure.Unavailable, com.pickle.client.app.auth.GoogleSignInFailure.Failed {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.app.auth.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
