package com.stytch.sdk.b2b.passwords;

import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$DiscoveryImpl", f = "PasswordsImpl.kt", l = {322}, m = "authenticate")
public final class PasswordsImpl$DiscoveryImpl$authenticate$1 extends kf3 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PasswordsImpl.DiscoveryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordsImpl$DiscoveryImpl$authenticate$1(PasswordsImpl.DiscoveryImpl discoveryImpl, jf3<? super PasswordsImpl$DiscoveryImpl$authenticate$1> jf3Var) {
        super(jf3Var);
        this.this$0 = discoveryImpl;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.authenticate((Passwords.Discovery.AuthenticateParameters) null, this);
    }
}
