package com.kakao.sdk.common.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.kva;
import defpackage.tob;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva(with = ApiErrorCauseSerializer.class)
public enum ApiErrorCause {
    InternalError(-1),
    IllegalParams(-2),
    UnsupportedApi(-3),
    BlockedAccount(-4),
    PermissionDenied(-5),
    DeprecatedApi(-9),
    ApiLimitExceeded(-10),
    BlockedApp(-12),
    SuspendedApp(-13),
    NotRegisteredUser(-101),
    AlreadyRegisteredUser(-102),
    AccountDoesNotExist(-103),
    PropertyKeyDoesNotExist(-201),
    AppDoesNotExist(-301),
    InvalidToken(-401),
    InsufficientScope(-402),
    RequiredAgeVerification(-405),
    UnderAgeLimit(-406),
    SigningIsNotCompleted(-421),
    InvalidTransaction(-422),
    TransactionHasExpired(-423),
    NotTalkUser(-501),
    NotFriend(-502),
    UserDeviceUnsupported(-504),
    TalkMessageDisabled(-530),
    TalkSendMessageMonthlyLimitExceed(-531),
    TalkSendMessageDailyLimitExceed(-532),
    ImageUploadSizeExceeded(-602),
    ServerTimeOut(-603),
    ImageMaxUploadCountExceed(-606),
    DeveloperDoesNotExist(-903),
    UnderMaintenance(-9798),
    Unknown(Integer.MAX_VALUE);

    private final int errorCode;
    public static final Companion Companion = new Companion();
    private static final ex6 $cachedSerializer$delegate = tob.c(d17.a, ApiErrorCause$Companion$$cachedSerializer$delegate$1.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) ApiErrorCause.$cachedSerializer$delegate.getValue();
        }
    }

    ApiErrorCause(int i) {
        this.errorCode = i;
    }

    public final int b() {
        return this.errorCode;
    }
}
