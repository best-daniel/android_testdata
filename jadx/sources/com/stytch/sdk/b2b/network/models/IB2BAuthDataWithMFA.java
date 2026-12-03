package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.models.CommonAuthenticationData;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface IB2BAuthDataWithMFA extends CommonAuthenticationData {
    String getIntermediateSessionToken();

    MemberData getMember();

    boolean getMemberAuthenticated();

    String getMemberId();

    B2BSessionData getMemberSession();

    MFARequired getMfaRequired();

    OrganizationData getOrganization();

    PrimaryRequired getPrimaryRequired();

    @Override // com.stytch.sdk.common.network.models.CommonAuthenticationData
    String getSessionJwt();

    @Override // com.stytch.sdk.common.network.models.CommonAuthenticationData
    String getSessionToken();
}
