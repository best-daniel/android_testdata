package com.kakao.sdk.auth;

import com.kakao.sdk.auth.model.AccessTokenResponse;
import com.kakao.sdk.auth.model.AgtResponse;
import com.kakao.sdk.auth.model.PrepareResponse;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.ay4;
import defpackage.d75;
import defpackage.sp8;
import defpackage.x61;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface AuthApi {
    @d75
    @sp8("api/agt")
    x61<AgtResponse> agt(@ay4("client_id") String str, @ay4("access_token") String str2);

    @d75
    @sp8("oauth/token")
    x61<AccessTokenResponse> issueAccessToken(@ay4("client_id") String str, @ay4("android_key_hash") String str2, @ay4("code") String str3, @ay4("redirect_uri") String str4, @ay4(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str5, @ay4("approval_type") String str6, @ay4("grant_type") String str7);

    @d75
    @sp8("oauth/authorize/prepare")
    x61<PrepareResponse> prepare(@ay4("client_id") String str, @ay4("settle_id") String str2, @ay4("sign_identify_items") String str3, @ay4("sign_data") String str4, @ay4("tx_id") String str5, @ay4("cert_type") String str6);

    @d75
    @sp8("oauth/token")
    x61<AccessTokenResponse> refreshToken(@ay4("client_id") String str, @ay4("android_key_hash") String str2, @ay4("refresh_token") String str3, @ay4("approval_type") String str4, @ay4("grant_type") String str5);
}
