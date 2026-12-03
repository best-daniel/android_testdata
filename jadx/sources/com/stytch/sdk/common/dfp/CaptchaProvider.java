package com.stytch.sdk.common.dfp;

import defpackage.jf3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface CaptchaProvider {
    Object executeRecaptcha(jf3<? super String> jf3Var);

    boolean getCaptchaIsConfigured();
}
