package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Organization$createOrganizationMember$2", f = "StytchB2BApi.kt", l = {397}, m = "invokeSuspend")
public final class StytchB2BApi$Organization$createOrganizationMember$2 extends utb implements Function1 {
    final /* synthetic */ Boolean $createMemberAsPending;
    final /* synthetic */ String $emailAddress;
    final /* synthetic */ Boolean $isBreakGlass;
    final /* synthetic */ Boolean $mfaEnrolled;
    final /* synthetic */ String $mfaPhoneNumber;
    final /* synthetic */ String $name;
    final /* synthetic */ List<String> $roles;
    final /* synthetic */ Map<String, Object> $untrustedMetadata;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$Organization$createOrganizationMember$2(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map, Boolean bool3, List<String> list, jf3<? super StytchB2BApi$Organization$createOrganizationMember$2> jf3Var) {
        super(1, jf3Var);
        this.$emailAddress = str;
        this.$name = str2;
        this.$isBreakGlass = bool;
        this.$mfaEnrolled = bool2;
        this.$mfaPhoneNumber = str3;
        this.$untrustedMetadata = map;
        this.$createMemberAsPending = bool3;
        this.$roles = list;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Organization$createOrganizationMember$2(this.$emailAddress, this.$name, this.$isBreakGlass, this.$mfaEnrolled, this.$mfaPhoneNumber, this.$untrustedMetadata, this.$createMemberAsPending, this.$roles, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.Organizations.CreateMemberResponse> jf3Var) {
        return ((StytchB2BApi$Organization$createOrganizationMember$2) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        StytchB2BApiService apiService$sdk_release = StytchB2BApi.INSTANCE.getApiService$sdk_release();
        B2BRequests.Organization.CreateMemberRequest createMemberRequest = new B2BRequests.Organization.CreateMemberRequest(this.$emailAddress, this.$name, this.$isBreakGlass, this.$mfaEnrolled, this.$mfaPhoneNumber, this.$untrustedMetadata, this.$createMemberAsPending, this.$roles);
        this.label = 1;
        Object objCreateMember = apiService$sdk_release.createMember(createMemberRequest, this);
        zh3 zh3Var = zh3.a;
        return objCreateMember == zh3Var ? zh3Var : objCreateMember;
    }
}
