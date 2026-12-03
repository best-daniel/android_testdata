package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetLoading;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.bb5;
import defpackage.ev9;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseSendCorrectPasswordReset {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final xh3 scope;
    private final zkb state;
    private final UseNonMemberPasswordReset useNonMemberPasswordReset;
    private final UsePasswordDiscoveryResetByEmailStart usePasswordDiscoveryResetByEmailStart;
    private final UsePasswordResetByEmailStart usePasswordResetByEmailStart;
    private final UseSearchMember useSearchMember;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseSendCorrectPasswordReset$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseSendCorrectPasswordReset$invoke$1", f = "UseSendCorrectPasswordReset.kt", l = {38}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $organizationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$organizationId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseSendCorrectPasswordReset.this.new AnonymousClass1(this.$organizationId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objM90invoke0E7RQCE;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UseSearchMember useSearchMember = UseSendCorrectPasswordReset.this.getUseSearchMember();
                String emailAddress = ((B2BUIState) UseSendCorrectPasswordReset.this.state.getValue()).getEmailState().getEmailAddress();
                String str = this.$organizationId;
                this.label = 1;
                objM90invoke0E7RQCE = useSearchMember.m90invoke0E7RQCE(emailAddress, str, this);
                zh3 zh3Var = zh3.a;
                if (objM90invoke0E7RQCE == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objM90invoke0E7RQCE = ((gv9) obj).a;
            }
            UseSendCorrectPasswordReset useSendCorrectPasswordReset = UseSendCorrectPasswordReset.this;
            if (!(objM90invoke0E7RQCE instanceof ev9)) {
                useSendCorrectPasswordReset.dispatch.invoke(new SetLoading(false));
                if (((B2BSearchMemberResponseData) objM90invoke0E7RQCE).getMember() != null) {
                    useSendCorrectPasswordReset.getUsePasswordResetByEmailStart().invoke();
                } else {
                    useSendCorrectPasswordReset.getUseNonMemberPasswordReset().invoke();
                }
            }
            UseSendCorrectPasswordReset useSendCorrectPasswordReset2 = UseSendCorrectPasswordReset.this;
            if (gv9.a(objM90invoke0E7RQCE) != null) {
                useSendCorrectPasswordReset2.dispatch.invoke(new SetLoading(false));
            }
            return iic.a;
        }
    }

    public UseSendCorrectPasswordReset(xh3 xh3Var, zkb zkbVar, Function1 function1, StytchB2BProductConfig stytchB2BProductConfig, bb5 bb5Var, bb5 bb5Var2) {
        xh3Var.getClass();
        zkbVar.getClass();
        function1.getClass();
        stytchB2BProductConfig.getClass();
        bb5Var.getClass();
        bb5Var2.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.dispatch = function1;
        this.useSearchMember = new UseSearchMember(bb5Var);
        this.usePasswordResetByEmailStart = new UsePasswordResetByEmailStart(xh3Var, zkbVar, function1, stytchB2BProductConfig, bb5Var2);
        this.useNonMemberPasswordReset = new UseNonMemberPasswordReset(xh3Var, zkbVar, function1, stytchB2BProductConfig, bb5Var2);
        this.usePasswordDiscoveryResetByEmailStart = new UsePasswordDiscoveryResetByEmailStart(xh3Var, zkbVar, stytchB2BProductConfig, function1, bb5Var2);
    }

    public final UseNonMemberPasswordReset getUseNonMemberPasswordReset() {
        return this.useNonMemberPasswordReset;
    }

    public final UsePasswordDiscoveryResetByEmailStart getUsePasswordDiscoveryResetByEmailStart() {
        return this.usePasswordDiscoveryResetByEmailStart;
    }

    public final UsePasswordResetByEmailStart getUsePasswordResetByEmailStart() {
        return this.usePasswordResetByEmailStart;
    }

    public final UseSearchMember getUseSearchMember() {
        return this.useSearchMember;
    }

    public final void invoke() {
        this.dispatch.invoke(new SetLoading(true));
        InternalOrganizationData activeOrganization = ((B2BUIState) this.state.getValue()).getActiveOrganization();
        String organizationId = activeOrganization != null ? activeOrganization.getOrganizationId() : null;
        if (organizationId == null) {
            this.usePasswordDiscoveryResetByEmailStart.invoke();
        } else {
            wye.e(this.scope, null, null, new AnonymousClass1(organizationId, null), 3);
        }
    }
}
