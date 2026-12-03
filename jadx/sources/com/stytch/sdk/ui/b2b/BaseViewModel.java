package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.b2b.network.models.IB2BAuthData;
import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.HandleStepUpAuthentication;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import defpackage.bb5;
import defpackage.etc;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.wye;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class BaseViewModel extends etc {
    public static final int $stable = 8;
    private final bb5 dispatchAction;
    private final zkb state;

    public BaseViewModel(zkb zkbVar, bb5 bb5Var) {
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
        this.dispatchAction = bb5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends CommonAuthenticationData> void handleAuthenticationSuccessResponse(T t) {
        if (t instanceof IB2BAuthData) {
            dispatch$sdk_release(new SetNextRoute(((B2BUIState) this.state.getValue()).getPostAuthScreen()));
        } else if (t instanceof IB2BAuthDataWithMFA) {
            dispatch$sdk_release(new HandleStepUpAuthentication((IB2BAuthDataWithMFA) t));
        }
    }

    /* JADX INFO: renamed from: request-0E7RQCE$sdk_release$$forInline, reason: not valid java name */
    private final <T> Object m37request0E7RQCE$sdk_release$$forInline(boolean z, Function1 function1, jf3<? super gv9> jf3Var) {
        fv3 fv3Var = q84.a;
        return ((gv9) wye.g(ut3.c, new BaseViewModel$request$3(z, this, function1, null), jf3Var)).a;
    }

    /* JADX INFO: renamed from: request-gIAlu-s$sdk_release$$forInline, reason: not valid java name */
    private final <T> Object m38requestgIAlus$sdk_release$$forInline(Function1 function1, jf3<? super gv9> jf3Var) {
        fv3 fv3Var = q84.a;
        return ((gv9) wye.g(ut3.c, new BaseViewModel$request$3(true, this, function1, null), jf3Var)).a;
    }

    public final void dispatch$sdk_release(B2BUIAction b2BUIAction) {
        b2BUIAction.getClass();
        wye.e(nof.c(this), null, null, new BaseViewModel$dispatch$1(this, b2BUIAction, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: request-0E7RQCE$sdk_release, reason: not valid java name */
    public final <T> Object m39request0E7RQCE$sdk_release(boolean z, Function1 function1, jf3<? super gv9> jf3Var) {
        BaseViewModel$request$2 baseViewModel$request$2;
        if (jf3Var instanceof BaseViewModel$request$2) {
            baseViewModel$request$2 = (BaseViewModel$request$2) jf3Var;
            int i = baseViewModel$request$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseViewModel$request$2.label = i - Integer.MIN_VALUE;
            } else {
                baseViewModel$request$2 = new BaseViewModel$request$2(this, jf3Var);
            }
        } else {
            baseViewModel$request$2 = new BaseViewModel$request$2(this, jf3Var);
        }
        Object objG = baseViewModel$request$2.result;
        int i2 = baseViewModel$request$2.label;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            BaseViewModel$request$3 baseViewModel$request$3 = new BaseViewModel$request$3(z, this, function1, null);
            baseViewModel$request$2.label = 1;
            objG = wye.g(ut3Var, baseViewModel$request$3, baseViewModel$request$2);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        return ((gv9) objG).a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: request-gIAlu-s$sdk_release, reason: not valid java name */
    public final <T> Object m40requestgIAlus$sdk_release(Function1 function1, jf3<? super gv9> jf3Var) {
        BaseViewModel$request$1 baseViewModel$request$1;
        if (jf3Var instanceof BaseViewModel$request$1) {
            baseViewModel$request$1 = (BaseViewModel$request$1) jf3Var;
            int i = baseViewModel$request$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseViewModel$request$1.label = i - Integer.MIN_VALUE;
            } else {
                baseViewModel$request$1 = new BaseViewModel$request$1(this, jf3Var);
            }
        } else {
            baseViewModel$request$1 = new BaseViewModel$request$1(this, jf3Var);
        }
        Object objG = baseViewModel$request$1.result;
        int i2 = baseViewModel$request$1.label;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            BaseViewModel$request$3 baseViewModel$request$3 = new BaseViewModel$request$3(true, this, function1, null);
            baseViewModel$request$1.label = 1;
            objG = wye.g(ut3Var, baseViewModel$request$3, baseViewModel$request$1);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        return ((gv9) objG).a;
    }
}
