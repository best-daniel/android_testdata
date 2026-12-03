package com.kakao.sdk.user;

import com.kakao.sdk.user.model.AccessTokenInfo;
import com.kakao.sdk.user.model.ScopeInfo;
import com.kakao.sdk.user.model.UserResponse;
import com.kakao.sdk.user.model.UserRevokedServiceTerms;
import com.kakao.sdk.user.model.UserServiceTerms;
import com.kakao.sdk.user.model.UserShippingAddresses;
import defpackage.ay4;
import defpackage.d75;
import defpackage.fi9;
import defpackage.iic;
import defpackage.sp8;
import defpackage.wb5;
import defpackage.x61;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface UserApi {
    @wb5("/v1/user/access_token_info")
    x61<AccessTokenInfo> accessTokenInfo();

    @wb5("/v1/user/check_access_token")
    x61<AccessTokenInfo> checkAccessToken();

    @sp8("/v1/user/logout")
    x61<iic> logout();

    @wb5("/v2/user/me")
    x61<UserResponse> me(@fi9("secure_resource") boolean z, @fi9("property_keys") String str);

    @d75
    @sp8("/v2/user/revoke/scopes")
    x61<ScopeInfo> revokeScopes(@ay4("scopes") String str);

    @d75
    @sp8("/v2/user/revoke/service_terms")
    x61<UserRevokedServiceTerms> revokeServiceTerms(@ay4("tags") String str);

    @wb5("/v2/user/scopes")
    x61<ScopeInfo> scopes(@fi9("scopes") String str);

    @wb5("/v2/user/service_terms")
    x61<UserServiceTerms> serviceTerms(@fi9("tags") String str, @fi9("result") String str2);

    @wb5("/v1/user/shipping_address")
    x61<UserShippingAddresses> shippingAddresses(@fi9("address_id") Long l, @fi9("from_updated_at") String str, @fi9("page_size") Integer num);

    @d75
    @sp8("/v1/user/signup")
    x61<iic> signup(@ay4("properties") c cVar);

    @sp8("/v1/user/unlink")
    x61<iic> unlink();

    @d75
    @sp8("/v1/user/update_profile")
    x61<iic> updateProfile(@ay4("properties") c cVar);
}
