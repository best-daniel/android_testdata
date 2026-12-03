package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.TOTPCreateResponseData;
import com.stytch.sdk.b2b.totp.TOTP;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.extensions.ThrowableExtKt;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.MFATOTPState;
import com.stytch.sdk.ui.b2b.data.TOTPEnrollmentState;
import com.stytch.sdk.ui.b2b.data.UpdateMfaTotpState;
import defpackage.bb5;
import defpackage.ev9;
import defpackage.fv3;
import defpackage.gv9;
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
public final class UseTOTPCreate {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseTOTPCreate$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseTOTPCreate$invoke$1", f = "UseTOTPCreate.kt", l = {31}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseTOTPCreate$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseTOTPCreate$invoke$1$1", f = "UseTOTPCreate.kt", l = {ConstantsKt.CODE_CHALLENGE_BYTE_COUNT}, m = "invokeSuspend")
        public static final class C00301 extends utb implements Function1 {
            int label;
            final /* synthetic */ UseTOTPCreate this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00301(UseTOTPCreate useTOTPCreate, jf3<? super C00301> jf3Var) {
                super(1, jf3Var);
                this.this$0 = useTOTPCreate;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00301(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
                return ((C00301) create(jf3Var)).invokeSuspend(iic.a);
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
                TOTP totp = StytchB2BClient.getTotp();
                MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                if (mfaPrimaryInfoState == null || (organizationId = mfaPrimaryInfoState.getOrganizationId()) == null) {
                    organizationId = "";
                }
                MFAPrimaryInfoState mfaPrimaryInfoState2 = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
                if (mfaPrimaryInfoState2 == null || (memberId = mfaPrimaryInfoState2.getMemberId()) == null) {
                    memberId = "";
                }
                TOTP.CreateParameters createParameters = new TOTP.CreateParameters(organizationId, memberId, null, 4, null);
                this.label = 1;
                Object objCreate = totp.create(createParameters, (jf3<? super StytchResult<TOTPCreateResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objCreate == zh3Var ? zh3Var : objCreate;
            }
        }

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseTOTPCreate.this.new AnonymousClass1(jf3Var);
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
                UseTOTPCreate.this.dispatch.invoke(new UpdateMfaTotpState(new MFATOTPState(true, false, null, null, 14, null)));
                bb5 bb5Var = UseTOTPCreate.this.request;
                C00301 c00301 = new C00301(UseTOTPCreate.this, null);
                this.label = 1;
                obj = bb5Var.invoke(c00301, this);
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
            UseTOTPCreate useTOTPCreate = UseTOTPCreate.this;
            if (!(obj2 instanceof ev9)) {
                TOTPCreateResponseData tOTPCreateResponseData = (TOTPCreateResponseData) obj2;
                useTOTPCreate.dispatch.invoke(new UpdateMfaTotpState(new MFATOTPState(false, true, null, new TOTPEnrollmentState(tOTPCreateResponseData.getSecret(), tOTPCreateResponseData.getQrCode(), tOTPCreateResponseData.getRecoveryCodes()), 4, null)));
            }
            UseTOTPCreate useTOTPCreate2 = UseTOTPCreate.this;
            Throwable thA = gv9.a(obj2);
            if (thA != null) {
                useTOTPCreate2.dispatch.invoke(new UpdateMfaTotpState(new MFATOTPState(false, false, ThrowableExtKt.toStytchError(thA), null)));
            }
            return iic.a;
        }
    }

    public UseTOTPCreate(xh3 xh3Var, zkb zkbVar, Function1 function1, bb5 bb5Var) {
        xh3Var.getClass();
        zkbVar.getClass();
        function1.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.dispatch = function1;
        this.request = bb5Var;
    }

    public final void invoke() {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(null), 2);
    }
}
