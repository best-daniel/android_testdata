package defpackage;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.emailMethodSelection.EmailMethodSelectionScreenKt;
import com.stytch.sdk.ui.b2b.screens.emailMethodSelection.EmailMethodSelectionScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenKt;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionKt;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordReset.PasswordResetScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordReset.PasswordResetScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordSetNew.PasswordSetNewScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordSetNew.PasswordSetNewScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry.RecoveryCodesEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry.RecoveryCodesEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment.SMSOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment.SMSOTPEnrollmentScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.smsOTPEntry.SMSOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEntry.SMSOTPEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail.SSODiscoveryEmailScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail.SSODiscoveryEmailScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu.SSODiscoveryMenuScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu.SSODiscoveryMenuScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenViewModel;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.shared.components.BackButtonKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g18 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g18(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                su suVar = (su) obj;
                int iIntValue = ((Integer) obj2).intValue();
                suVar.getClass();
                f18 f18Var = ((h18) obj3).C1;
                return Boolean.valueOf(!l5c.b(f18Var.b, suVar, f18Var.e, 0, false, iIntValue, dd3.b(0, i2, 0, 0, 13), null, null, null, 1964).e());
            case 1:
                return BackButtonKt.BackButton$lambda$2((ma5) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 2:
                ((Integer) obj2).getClass();
                gr1.f((br1) obj3, (Composer) obj, bc3.h(i2 | 1));
                return iicVar;
            case 3:
                ((Integer) obj2).getClass();
                mx1.p((g9c) obj3, (Composer) obj, bc3.h(i2 | 1));
                return iicVar;
            case 4:
                return DiscoveryScreenKt.ArrowText$lambda$38((String) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 5:
                return DiscoveryScreenKt.DiscoveryScreen$lambda$7((DiscoveryScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 6:
                ((Integer) obj2).intValue();
                dze.a((lha) obj3, (Composer) obj, bc3.h(i2 | 1));
                return iicVar;
            case 7:
                return EmailMethodSelectionScreenKt.EmailMethodSelectionScreen$lambda$1((EmailMethodSelectionScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 8:
                return EmailOTPEntryScreenKt.EmailOTPEntryScreen$lambda$1((EmailOTPEntryScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 9:
                return GenericErrorDetails.display$lambda$2((GenericErrorDetails) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 10:
                rx6 rx6Var = (rx6) obj3;
                Composer composer = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    eg6 eg6VarM = rx6Var.b.b.m(i2);
                    ((px6) eg6VarM.c).d.invoke(tx6.a, Integer.valueOf(i2 - eg6VarM.a), qc5Var, 6);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 11:
                g07 g07Var = (g07) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    eg6 eg6VarM2 = g07Var.b.a.m(i2);
                    ((e07) eg6VarM2.c).c.invoke(g07Var.c, Integer.valueOf(i2 - eg6VarM2.a), qc5Var2, 0);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 12:
                return MFAEnrollmentSelectionKt.MFAEnrollmentSelectionScreen$lambda$1((MFAEnrollmentSelectionScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 13:
                return MainScreenKt.MainScreen$lambda$1((MainScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 14:
                tq8 tq8Var = (tq8) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (qc5Var3.V(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    eg6 eg6VarM3 = tq8Var.b.b().m(i2);
                    ((oq8) eg6VarM3.c).b.invoke(wq8.a, Integer.valueOf(i2 - eg6VarM3.a), qc5Var3, 0);
                } else {
                    qc5Var3.Y();
                }
                return iicVar;
            case 15:
                return PasswordAuthenticateScreenKt.PasswordAuthenticateScreen$lambda$1((PasswordAuthenticateScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 16:
                return PasswordForgotScreenKt.PasswordForgotScreen$lambda$1((PasswordForgotScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 17:
                return PasswordResetScreenKt.PasswordResetScreen$lambda$1((PasswordResetScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 18:
                return PasswordSetNewScreenKt.PasswordSetNewScreen$lambda$1((PasswordSetNewScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 19:
                return RecoveryCodesEntryScreenKt.RecoveryCodesEntryScreen$lambda$1((RecoveryCodesEntryScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 20:
                return RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreen$lambda$1((RecoveryCodesSaveScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 21:
                return SMSOTPEnrollmentScreenKt.SMSOTPEnrollmentScreen$lambda$1((SMSOTPEnrollmentScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return SMSOTPEntryScreenKt.SMSOTPEntryScreen$lambda$2((SMSOTPEntryScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return SSODiscoveryEmailScreenKt.SSODiscoveryEmailScreen$lambda$1((SSODiscoveryEmailScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreen$lambda$1((SSODiscoveryFallbackScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return SSODiscoveryMenuScreenKt.SSODiscoveryMenuScreen$lambda$1((SSODiscoveryMenuScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return TOTPEnrollmentScreenKt.TOTPEnrollmentScreen$lambda$2((TOTPEnrollmentScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
            default:
                return TOTPEntryScreenKt.TOTPEntryScreen$lambda$1((TOTPEntryScreenViewModel) obj3, i2, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
