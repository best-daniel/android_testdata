package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.ch0;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.BaseViewModel$request$3", f = "BaseViewModel.kt", l = {42}, m = "invokeSuspend")
public final class BaseViewModel$request$3 extends utb implements bb5 {
    final /* synthetic */ Function1 $request;
    final /* synthetic */ boolean $shouldSetLoadingIndicator;
    int label;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$request$3(boolean z, BaseViewModel baseViewModel, Function1 function1, jf3<? super BaseViewModel$request$3> jf3Var) {
        super(2, jf3Var);
        this.$shouldSetLoadingIndicator = z;
        this.this$0 = baseViewModel;
        this.$request = function1;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new BaseViewModel$request$3(this.$shouldSetLoadingIndicator, this.this$0, this.$request, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super gv9> jf3Var) {
        return ((BaseViewModel$request$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objC;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            if (this.$shouldSetLoadingIndicator) {
                ch0.x(true, this.this$0);
            }
            Function1 function1 = this.$request;
            this.label = 1;
            obj = function1.invoke(this);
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
        StytchResult stytchResult = (StytchResult) obj;
        if (stytchResult instanceof StytchResult.Success) {
            if (this.$shouldSetLoadingIndicator) {
                ch0.x(false, this.this$0);
            }
            StytchResult.Success success = (StytchResult.Success) stytchResult;
            if (success.getValue() instanceof CommonAuthenticationData) {
                this.this$0.handleAuthenticationSuccessResponse((CommonAuthenticationData) success.getValue());
            }
            objC = success.getValue();
        } else {
            if (!(stytchResult instanceof StytchResult.Error)) {
                x21.d();
                return null;
            }
            if (this.$shouldSetLoadingIndicator) {
                ch0.x(false, this.this$0);
            }
            StytchResult.Error error = (StytchResult.Error) stytchResult;
            objC = ch0.c(this.this$0, new SetGenericError(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), error);
        }
        return new gv9(objC);
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        Object objC;
        if (this.$shouldSetLoadingIndicator) {
            ch0.x(true, this.this$0);
        }
        StytchResult stytchResult = (StytchResult) this.$request.invoke(this);
        if (stytchResult instanceof StytchResult.Success) {
            if (this.$shouldSetLoadingIndicator) {
                ch0.x(false, this.this$0);
            }
            StytchResult.Success success = (StytchResult.Success) stytchResult;
            if (success.getValue() instanceof CommonAuthenticationData) {
                this.this$0.handleAuthenticationSuccessResponse((CommonAuthenticationData) success.getValue());
            }
            objC = success.getValue();
        } else {
            if (!(stytchResult instanceof StytchResult.Error)) {
                x21.d();
                return null;
            }
            if (this.$shouldSetLoadingIndicator) {
                ch0.x(false, this.this$0);
            }
            StytchResult.Error error = (StytchResult.Error) stytchResult;
            objC = ch0.c(this.this$0, new SetGenericError(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), error);
        }
        return new gv9(objC);
    }
}
