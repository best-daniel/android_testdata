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
@kva(with = AuthErrorCauseSerializer.class)
public final class AuthErrorCause {
    private static final /* synthetic */ AuthErrorCause[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;

    @jva("access_denied")
    public static final AuthErrorCause AccessDenied;
    public static final Companion Companion;

    @jva("consent_required")
    public static final AuthErrorCause ConsentRequired;

    @jva("interaction_required")
    public static final AuthErrorCause InteractionRequired;

    @jva("invalid_client")
    public static final AuthErrorCause InvalidClient;

    @jva("invalid_grant")
    public static final AuthErrorCause InvalidGrant;

    @jva("invalid_request")
    public static final AuthErrorCause InvalidRequest;

    @jva("invalid_scope")
    public static final AuthErrorCause InvalidScope;

    @jva("login_required")
    public static final AuthErrorCause LoginRequired;

    @jva("misconfigured")
    public static final AuthErrorCause Misconfigured;

    @jva("server_error")
    public static final AuthErrorCause ServerError;

    @jva("unauthorized")
    public static final AuthErrorCause Unauthorized;

    @mic
    public static final AuthErrorCause Unknown;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) AuthErrorCause.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        AuthErrorCause authErrorCause = new AuthErrorCause("InvalidRequest", 0);
        InvalidRequest = authErrorCause;
        AuthErrorCause authErrorCause2 = new AuthErrorCause("InvalidClient", 1);
        InvalidClient = authErrorCause2;
        AuthErrorCause authErrorCause3 = new AuthErrorCause("InvalidScope", 2);
        InvalidScope = authErrorCause3;
        AuthErrorCause authErrorCause4 = new AuthErrorCause("InvalidGrant", 3);
        InvalidGrant = authErrorCause4;
        AuthErrorCause authErrorCause5 = new AuthErrorCause("Misconfigured", 4);
        Misconfigured = authErrorCause5;
        AuthErrorCause authErrorCause6 = new AuthErrorCause("Unauthorized", 5);
        Unauthorized = authErrorCause6;
        AuthErrorCause authErrorCause7 = new AuthErrorCause("AccessDenied", 6);
        AccessDenied = authErrorCause7;
        AuthErrorCause authErrorCause8 = new AuthErrorCause("ServerError", 7);
        ServerError = authErrorCause8;
        AuthErrorCause authErrorCause9 = new AuthErrorCause("LoginRequired", 8);
        LoginRequired = authErrorCause9;
        AuthErrorCause authErrorCause10 = new AuthErrorCause("ConsentRequired", 9);
        ConsentRequired = authErrorCause10;
        AuthErrorCause authErrorCause11 = new AuthErrorCause("InteractionRequired", 10);
        InteractionRequired = authErrorCause11;
        AuthErrorCause authErrorCause12 = new AuthErrorCause("Unknown", 11);
        Unknown = authErrorCause12;
        $VALUES = new AuthErrorCause[]{authErrorCause, authErrorCause2, authErrorCause3, authErrorCause4, authErrorCause5, authErrorCause6, authErrorCause7, authErrorCause8, authErrorCause9, authErrorCause10, authErrorCause11, authErrorCause12};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, AuthErrorCause$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static AuthErrorCause valueOf(String str) {
        return (AuthErrorCause) Enum.valueOf(AuthErrorCause.class, str);
    }

    public static AuthErrorCause[] values() {
        return (AuthErrorCause[]) $VALUES.clone();
    }
}
