package com.stytch.sdk.b2b.magicLinks;

import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$EmailMagicLinksImpl", f = "B2BMagicLinksImpl.kt", l = {157}, m = "discoverySend")
public final class B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1 extends kf3 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ B2BMagicLinksImpl.EmailMagicLinksImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1(B2BMagicLinksImpl.EmailMagicLinksImpl emailMagicLinksImpl, jf3<? super B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1> jf3Var) {
        super(jf3Var);
        this.this$0 = emailMagicLinksImpl;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.discoverySend((B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters) null, this);
    }
}
