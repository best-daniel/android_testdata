package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.member.MemberAuthenticationFactor;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2", f = "OrganizationImpl.kt", l = {204, 205, 207}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2 extends utb implements bb5 {
    final /* synthetic */ MemberAuthenticationFactor $authenticationFactor;
    final /* synthetic */ String $memberId;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2(MemberAuthenticationFactor memberAuthenticationFactor, OrganizationImpl organizationImpl, String str, jf3<? super OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2> jf3Var) {
        super(2, jf3Var);
        this.$authenticationFactor = memberAuthenticationFactor;
        this.this$0 = organizationImpl;
        this.$memberId = str;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2(this.$authenticationFactor, this.this$0, this.$memberId, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7 == r5) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r7 == r5) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r7 == r5) goto L30;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.label
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L20
            if (r0 == r4) goto L1c
            if (r0 == r3) goto L18
            if (r0 != r2) goto L12
            defpackage.mwc.g(r7)
            goto L72
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r1
        L18:
            defpackage.mwc.g(r7)
            goto L54
        L1c:
            defpackage.mwc.g(r7)
            goto L3c
        L20:
            defpackage.mwc.g(r7)
            com.stytch.sdk.b2b.member.MemberAuthenticationFactor r7 = r6.$authenticationFactor
            boolean r0 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.MfaPhoneNumber
            zh3 r5 = defpackage.zh3.a
            if (r0 == 0) goto L3f
            com.stytch.sdk.b2b.organization.OrganizationImpl r7 = r6.this$0
            com.stytch.sdk.b2b.network.StytchB2BApi$Organization r7 = com.stytch.sdk.b2b.organization.OrganizationImpl.access$getApi$p(r7)
            java.lang.String r0 = r6.$memberId
            r6.label = r4
            java.lang.Object r7 = r7.deleteOrganizationMemberMFAPhoneNumber(r0, r6)
            if (r7 != r5) goto L3c
            goto L71
        L3c:
            com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
            return r7
        L3f:
            boolean r0 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.MfaTOTP
            if (r0 == 0) goto L57
            com.stytch.sdk.b2b.organization.OrganizationImpl r7 = r6.this$0
            com.stytch.sdk.b2b.network.StytchB2BApi$Organization r7 = com.stytch.sdk.b2b.organization.OrganizationImpl.access$getApi$p(r7)
            java.lang.String r0 = r6.$memberId
            r6.label = r3
            java.lang.Object r7 = r7.deleteOrganizationMemberMFATOTP(r0, r6)
            if (r7 != r5) goto L54
            goto L71
        L54:
            com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
            return r7
        L57:
            boolean r7 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.Password
            if (r7 == 0) goto L75
            com.stytch.sdk.b2b.organization.OrganizationImpl r7 = r6.this$0
            com.stytch.sdk.b2b.network.StytchB2BApi$Organization r7 = com.stytch.sdk.b2b.organization.OrganizationImpl.access$getApi$p(r7)
            com.stytch.sdk.b2b.member.MemberAuthenticationFactor r0 = r6.$authenticationFactor
            com.stytch.sdk.b2b.member.MemberAuthenticationFactor$Password r0 = (com.stytch.sdk.b2b.member.MemberAuthenticationFactor.Password) r0
            java.lang.String r0 = r0.getId()
            r6.label = r2
            java.lang.Object r7 = r7.deleteOrganizationMemberPassword(r0, r6)
            if (r7 != r5) goto L72
        L71:
            return r5
        L72:
            com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
            return r7
        L75:
            defpackage.x21.d()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
