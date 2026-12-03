package com.stytch.sdk.consumer.magicLinks;

import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$EmailMagicLinksImpl", f = "MagicLinksImpl.kt", l = {67}, m = "loginOrCreate")
public final class MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1 extends kf3 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MagicLinksImpl.EmailMagicLinksImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1(MagicLinksImpl.EmailMagicLinksImpl emailMagicLinksImpl, jf3<? super MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1> jf3Var) {
        super(jf3Var);
        this.this$0 = emailMagicLinksImpl;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loginOrCreate((MagicLinks.EmailMagicLinks.Parameters) null, this);
    }
}
