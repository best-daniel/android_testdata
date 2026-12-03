package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.otp.OTP;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.MFASMSState;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.SetPostAuthScreen;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.data.UpdateMfaSmsState;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import defpackage.bb5;
import defpackage.ev9;
import defpackage.fv3;
import defpackage.gv9;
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
public final class UseOTPSMSSend {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseOTPSMSSend$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseOTPSMSSend$invoke$1", f = "UseOTPSMSSend.kt", l = {hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ boolean $isEnrolling;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseOTPSMSSend$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseOTPSMSSend$invoke$1$1", f = "UseOTPSMSSend.kt", l = {30}, m = "invokeSuspend")
        public static final class C00181 extends utb implements Function1 {
            int label;
            final /* synthetic */ UseOTPSMSSend this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00181(UseOTPSMSSend useOTPSMSSend, jf3<? super C00181> jf3Var) {
                super(1, jf3Var);
                this.this$0 = useOTPSMSSend;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00181(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<BasicData>> jf3Var) {
                return ((C00181) create(jf3Var)).invokeSuspend(iic.a);
            }

            @Override // defpackage.rp0
            public final Object invokeSuspend(Object obj) {
                String organizationId;
                String memberId;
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
                OTP.SMS sms = StytchB2BClient.getOtp().getSms();
                MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                if (mfaPrimaryInfoState == null || (organizationId = mfaPrimaryInfoState.getOrganizationId()) == null) {
                    organizationId = "";
                }
                MFAPrimaryInfoState mfaPrimaryInfoState2 = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                if (mfaPrimaryInfoState2 == null || (memberId = mfaPrimaryInfoState2.getMemberId()) == null) {
                    memberId = "";
                }
                OTP.SMS.SendParameters sendParameters = new OTP.SMS.SendParameters(organizationId, memberId, ((B2BUIState) this.this$0.state.getValue()).getPhoneNumberState().toE164(), this.this$0.productConfig.getLocale(), false, 0, 48, null);
                this.label = 1;
                Object objSend = sms.send(sendParameters, (jf3<? super StytchResult<BasicData>>) this);
                zh3 zh3Var = zh3.a;
                return objSend == zh3Var ? zh3Var : objSend;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$isEnrolling = z;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseOTPSMSSend.this.new AnonymousClass1(this.$isEnrolling, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            MFASMSState mFASMSState;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                bb5 bb5Var = UseOTPSMSSend.this.request;
                C00181 c00181 = new C00181(UseOTPSMSSend.this, null);
                this.label = 1;
                obj = bb5Var.invoke(c00181, this);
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
            Object obj2 = ((gv9) obj).a;
            UseOTPSMSSend useOTPSMSSend = UseOTPSMSSend.this;
            boolean z = this.$isEnrolling;
            if (!(obj2 instanceof ev9)) {
                Function1 function1 = useOTPSMSSend.dispatch;
                MFASMSState mfaSMSState = ((B2BUIState) useOTPSMSSend.state.getValue()).getMfaSMSState();
                if (mfaSMSState == null || (mFASMSState = MFASMSState.copy$default(mfaSMSState, z, true, null, null, 12, null)) == null) {
                    mFASMSState = new MFASMSState(z, true, null, null, 12, null);
                }
                function1.invoke(new UpdateMfaSmsState(mFASMSState));
                if (z) {
                    useOTPSMSSend.dispatch.invoke(new SetPostAuthScreen(Routes.Success.INSTANCE));
                }
                useOTPSMSSend.dispatch.invoke(new SetNextRoute(Routes.SMSOTPEntry.INSTANCE));
            }
            return iic.a;
        }
    }

    public UseOTPSMSSend(xh3 xh3Var, zkb zkbVar, Function1 function1, StytchB2BProductConfig stytchB2BProductConfig, bb5 bb5Var) {
        xh3Var.getClass();
        zkbVar.getClass();
        function1.getClass();
        stytchB2BProductConfig.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.dispatch = function1;
        this.productConfig = stytchB2BProductConfig;
        this.request = bb5Var;
    }

    public final void invoke(boolean z) {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(z, null), 2);
    }
}
