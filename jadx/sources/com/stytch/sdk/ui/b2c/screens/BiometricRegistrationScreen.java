package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import defpackage.bb5;
import defpackage.etc;
import defpackage.hp;
import defpackage.iic;
import defpackage.j48;
import defpackage.jkf;
import defpackage.ktc;
import defpackage.m8;
import defpackage.ma5;
import defpackage.og7;
import defpackage.oq3;
import defpackage.ptc;
import defpackage.qc5;
import defpackage.qi3;
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.ul5;
import defpackage.xp6;
import defpackage.xze;
import defpackage.yo9;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricRegistrationScreen extends hp implements Parcelable {
    private final StytchResult<?> previousAuthenticationResult;
    public static final Parcelable.Creator<BiometricRegistrationScreen> CREATOR = new Creator();
    public static final int $stable = 8;

    public BiometricRegistrationScreen(StytchResult<?> stytchResult) {
        stytchResult.getClass();
        this.previousAuthenticationResult = stytchResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$3$lambda$2(AuthenticationActivity authenticationActivity, BiometricRegistrationScreen biometricRegistrationScreen) {
        authenticationActivity.returnAuthenticationResult$sdk_release(biometricRegistrationScreen.previousAuthenticationResult, false);
        return iic.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BiometricRegistrationScreen copy$default(BiometricRegistrationScreen biometricRegistrationScreen, StytchResult stytchResult, int i, Object obj) {
        if ((i & 1) != 0) {
            stytchResult = biometricRegistrationScreen.previousAuthenticationResult;
        }
        return biometricRegistrationScreen.copy(stytchResult);
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-405726629);
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) objK;
        ktc ktcVarFactory = BiometricRegistrationScreenViewModel.Companion.factory(authenticationActivity.getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(BiometricRegistrationScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        qc5Var.q(false);
        BiometricRegistrationScreenViewModel biometricRegistrationScreenViewModel = (BiometricRegistrationScreenViewModel) etcVarG;
        qc5Var.e0(-983884809);
        boolean zI = qc5Var.i(biometricRegistrationScreenViewModel) | qc5Var.i(authenticationActivity);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            objS = new BiometricRegistrationScreen$Content$1$1(biometricRegistrationScreenViewModel, authenticationActivity, null);
            qc5Var.o0(objS);
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        qc5Var.e0(-983874531);
        boolean zI2 = qc5Var.i(biometricRegistrationScreenViewModel);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new BiometricRegistrationScreen$Content$2$1(biometricRegistrationScreenViewModel);
            qc5Var.o0(objS2);
        }
        qc5Var.q(false);
        Function1 function1 = (Function1) ((xp6) objS2);
        qc5Var.e0(-983872501);
        boolean zI3 = ((((i & 14) ^ 6) > 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(authenticationActivity);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new m8(13, authenticationActivity, this);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        BiometricRegistrationScreenKt.BiometricRegistrationScreenComposable(function1, (ma5) objS3, qc5Var, 0);
        qc5Var.q(false);
    }

    public final StytchResult<?> component1() {
        return this.previousAuthenticationResult;
    }

    public final BiometricRegistrationScreen copy(StytchResult<?> stytchResult) {
        stytchResult.getClass();
        return new BiometricRegistrationScreen(stytchResult);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BiometricRegistrationScreen) && rg6.d(this.previousAuthenticationResult, ((BiometricRegistrationScreen) obj).previousAuthenticationResult);
    }

    public final StytchResult<?> getPreviousAuthenticationResult() {
        return this.previousAuthenticationResult;
    }

    public int hashCode() {
        return this.previousAuthenticationResult.hashCode();
    }

    public String toString() {
        return "BiometricRegistrationScreen(previousAuthenticationResult=" + this.previousAuthenticationResult + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.previousAuthenticationResult, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BiometricRegistrationScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricRegistrationScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BiometricRegistrationScreen((StytchResult) parcel.readParcelable(BiometricRegistrationScreen.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricRegistrationScreen[] newArray(int i) {
            return new BiometricRegistrationScreen[i];
        }
    }
}
