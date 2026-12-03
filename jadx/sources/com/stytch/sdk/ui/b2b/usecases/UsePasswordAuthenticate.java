package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.PasswordsAuthenticateResponseData;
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
public final class UsePasswordAuthenticate {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate$invoke$1", f = "UsePasswordAuthenticate.kt", l = {hc7.ROOM_MOVED_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate$invoke$1$1", f = "UsePasswordAuthenticate.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00191 extends utb implements Function1 {
            int label;
            final /* synthetic */ UsePasswordAuthenticate this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00191(UsePasswordAuthenticate usePasswordAuthenticate, jf3<? super C00191> jf3Var) {
                super(1, jf3Var);
                this.this$0 = usePasswordAuthenticate;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00191(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var) {
                return ((C00191) create(jf3Var)).invokeSuspend(iic.a);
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
                Passwords.AuthParameters authParameters = new Passwords.AuthParameters(organizationId, ((B2BUIState) this.this$0.state.getValue()).getEmailState().getEmailAddress(), ((B2BUIState) this.this$0.state.getValue()).getPasswordState().getPassword(), this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes(), null, 16, null);
                this.label = 1;
                Object objAuthenticate = passwords.authenticate(authParameters, (jf3<? super StytchResult<PasswordsAuthenticateResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
            }
        }

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UsePasswordAuthenticate.this.new AnonymousClass1(jf3Var);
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
                bb5 bb5Var = UsePasswordAuthenticate.this.request;
                C00191 c00191 = new C00191(UsePasswordAuthenticate.this, null);
                this.label = 1;
                Object objInvoke = bb5Var.invoke(c00191, this);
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

    public UsePasswordAuthenticate(xh3 xh3Var, zkb zkbVar, Function1 function1, StytchB2BProductConfig stytchB2BProductConfig, bb5 bb5Var) {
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

    public final void invoke() {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(null), 2);
    }
}
