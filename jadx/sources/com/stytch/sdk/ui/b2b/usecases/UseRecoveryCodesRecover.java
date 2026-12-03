package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRecoverResponseData;
import com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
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
public final class UseRecoveryCodesRecover {
    public static final int $stable = 8;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseRecoveryCodesRecover$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseRecoveryCodesRecover$invoke$1", f = "UseRecoveryCodesRecover.kt", l = {hc7.REQUEST_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $recoveryCode;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseRecoveryCodesRecover$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseRecoveryCodesRecover$invoke$1$1", f = "UseRecoveryCodesRecover.kt", l = {hc7.TRACK_SUBSCRIBED_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00271 extends utb implements Function1 {
            final /* synthetic */ String $recoveryCode;
            int label;
            final /* synthetic */ UseRecoveryCodesRecover this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00271(UseRecoveryCodesRecover useRecoveryCodesRecover, String str, jf3<? super C00271> jf3Var) {
                super(1, jf3Var);
                this.this$0 = useRecoveryCodesRecover;
                this.$recoveryCode = str;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00271(this.this$0, this.$recoveryCode, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var) {
                return ((C00271) create(jf3Var)).invokeSuspend(iic.a);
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
                RecoveryCodes recoveryCodes = StytchB2BClient.getRecoveryCodes();
                MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                String str = "";
                if (mfaPrimaryInfoState == null || (organizationId = mfaPrimaryInfoState.getOrganizationId()) == null) {
                    organizationId = "";
                }
                MFAPrimaryInfoState mfaPrimaryInfoState2 = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                if (mfaPrimaryInfoState2 != null && (memberId = mfaPrimaryInfoState2.getMemberId()) != null) {
                    str = memberId;
                }
                RecoveryCodes.RecoverParameters recoverParameters = new RecoveryCodes.RecoverParameters(organizationId, str, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes(), this.$recoveryCode);
                this.label = 1;
                Object objRecover = recoveryCodes.recover(recoverParameters, (jf3<? super StytchResult<RecoveryCodeRecoverResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objRecover == zh3Var ? zh3Var : objRecover;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$recoveryCode = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseRecoveryCodesRecover.this.new AnonymousClass1(this.$recoveryCode, jf3Var);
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
                bb5 bb5Var = UseRecoveryCodesRecover.this.request;
                C00271 c00271 = new C00271(UseRecoveryCodesRecover.this, this.$recoveryCode, null);
                this.label = 1;
                Object objInvoke = bb5Var.invoke(c00271, this);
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

    public UseRecoveryCodesRecover(xh3 xh3Var, zkb zkbVar, StytchB2BProductConfig stytchB2BProductConfig, bb5 bb5Var) {
        xh3Var.getClass();
        zkbVar.getClass();
        stytchB2BProductConfig.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.productConfig = stytchB2BProductConfig;
        this.request = bb5Var;
    }

    public final void invoke(String str) {
        str.getClass();
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(str, null), 2);
    }
}
