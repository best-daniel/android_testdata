package com.stytch.sdk.common.network;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.extensions.ThrowableExtKt;
import defpackage.bb5;
import defpackage.fv3;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SafeApiCallKt {

    /* JADX INFO: renamed from: com.stytch.sdk.common.network.SafeApiCallKt$safeApiCall$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.network.SafeApiCallKt$safeApiCall$2", f = "SafeApiCall.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Function1 $apiCall;
        final /* synthetic */ ma5 $assertInitialized;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ma5 ma5Var, Function1 function1, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$assertInitialized = ma5Var;
            this.$apiCall = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$assertInitialized, this.$apiCall, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<? extends T1>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            try {
                if (i == 0) {
                    mwc.g(obj);
                    this.$assertInitialized.invoke();
                    Function1 function1 = this.$apiCall;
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
                return new StytchResult.Success(((StytchDataResponse) obj).getData$sdk_release());
            } catch (Throwable th) {
                return new StytchResult.Error(ThrowableExtKt.toStytchError(th));
            }
        }
    }

    public static final <T1, T extends StytchDataResponse<T1>> Object safeApiCall(ma5 ma5Var, Function1 function1, jf3<? super StytchResult<? extends T1>> jf3Var) {
        fv3 fv3Var = q84.a;
        return wye.g(ut3.c, new AnonymousClass2(ma5Var, function1, null), jf3Var);
    }
}
