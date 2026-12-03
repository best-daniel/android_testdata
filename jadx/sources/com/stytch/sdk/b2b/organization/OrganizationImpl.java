package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.member.MemberAuthenticationFactor;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
import com.stytch.sdk.b2b.network.models.MemberSearchResponseData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.MfaMethods;
import com.stytch.sdk.b2b.network.models.MfaPolicy;
import com.stytch.sdk.b2b.network.models.OrganizationData;
import com.stytch.sdk.b2b.network.models.OrganizationDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationMemberDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationUpdateResponseData;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.lc;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.p93;
import defpackage.qj1;
import defpackage.qkb;
import defpackage.rr3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x25;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OrganizationImpl implements Organization {
    public static final int $stable = 8;
    private final StytchB2BApi.Organization api;
    private final List<Function1> callbacks;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final Organization.OrganizationMembers members;
    private final zkb onChange;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$1", f = "OrganizationImpl.kt", l = {50}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                zkb onChange = OrganizationImpl.this.getOnChange();
                final OrganizationImpl organizationImpl = OrganizationImpl.this;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.b2b.organization.OrganizationImpl.1.1
                    public final Object emit(StytchObjectInfo<OrganizationData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                        Iterator<T> it = organizationImpl.callbacks.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(stytchObjectInfo);
                        }
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((StytchObjectInfo<OrganizationData>) obj2, (jf3<? super iic>) jf3Var);
                    }
                };
                this.label = 1;
                Object objCollect = onChange.collect(x25Var, this);
                zh3 zh3Var = zh3.a;
                if (objCollect == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            rr3.d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$delete$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$delete$2", f = "OrganizationImpl.kt", l = {132}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new AnonymousClass2(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationDeleteResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Organization organization = OrganizationImpl.this.api;
                this.label = 1;
                obj = organization.deleteOrganization(this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            if (((StytchResult) obj) instanceof StytchResult.Success) {
                organizationImpl.sessionStorage.setOrganization$sdk_release(null);
                organizationImpl.sessionStorage.setMember$sdk_release(null);
                organizationImpl.sessionStorage.updateSession(null, null, null, null);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$delete$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$delete$3", f = "OrganizationImpl.kt", l = {143}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new AnonymousClass3(this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                OrganizationImpl organizationImpl = OrganizationImpl.this;
                this.label = 1;
                obj = organizationImpl.delete(this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$deleteCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$deleteCompletable$1", f = "OrganizationImpl.kt", l = {151}, m = "invokeSuspend")
    public static final class C00541 extends utb implements bb5 {
        int label;

        public C00541(jf3<? super C00541> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00541(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationDeleteResponseData>> jf3Var) {
            return ((C00541) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            this.label = 1;
            Object objDelete = organizationImpl.delete(this);
            zh3 zh3Var = zh3.a;
            return objDelete == zh3Var ? zh3Var : objDelete;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$get$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$get$2", f = "OrganizationImpl.kt", l = {64}, m = "invokeSuspend")
    public static final class C00552 extends utb implements bb5 {
        int label;

        public C00552(jf3<? super C00552> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00552(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationResponseData>> jf3Var) {
            return ((C00552) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Organization organization = OrganizationImpl.this.api;
                this.label = 1;
                obj = organization.getOrganization(this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            StytchResult stytchResult = (StytchResult) obj;
            if (stytchResult instanceof StytchResult.Success) {
                organizationImpl.sessionStorage.setOrganization$sdk_release(((OrganizationResponseData) ((StytchResult.Success) stytchResult).getValue()).getOrganization());
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$get$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$get$3", f = "OrganizationImpl.kt", l = {73}, m = "invokeSuspend")
    public static final class C00563 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00563(Function1 function1, jf3<? super C00563> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00563(this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00563) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                OrganizationImpl organizationImpl = OrganizationImpl.this;
                this.label = 1;
                obj = organizationImpl.get(this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$getCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$getCompletable$1", f = "OrganizationImpl.kt", l = {81}, m = "invokeSuspend")
    public static final class C00571 extends utb implements bb5 {
        int label;

        public C00571(jf3<? super C00571> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00571(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationResponseData>> jf3Var) {
            return ((C00571) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            this.label = 1;
            Object obj2 = organizationImpl.get(this);
            zh3 zh3Var = zh3.a;
            return obj2 == zh3Var ? zh3Var : obj2;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$update$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$update$2", f = "OrganizationImpl.kt", l = {89}, m = "invokeSuspend")
    public static final class C00592 extends utb implements bb5 {
        final /* synthetic */ Organization.UpdateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00592(Organization.UpdateOrganizationParameters updateOrganizationParameters, jf3<? super C00592> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00592(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationUpdateResponseData>> jf3Var) {
            return ((C00592) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objUpdateOrganization;
            C00592 c00592;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Organization organization = OrganizationImpl.this.api;
                String organizationName = this.$parameters.getOrganizationName();
                String organizationSlug = this.$parameters.getOrganizationSlug();
                String organizationLogoUrl = this.$parameters.getOrganizationLogoUrl();
                String ssoDefaultConnectionId = this.$parameters.getSsoDefaultConnectionId();
                SsoJitProvisioning ssoJitProvisioning = this.$parameters.getSsoJitProvisioning();
                List<String> ssoJitProvisioningAllowedConnections = this.$parameters.getSsoJitProvisioningAllowedConnections();
                List<String> emailAllowedDomains = this.$parameters.getEmailAllowedDomains();
                EmailJitProvisioning emailJitProvisioning = this.$parameters.getEmailJitProvisioning();
                EmailInvites emailInvites = this.$parameters.getEmailInvites();
                AuthMethods authMethods = this.$parameters.getAuthMethods();
                List<AllowedAuthMethods> allowedAuthMethods = this.$parameters.getAllowedAuthMethods();
                MfaMethods mfaMethods = this.$parameters.getMfaMethods();
                List<MfaMethod> allowedMfaMethods = this.$parameters.getAllowedMfaMethods();
                MfaPolicy mfaPolicy = this.$parameters.getMfaPolicy();
                List<String> rbacEmailImplicitRoleAssignments = this.$parameters.getRbacEmailImplicitRoleAssignments();
                this.label = 1;
                objUpdateOrganization = organization.updateOrganization(organizationName, organizationSlug, organizationLogoUrl, ssoDefaultConnectionId, ssoJitProvisioning, ssoJitProvisioningAllowedConnections, emailAllowedDomains, emailJitProvisioning, emailInvites, authMethods, allowedAuthMethods, mfaMethods, allowedMfaMethods, mfaPolicy, rbacEmailImplicitRoleAssignments, this);
                c00592 = this;
                zh3 zh3Var = zh3.a;
                if (objUpdateOrganization == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                c00592 = this;
                objUpdateOrganization = obj;
            }
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            StytchResult stytchResult = (StytchResult) objUpdateOrganization;
            if (stytchResult instanceof StytchResult.Success) {
                organizationImpl.sessionStorage.setOrganization$sdk_release(((OrganizationUpdateResponseData) ((StytchResult.Success) stytchResult).getValue()).getOrganization());
            }
            return objUpdateOrganization;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$update$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$update$3", f = "OrganizationImpl.kt", l = {117}, m = "invokeSuspend")
    public static final class C00603 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Organization.UpdateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00603(Organization.UpdateOrganizationParameters updateOrganizationParameters, Function1 function1, jf3<? super C00603> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateOrganizationParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00603(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00603) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                OrganizationImpl organizationImpl = OrganizationImpl.this;
                Organization.UpdateOrganizationParameters updateOrganizationParameters = this.$parameters;
                this.label = 1;
                obj = organizationImpl.update(updateOrganizationParameters, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$updateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$updateCompletable$1", f = "OrganizationImpl.kt", l = {127}, m = "invokeSuspend")
    public static final class C00611 extends utb implements bb5 {
        final /* synthetic */ Organization.UpdateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00611(Organization.UpdateOrganizationParameters updateOrganizationParameters, jf3<? super C00611> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OrganizationImpl.this.new C00611(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationUpdateResponseData>> jf3Var) {
            return ((C00611) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            OrganizationImpl organizationImpl = OrganizationImpl.this;
            Organization.UpdateOrganizationParameters updateOrganizationParameters = this.$parameters;
            this.label = 1;
            Object objUpdate = organizationImpl.update(updateOrganizationParameters, this);
            zh3 zh3Var = zh3.a;
            return objUpdate == zh3Var ? zh3Var : objUpdate;
        }
    }

    public OrganizationImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.Organization organization) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        organization.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = organization;
        this.callbacks = new ArrayList();
        this.onChange = qj1.h(new p93(b2BSessionStorage.getOrganizationFlow(), b2BSessionStorage.getLastValidatedAtFlow(), C00581.INSTANCE, 1), xh3Var, new qkb(Long.MAX_VALUE), StytchObjectInfo.Loading.INSTANCE);
        wye.e(xh3Var, null, null, new AnonymousClass1(null), 3);
        this.members = new OrganizationMembersImpl();
    }

    private static final /* synthetic */ Object onChange$stytchObjectMapper(OrganizationData organizationData, Date date, jf3<? super StytchObjectInfo<OrganizationData>> jf3Var) {
        return organizationData != null ? new StytchObjectInfo.Available(date, organizationData) : StytchObjectInfo.Unavailable.INSTANCE;
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public void delete(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public CompletableFuture<StytchResult<OrganizationDeleteResponseData>> deleteCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00541(null), 3));
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public void get(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00563(function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public CompletableFuture<StytchResult<OrganizationResponseData>> getCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00571(null), 3));
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public Organization.OrganizationMembers getMembers() {
        return this.members;
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public zkb getOnChange() {
        return this.onChange;
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public OrganizationData getSync() {
        return this.sessionStorage.getOrganization();
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public void onChange(Function1 function1) {
        function1.getClass();
        this.callbacks.add(function1);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public void update(Organization.UpdateOrganizationParameters updateOrganizationParameters, Function1 function1) {
        updateOrganizationParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00603(updateOrganizationParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public CompletableFuture<StytchResult<OrganizationUpdateResponseData>> updateCompletable(Organization.UpdateOrganizationParameters updateOrganizationParameters) {
        updateOrganizationParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00611(updateOrganizationParameters, null), 3));
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.organization.OrganizationImpl$onChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class C00581 extends lc implements Function3 {
        public static final C00581 INSTANCE = new C00581();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(OrganizationData organizationData, Date date, jf3<? super StytchObjectInfo<OrganizationData>> jf3Var) {
            if (organizationData != null) {
                return new StytchObjectInfo.Available(date, organizationData);
            }
            return StytchObjectInfo.Unavailable.INSTANCE;
        }
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public Object delete(jf3<? super StytchResult<OrganizationDeleteResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public Object get(jf3<? super StytchResult<OrganizationResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00552(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.organization.Organization
    public Object update(Organization.UpdateOrganizationParameters updateOrganizationParameters, jf3<? super StytchResult<OrganizationUpdateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00592(updateOrganizationParameters, null), jf3Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class OrganizationMembersImpl implements Organization.OrganizationMembers {
        public OrganizationMembersImpl() {
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void create(Organization.OrganizationMembers.CreateMemberParameters createMemberParameters, Function1 function1) {
            createMemberParameters.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$create$3(OrganizationImpl.this, createMemberParameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<MemberResponseCommonData>> createCompletable(Organization.OrganizationMembers.CreateMemberParameters createMemberParameters) {
            createMemberParameters.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$createCompletable$1(this, createMemberParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void delete(String str, Function1 function1) {
            str.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$delete$3(OrganizationImpl.this, str, function1, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<OrganizationMemberDeleteResponseData>> deleteCompletable(String str) {
            str.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$deleteCompletable$1(this, str, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void deleteMemberAuthenticationFactor(String str, MemberAuthenticationFactor memberAuthenticationFactor, Function1 function1) {
            str.getClass();
            memberAuthenticationFactor.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3(function1, OrganizationImpl.this, str, memberAuthenticationFactor, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<MemberResponseCommonData>> deleteMemberAuthenticationFactorCompletable(String str, MemberAuthenticationFactor memberAuthenticationFactor) {
            str.getClass();
            memberAuthenticationFactor.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1(this, str, memberAuthenticationFactor, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void reactivate(String str, Function1 function1) {
            str.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$reactivate$3(function1, OrganizationImpl.this, str, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<MemberResponseCommonData>> reactivateCompletable(String str) {
            str.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$reactivateCompletable$1(this, str, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void search(Organization.OrganizationMembers.SearchParameters searchParameters, Function1 function1) {
            searchParameters.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$search$3(function1, OrganizationImpl.this, searchParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<MemberSearchResponseData>> searchCompletable(Organization.OrganizationMembers.SearchParameters searchParameters) {
            searchParameters.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$searchCompletable$1(this, searchParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public void update(Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters, Function1 function1) {
            updateMemberParameters.getClass();
            function1.getClass();
            wye.e(OrganizationImpl.this.externalScope, OrganizationImpl.this.dispatchers.getUi(), null, new OrganizationImpl$OrganizationMembersImpl$update$3(function1, this, updateMemberParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public CompletableFuture<StytchResult<MemberResponseCommonData>> updateCompletable(Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters) {
            updateMemberParameters.getClass();
            return x09.a(wye.a(OrganizationImpl.this.externalScope, null, null, new OrganizationImpl$OrganizationMembersImpl$updateCompletable$1(this, updateMemberParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object update(Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$update$2(OrganizationImpl.this, updateMemberParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object create(Organization.OrganizationMembers.CreateMemberParameters createMemberParameters, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$create$2(OrganizationImpl.this, createMemberParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object delete(String str, jf3<? super StytchResult<OrganizationMemberDeleteResponseData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$delete$2(OrganizationImpl.this, str, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object reactivate(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$reactivate$2(OrganizationImpl.this, str, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object search(Organization.OrganizationMembers.SearchParameters searchParameters, jf3<? super StytchResult<MemberSearchResponseData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$search$2(OrganizationImpl.this, searchParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.organization.Organization.OrganizationMembers
        public Object deleteMemberAuthenticationFactor(String str, MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return wye.g(OrganizationImpl.this.dispatchers.getIo(), new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$2(memberAuthenticationFactor, OrganizationImpl.this, str, null), jf3Var);
        }
    }
}
