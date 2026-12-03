package com.stytch.sdk.common.errors;

import defpackage.x40;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAPIErrorKt {
    private static final Set<StytchAPIErrorType> UNRECOVERABLE_ERRORS = x40.O(new StytchAPIErrorType[]{StytchAPIErrorType.UNAUTHORIZED_CREDENTIALS, StytchAPIErrorType.USER_UNAUTHENTICATED, StytchAPIErrorType.INVALID_SECRET_AUTHENTICATION, StytchAPIErrorType.SESSION_NOT_FOUND});
}
