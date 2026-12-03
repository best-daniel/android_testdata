package defpackage;

import com.stytch.sdk.ui.b2b.screens.passwordSetNew.PasswordSetNewScreenKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment.SMSOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEntry.SMSOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail.SSODiscoveryEmailScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu.SSODiscoveryMenuScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class au8 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ au8(int i, Function1 function1) {
        this.a = i;
        this.b = function1;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return PasswordSetNewScreenKt.PasswordSetNewScreenComposable$lambda$8$lambda$5$lambda$4(function1);
            case 1:
                return PasswordSetNewScreenKt.PasswordSetNewScreenComposable$lambda$8$lambda$7$lambda$6(function1);
            case 2:
                return RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreenComposable$lambda$16$lambda$15$lambda$14(function1);
            case 3:
                function1.invoke(Boolean.FALSE);
                return iicVar;
            case 4:
                function1.invoke(Boolean.FALSE);
                return iicVar;
            case 5:
                function1.invoke(Boolean.FALSE);
                return iicVar;
            case 6:
                function1.invoke(Boolean.TRUE);
                return iicVar;
            case 7:
                return SMSOTPEnrollmentScreenKt.SMSOTPEnrollmentScreenComposable$lambda$3$lambda$2(function1);
            case 8:
                return SMSOTPEnrollmentScreenKt.SMSOTPEnrollmentScreenComposable$lambda$12$lambda$5$lambda$4(function1);
            case 9:
                return SMSOTPEnrollmentScreenKt.SMSOTPEnrollmentScreenComposable$lambda$12$lambda$11$lambda$10(function1);
            case 10:
                return SMSOTPEntryScreenKt.SMSOTPEntryScreenComposable$lambda$4$lambda$3(function1);
            case 11:
                return SSODiscoveryEmailScreenKt.SSODiscoveryEmailScreenComposable$lambda$3$lambda$2(function1);
            case 12:
                return SSODiscoveryEmailScreenKt.SSODiscoveryEmailScreenComposable$lambda$12$lambda$5$lambda$4(function1);
            case 13:
                return SSODiscoveryEmailScreenKt.SSODiscoveryEmailScreenComposable$lambda$12$lambda$11$lambda$10(function1);
            case 14:
                return SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreenComposable$lambda$4$lambda$3(function1);
            case 15:
                return SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreenComposable$lambda$12$lambda$6$lambda$5(function1);
            case 16:
                return SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreenComposable$lambda$12$lambda$11$lambda$10(function1);
            case 17:
                return SSODiscoveryMenuScreenKt.SSODiscoveryMenuScreenComposable$lambda$3$lambda$2(function1);
            case 18:
                return SSODiscoveryMenuScreenKt.SSODiscoveryMenuScreenComposable$lambda$9$lambda$5$lambda$4(function1);
            case 19:
                return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$9$lambda$8(function1);
            case 20:
                return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$18$lambda$11$lambda$10(function1);
            case 21:
                return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$18$lambda$17$lambda$16(function1);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return TOTPEntryScreenKt.TOTPEntryScreenComposable$lambda$3$lambda$2(function1);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return TOTPEntryScreenKt.TOTPEntryScreenComposable$lambda$12$lambda$5$lambda$4(function1);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return TOTPEntryScreenKt.TOTPEntryScreenComposable$lambda$12$lambda$9$lambda$8(function1);
            default:
                return TOTPEntryScreenKt.TOTPEntryScreenComposable$lambda$12$lambda$11$lambda$10(function1);
        }
    }
}
