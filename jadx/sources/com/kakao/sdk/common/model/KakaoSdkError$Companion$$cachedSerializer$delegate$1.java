package com.kakao.sdk.common.model;

import defpackage.hka;
import defpackage.ma5;
import defpackage.mv6;
import defpackage.vp6;
import defpackage.yo9;
import java.lang.annotation.Annotation;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class KakaoSdkError$Companion$$cachedSerializer$delegate$1 extends mv6 implements ma5 {
    public static final KakaoSdkError$Companion$$cachedSerializer$delegate$1 INSTANCE = new KakaoSdkError$Companion$$cachedSerializer$delegate$1(0);

    @Override // defpackage.ma5
    public final Object invoke() {
        return new hka("com.kakao.sdk.common.model.KakaoSdkError", yo9.a(KakaoSdkError.class), new vp6[]{yo9.a(ApiError.class), yo9.a(AppsError.class), yo9.a(AuthError.class)}, new KSerializer[]{ApiError$$serializer.INSTANCE, AppsError$$serializer.INSTANCE, AuthError$$serializer.INSTANCE}, new Annotation[0]);
    }
}
