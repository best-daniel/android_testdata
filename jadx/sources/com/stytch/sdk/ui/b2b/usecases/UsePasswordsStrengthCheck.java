package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.StrengthCheckResponseData;
import com.stytch.sdk.b2b.passwords.Passwords;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.UpdatePasswordState;
import com.stytch.sdk.ui.shared.data.PasswordState;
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
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UsePasswordsStrengthCheck {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final Function3 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordsStrengthCheck$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordsStrengthCheck$invoke$1", f = "UsePasswordsStrengthCheck.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UsePasswordsStrengthCheck$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UsePasswordsStrengthCheck$invoke$1$1", f = "UsePasswordsStrengthCheck.kt", l = {hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00261 extends utb implements Function1 {
            int label;
            final /* synthetic */ UsePasswordsStrengthCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00261(UsePasswordsStrengthCheck usePasswordsStrengthCheck, jf3<? super C00261> jf3Var) {
                super(1, jf3Var);
                this.this$0 = usePasswordsStrengthCheck;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00261(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var) {
                return ((C00261) create(jf3Var)).invokeSuspend(iic.a);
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
                Passwords passwords = StytchB2BClient.getPasswords();
                Passwords.StrengthCheckParameters strengthCheckParameters = new Passwords.StrengthCheckParameters(((B2BUIState) this.this$0.state.getValue()).getEmailState().getEmailAddress(), ((B2BUIState) this.this$0.state.getValue()).getPasswordState().getPassword());
                this.label = 1;
                Object objStrengthCheck = passwords.strengthCheck(strengthCheckParameters, (jf3<? super StytchResult<StrengthCheckResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objStrengthCheck == zh3Var ? zh3Var : objStrengthCheck;
            }
        }

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UsePasswordsStrengthCheck.this.new AnonymousClass1(jf3Var);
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
                Function3 function3 = UsePasswordsStrengthCheck.this.request;
                Boolean bool = Boolean.FALSE;
                C00261 c00261 = new C00261(UsePasswordsStrengthCheck.this, null);
                this.label = 1;
                obj = function3.invoke(bool, c00261, this);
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
            UsePasswordsStrengthCheck usePasswordsStrengthCheck = UsePasswordsStrengthCheck.this;
            if (!(obj2 instanceof ev9)) {
                usePasswordsStrengthCheck.dispatch.invoke(new UpdatePasswordState(usePasswordsStrengthCheck.toPasswordState((StrengthCheckResponseData) obj2, ((B2BUIState) usePasswordsStrengthCheck.state.getValue()).getPasswordState())));
            }
            return iic.a;
        }
    }

    public UsePasswordsStrengthCheck(xh3 xh3Var, zkb zkbVar, Function1 function1, Function3 function3) {
        xh3Var.getClass();
        zkbVar.getClass();
        function1.getClass();
        function3.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
        this.dispatch = function1;
        this.request = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PasswordState toPasswordState(StrengthCheckResponseData strengthCheckResponseData, PasswordState passwordState) {
        boolean validPassword = strengthCheckResponseData.getValidPassword();
        return PasswordState.copy$default(passwordState, null, null, strengthCheckResponseData.getBreachedPassword(), new Feedback(strengthCheckResponseData.getZxcvbnFeedback().getSuggestions(), strengthCheckResponseData.getZxcvbnFeedback().getWarning(), strengthCheckResponseData.getLudsFeedback()), strengthCheckResponseData.getScore(), validPassword, null, null, 195, null);
    }

    public final void invoke() {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(null), 2);
    }
}
