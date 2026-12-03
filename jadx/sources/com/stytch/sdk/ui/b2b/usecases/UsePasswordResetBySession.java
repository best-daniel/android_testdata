package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.SessionResetResponseData;
import com.stytch.sdk.b2b.passwords.Passwords;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.bb5;
import defpackage.fv3;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UsePasswordResetBySession {
    public static final int $stable = 8;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordResetBySession$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordResetBySession$invoke$1", f = "UsePasswordResetBySession.kt", l = {hc7.REQUEST_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordResetBySession$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordResetBySession$invoke$1$1", f = "UsePasswordResetBySession.kt", l = {hc7.TRACK_SUBSCRIBED_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00251 extends utb implements Function1 {
            int label;
            final /* synthetic */ UsePasswordResetBySession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00251(UsePasswordResetBySession usePasswordResetBySession, jf3<? super C00251> jf3Var) {
                super(1, jf3Var);
                this.this$0 = usePasswordResetBySession;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00251(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<SessionResetResponseData>> jf3Var) {
                return ((C00251) create(jf3Var)).invokeSuspend(iic.a);
            }

            @Override // defpackage.rp0
            public final Object invokeSuspend(Object obj) {
                String organizationId;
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
                Passwords passwords = StytchB2BClient.getPasswords();
                InternalOrganizationData activeOrganization = ((B2BUIState) this.this$0.state.getValue()).getActiveOrganization();
                if (activeOrganization == null || (organizationId = activeOrganization.getOrganizationId()) == null) {
                    organizationId = "";
                }
                Passwords.ResetBySessionParameters resetBySessionParameters = new Passwords.ResetBySessionParameters(organizationId, ((B2BUIState) this.this$0.state.getValue()).getPasswordState().getPassword(), this.this$0.productConfig.getLocale());
                this.label = 1;
                Object objResetBySession = passwords.resetBySession(resetBySessionParameters, (jf3<? super StytchResult<SessionResetResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objResetBySession == zh3Var ? zh3Var : objResetBySession;
            }
        }

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UsePasswordResetBySession.this.new AnonymousClass1(jf3Var);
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
                bb5 bb5Var = UsePasswordResetBySession.this.request;
                C00251 c00251 = new C00251(UsePasswordResetBySession.this, null);
                this.label = 1;
                Object objInvoke = bb5Var.invoke(c00251, this);
                zh3 zh3Var = zh3.a;
                if (objInvoke == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iic.a;
        }
    }

    public UsePasswordResetBySession(xh3 xh3Var, zkb zkbVar, StytchB2BProductConfig stytchB2BProductConfig, bb5 bb5Var) {
        xh3Var.getClass();
        zkbVar.getClass();
        stytchB2BProductConfig.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.productConfig = stytchB2BProductConfig;
        this.request = bb5Var;
    }

    public final void invoke() {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(null), 2);
    }
}
