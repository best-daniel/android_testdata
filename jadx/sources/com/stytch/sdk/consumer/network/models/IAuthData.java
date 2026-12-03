package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.CommonAuthenticationData;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface IAuthData extends CommonAuthenticationData {
    SessionData getSession();

    @Override // com.stytch.sdk.common.network.models.CommonAuthenticationData
    String getSessionJwt();

    @Override // com.stytch.sdk.common.network.models.CommonAuthenticationData
    String getSessionToken();

    UserData getUser();
}
