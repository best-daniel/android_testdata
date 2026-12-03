package com.kakao.sdk.common.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.kva;
import defpackage.l53;
import defpackage.tob;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public abstract class KakaoSdkError extends RuntimeException {
    private final String msg;
    public static final Companion Companion = new Companion();
    private static final ex6 $cachedSerializer$delegate = tob.c(d17.a, KakaoSdkError$Companion$$cachedSerializer$delegate$1.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) KakaoSdkError.$cachedSerializer$delegate.getValue();
        }
    }

    public /* synthetic */ KakaoSdkError(String str, int i) {
        this.msg = str;
    }

    public static final void c(KakaoSdkError kakaoSdkError, l53 l53Var, SerialDescriptor serialDescriptor) {
        l53Var.getClass();
        l53Var.q(serialDescriptor, 0, kakaoSdkError.b());
    }

    public String b() {
        return this.msg;
    }

    public KakaoSdkError(String str) {
        super(str);
        this.msg = str;
    }
}
