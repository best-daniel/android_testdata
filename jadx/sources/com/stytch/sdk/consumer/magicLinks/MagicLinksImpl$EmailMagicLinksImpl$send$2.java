package com.stytch.sdk.consumer.magicLinks;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.BasicData;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$EmailMagicLinksImpl$send$2", f = "MagicLinksImpl.kt", l = {122, 134}, m = "invokeSuspend")
public final class MagicLinksImpl$EmailMagicLinksImpl$send$2 extends utb implements bb5 {
    final /* synthetic */ MagicLinks.EmailMagicLinks.Parameters $parameters;
    int label;
    final /* synthetic */ MagicLinksImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicLinksImpl$EmailMagicLinksImpl$send$2(MagicLinksImpl magicLinksImpl, MagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super MagicLinksImpl$EmailMagicLinksImpl$send$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = magicLinksImpl;
        this.$parameters = parameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new MagicLinksImpl$EmailMagicLinksImpl$send$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
        return ((MagicLinksImpl$EmailMagicLinksImpl$send$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007f, code lost:
    
        if (r0 == r11) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c8, code lost:
    
        if (r0 == r11) goto L21;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$EmailMagicLinksImpl$send$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
