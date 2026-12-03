package com.kakao.sdk.common.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.jva;
import defpackage.kva;
import defpackage.mic;
import defpackage.tob;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva(with = AppsErrorCauseSerializer.class)
public final class AppsErrorCause {
    private static final /* synthetic */ AppsErrorCause[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;

    @jva("KAE204")
    public static final AppsErrorCause AccountTermsError;

    @jva("KAE105")
    public static final AppsErrorCause AppChannelNotConnected;

    @jva("KAE104")
    public static final AppsErrorCause AppKeyTypeError;

    @jva("KAE102")
    public static final AppsErrorCause AppScopeError;

    @jva("KAE101")
    public static final AppsErrorCause AppTypeError;

    @jva("KAE201")
    public static final AppsErrorCause AuthError;
    public static final Companion Companion;

    @jva("KAE006")
    public static final AppsErrorCause IllegalStateChannel;

    @jva("KAE001")
    public static final AppsErrorCause InternalServerError;

    @jva("KAE005")
    public static final AppsErrorCause InvalidChannel;

    @jva("KAE003")
    public static final AppsErrorCause InvalidParameter;

    @jva("KAE002")
    public static final AppsErrorCause InvalidRequest;

    @jva("KAE203")
    public static final AppsErrorCause InvalidScope;

    @jva("KAE206")
    public static final AppsErrorCause InvalidShippingAddressId;

    @jva("KAE205")
    public static final AppsErrorCause LoginRequired;

    @jva("KAE202")
    public static final AppsErrorCause NotRegisteredUser;

    @jva("KAE103")
    public static final AppsErrorCause PermissionError;

    @jva("KAE004")
    public static final AppsErrorCause TimeExpired;

    @mic
    public static final AppsErrorCause Unknown;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) AppsErrorCause.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        AppsErrorCause appsErrorCause = new AppsErrorCause("InternalServerError", 0);
        InternalServerError = appsErrorCause;
        AppsErrorCause appsErrorCause2 = new AppsErrorCause("InvalidRequest", 1);
        InvalidRequest = appsErrorCause2;
        AppsErrorCause appsErrorCause3 = new AppsErrorCause("InvalidParameter", 2);
        InvalidParameter = appsErrorCause3;
        AppsErrorCause appsErrorCause4 = new AppsErrorCause("TimeExpired", 3);
        TimeExpired = appsErrorCause4;
        AppsErrorCause appsErrorCause5 = new AppsErrorCause("InvalidChannel", 4);
        InvalidChannel = appsErrorCause5;
        AppsErrorCause appsErrorCause6 = new AppsErrorCause("IllegalStateChannel", 5);
        IllegalStateChannel = appsErrorCause6;
        AppsErrorCause appsErrorCause7 = new AppsErrorCause("AppTypeError", 6);
        AppTypeError = appsErrorCause7;
        AppsErrorCause appsErrorCause8 = new AppsErrorCause("AppScopeError", 7);
        AppScopeError = appsErrorCause8;
        AppsErrorCause appsErrorCause9 = new AppsErrorCause("PermissionError", 8);
        PermissionError = appsErrorCause9;
        AppsErrorCause appsErrorCause10 = new AppsErrorCause("AppKeyTypeError", 9);
        AppKeyTypeError = appsErrorCause10;
        AppsErrorCause appsErrorCause11 = new AppsErrorCause("AppChannelNotConnected", 10);
        AppChannelNotConnected = appsErrorCause11;
        AppsErrorCause appsErrorCause12 = new AppsErrorCause("AuthError", 11);
        AuthError = appsErrorCause12;
        AppsErrorCause appsErrorCause13 = new AppsErrorCause("NotRegisteredUser", 12);
        NotRegisteredUser = appsErrorCause13;
        AppsErrorCause appsErrorCause14 = new AppsErrorCause("InvalidScope", 13);
        InvalidScope = appsErrorCause14;
        AppsErrorCause appsErrorCause15 = new AppsErrorCause("AccountTermsError", 14);
        AccountTermsError = appsErrorCause15;
        AppsErrorCause appsErrorCause16 = new AppsErrorCause("LoginRequired", 15);
        LoginRequired = appsErrorCause16;
        AppsErrorCause appsErrorCause17 = new AppsErrorCause("InvalidShippingAddressId", 16);
        InvalidShippingAddressId = appsErrorCause17;
        AppsErrorCause appsErrorCause18 = new AppsErrorCause("Unknown", 17);
        Unknown = appsErrorCause18;
        $VALUES = new AppsErrorCause[]{appsErrorCause, appsErrorCause2, appsErrorCause3, appsErrorCause4, appsErrorCause5, appsErrorCause6, appsErrorCause7, appsErrorCause8, appsErrorCause9, appsErrorCause10, appsErrorCause11, appsErrorCause12, appsErrorCause13, appsErrorCause14, appsErrorCause15, appsErrorCause16, appsErrorCause17, appsErrorCause18};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, AppsErrorCause$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static AppsErrorCause valueOf(String str) {
        return (AppsErrorCause) Enum.valueOf(AppsErrorCause.class, str);
    }

    public static AppsErrorCause[] values() {
        return (AppsErrorCause[]) $VALUES.clone();
    }
}
