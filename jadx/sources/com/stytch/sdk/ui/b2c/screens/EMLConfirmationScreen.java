package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EMLDetails;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.etc;
import defpackage.hp;
import defpackage.iic;
import defpackage.j48;
import defpackage.jkf;
import defpackage.jl2;
import defpackage.ktc;
import defpackage.m0f;
import defpackage.ma5;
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
import defpackage.y53;
import defpackage.y68;
import defpackage.yo9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EMLConfirmationScreen extends hp implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<EMLConfirmationScreen> CREATOR = new Creator();
    private final EMLDetails details;
    private final boolean isReturningUser;

    public EMLConfirmationScreen(EMLDetails eMLDetails, boolean z) {
        eMLDetails.getClass();
        this.details = eMLDetails;
        this.isReturningUser = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$5$lambda$4(EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel, EMLConfirmationScreen eMLConfirmationScreen) {
        EMLConfirmationScreenViewModel.resendEML$default(eMLConfirmationScreenViewModel, eMLConfirmationScreen.details.getParameters(), null, 2, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$7$lambda$6(EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel, EMLConfirmationScreen eMLConfirmationScreen, StytchProductConfig stytchProductConfig) {
        EMLConfirmationScreenViewModel.sendResetPasswordEmail$default(eMLConfirmationScreenViewModel, eMLConfirmationScreen.details.getParameters().getEmail(), stytchProductConfig.getPasswordOptions(), stytchProductConfig.getLocale(), null, 8, null);
        return iic.a;
    }

    public static /* synthetic */ EMLConfirmationScreen copy$default(EMLConfirmationScreen eMLConfirmationScreen, EMLDetails eMLDetails, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            eMLDetails = eMLConfirmationScreen.details;
        }
        if ((i & 2) != 0) {
            z = eMLConfirmationScreen.isReturningUser;
        }
        return eMLConfirmationScreen.copy(eMLDetails, z);
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-2090491109);
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        ktc ktcVarFactory = EMLConfirmationScreenViewModel.Companion.factory(((AuthenticationActivity) objK).getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(EMLConfirmationScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        qc5Var.q(false);
        EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel = (EMLConfirmationScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(eMLConfirmationScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(-1037369535);
        boolean zI = qc5Var.i(eMLConfirmationScreenViewModel) | qc5Var.i(pb8Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            objS = new EMLConfirmationScreen$Content$1$1(eMLConfirmationScreenViewModel, pb8Var, null);
            qc5Var.o0(objS);
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        String email = this.details.getParameters().getEmail();
        ApplicationUIState applicationUIState = (ApplicationUIState) y68VarB.getValue();
        qc5Var.e0(-1037356906);
        boolean zI2 = qc5Var.i(pb8Var);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new EMLConfirmationScreen$Content$2$1(pb8Var);
            qc5Var.o0(objS2);
        }
        ma5 ma5Var = (ma5) objS2;
        qc5Var.q(false);
        qc5Var.e0(-1037355422);
        boolean zI3 = qc5Var.i(eMLConfirmationScreenViewModel);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new EMLConfirmationScreen$Content$3$1(eMLConfirmationScreenViewModel);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        ma5 ma5Var2 = (ma5) ((xp6) objS3);
        qc5Var.e0(-1037353467);
        boolean zI4 = qc5Var.i(eMLConfirmationScreenViewModel);
        Object objS4 = qc5Var.S();
        if (zI4 || objS4 == j48Var) {
            objS4 = new EMLConfirmationScreen$Content$4$1(eMLConfirmationScreenViewModel);
            qc5Var.o0(objS4);
        }
        qc5Var.q(false);
        ma5 ma5Var3 = (ma5) ((xp6) objS4);
        qc5Var.e0(-1037351629);
        int i2 = (i & 14) ^ 6;
        boolean zI5 = qc5Var.i(eMLConfirmationScreenViewModel) | ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4);
        Object objS5 = qc5Var.S();
        int i3 = 11;
        if (zI5 || objS5 == j48Var) {
            objS5 = new y53(i3, eMLConfirmationScreenViewModel, this);
            qc5Var.o0(objS5);
        }
        ma5 ma5Var4 = (ma5) objS5;
        qc5Var.q(false);
        boolean z = this.isReturningUser;
        qc5Var.e0(-1037347290);
        boolean zI6 = qc5Var.i(eMLConfirmationScreenViewModel) | ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(stytchProductConfig);
        Object objS6 = qc5Var.S();
        if (zI6 || objS6 == j48Var) {
            objS6 = new jl2(i3, eMLConfirmationScreenViewModel, this, stytchProductConfig);
            qc5Var.o0(objS6);
        }
        qc5Var.q(false);
        EMLConfirmationScreenKt.EMLConfirmationScreenComposable(email, applicationUIState, ma5Var, ma5Var2, ma5Var3, ma5Var4, z, (ma5) objS6, stytchProductConfig.getProducts(), qc5Var, 0);
        qc5Var.q(false);
    }

    public final EMLDetails component1() {
        return this.details;
    }

    public final boolean component2() {
        return this.isReturningUser;
    }

    public final EMLConfirmationScreen copy(EMLDetails eMLDetails, boolean z) {
        eMLDetails.getClass();
        return new EMLConfirmationScreen(eMLDetails, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EMLConfirmationScreen)) {
            return false;
        }
        EMLConfirmationScreen eMLConfirmationScreen = (EMLConfirmationScreen) obj;
        return rg6.d(this.details, eMLConfirmationScreen.details) && this.isReturningUser == eMLConfirmationScreen.isReturningUser;
    }

    public final EMLDetails getDetails() {
        return this.details;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isReturningUser) + (this.details.hashCode() * 31);
    }

    public final boolean isReturningUser() {
        return this.isReturningUser;
    }

    public String toString() {
        return "EMLConfirmationScreen(details=" + this.details + ", isReturningUser=" + this.isReturningUser + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.details.writeToParcel(parcel, i);
        parcel.writeInt(this.isReturningUser ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<EMLConfirmationScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EMLConfirmationScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EMLConfirmationScreen(EMLDetails.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EMLConfirmationScreen[] newArray(int i) {
            return new EMLConfirmationScreen[i];
        }
    }
}
