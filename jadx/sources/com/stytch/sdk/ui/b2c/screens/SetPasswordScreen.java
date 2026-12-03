package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.etc;
import defpackage.fc9;
import defpackage.hp;
import defpackage.iic;
import defpackage.j48;
import defpackage.jkf;
import defpackage.ktc;
import defpackage.m0f;
import defpackage.ma5;
import defpackage.oe9;
import defpackage.og7;
import defpackage.oq3;
import defpackage.pb8;
import defpackage.ptc;
import defpackage.qc5;
import defpackage.qi3;
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.ub8;
import defpackage.ul5;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.yo9;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetPasswordScreen extends hp implements Parcelable {
    private final String token;
    public static final Parcelable.Creator<SetPasswordScreen> CREATOR = new Creator();
    public static final int $stable = 8;

    public SetPasswordScreen(String str) {
        str.getClass();
        this.token = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$5$lambda$4(SetPasswordScreenViewModel setPasswordScreenViewModel, SetPasswordScreen setPasswordScreen, StytchProductConfig stytchProductConfig) {
        SetPasswordScreenViewModel.onSubmit$default(setPasswordScreenViewModel, setPasswordScreen.token, stytchProductConfig.getSessionOptions(), null, 4, null);
        return iic.a;
    }

    public static /* synthetic */ SetPasswordScreen copy$default(SetPasswordScreen setPasswordScreen, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = setPasswordScreen.token;
        }
        return setPasswordScreen.copy(str);
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-22988517);
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) objK;
        StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        ktc ktcVarFactory = SetPasswordScreenViewModel.Companion.factory(authenticationActivity.getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(SetPasswordScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        qc5Var.q(false);
        SetPasswordScreenViewModel setPasswordScreenViewModel = (SetPasswordScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(setPasswordScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(-781491362);
        boolean zI = qc5Var.i(setPasswordScreenViewModel) | qc5Var.i(authenticationActivity) | qc5Var.i(pb8Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            objS = new SetPasswordScreen$Content$1$1(setPasswordScreenViewModel, authenticationActivity, pb8Var, null);
            qc5Var.o0(objS);
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        ApplicationUIState applicationUIState = (ApplicationUIState) y68VarB.getValue();
        qc5Var.e0(-781474822);
        boolean zI2 = qc5Var.i(pb8Var);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new SetPasswordScreen$Content$2$1(pb8Var);
            qc5Var.o0(objS2);
        }
        ma5 ma5Var = (ma5) objS2;
        qc5Var.q(false);
        qc5Var.e0(-781473140);
        boolean zI3 = qc5Var.i(setPasswordScreenViewModel);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new SetPasswordScreen$Content$3$1(setPasswordScreenViewModel);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        Function1 function1 = (Function1) ((xp6) objS3);
        qc5Var.e0(-781471032);
        boolean zI4 = qc5Var.i(setPasswordScreenViewModel);
        Object objS4 = qc5Var.S();
        if (zI4 || objS4 == j48Var) {
            objS4 = new SetPasswordScreen$Content$4$1(setPasswordScreenViewModel);
            qc5Var.o0(objS4);
        }
        Function1 function2 = (Function1) objS4;
        qc5Var.q(false);
        qc5Var.e0(-781469305);
        boolean zI5 = qc5Var.i(setPasswordScreenViewModel) | ((((i & 14) ^ 6) > 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(stytchProductConfig);
        Object objS5 = qc5Var.S();
        if (zI5 || objS5 == j48Var) {
            objS5 = new fc9(7, setPasswordScreenViewModel, this, stytchProductConfig);
            qc5Var.o0(objS5);
        }
        qc5Var.q(false);
        SetPasswordScreenKt.SetPasswordScreenComposable(applicationUIState, ma5Var, function1, function2, (ma5) objS5, qc5Var, 0);
        qc5Var.q(false);
    }

    public final String component1() {
        return this.token;
    }

    public final SetPasswordScreen copy(String str) {
        str.getClass();
        return new SetPasswordScreen(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetPasswordScreen) && rg6.d(this.token, ((SetPasswordScreen) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return oe9.m("SetPasswordScreen(token=", this.token, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.token);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SetPasswordScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SetPasswordScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SetPasswordScreen(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SetPasswordScreen[] newArray(int i) {
            return new SetPasswordScreen[i];
        }
    }
}
