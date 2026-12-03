package com.stytch.sdk.ui.b2b.navigation;

import android.os.Parcelable;
import defpackage.hka;
import defpackage.if3;
import defpackage.kva;
import defpackage.vp6;
import defpackage.yo9;
import java.lang.annotation.Annotation;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public interface Route extends Parcelable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer serializer() {
            return new hka("com.stytch.sdk.ui.b2b.navigation.Route", yo9.a(Route.class), new vp6[]{yo9.a(Routes.DeeplinkParser.class), yo9.a(Routes.Discovery.class), yo9.a(Routes.EmailConfirmation.class), yo9.a(Routes.EmailMethodSelection.class), yo9.a(Routes.EmailOTPEntry.class), yo9.a(Routes.Error.class), yo9.a(Routes.Loading.class), yo9.a(Routes.MFAEnrollmentSelection.class), yo9.a(Routes.Main.class), yo9.a(Routes.PasswordAuthenticate.class), yo9.a(Routes.PasswordForgot.class), yo9.a(Routes.PasswordReset.class), yo9.a(Routes.PasswordResetVerifyConfirmation.class), yo9.a(Routes.PasswordSetNew.class), yo9.a(Routes.PasswordSetNewConfirmation.class), yo9.a(Routes.RecoveryCodeEntry.class), yo9.a(Routes.RecoveryCodeSave.class), yo9.a(Routes.SMSOTPEnrollment.class), yo9.a(Routes.SMSOTPEntry.class), yo9.a(Routes.SSODiscoveryEmail.class), yo9.a(Routes.SSODiscoveryFallback.class), yo9.a(Routes.SSODiscoveryMenu.class), yo9.a(Routes.Success.class), yo9.a(Routes.TOTPEnrollment.class), yo9.a(Routes.TOTPEntry.class)}, new KSerializer[]{new if3("com.stytch.sdk.ui.b2b.navigation.Routes.DeeplinkParser", Routes.DeeplinkParser.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Discovery", Routes.Discovery.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailConfirmation", Routes.EmailConfirmation.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailMethodSelection", Routes.EmailMethodSelection.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailOTPEntry", Routes.EmailOTPEntry.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Error", Routes.Error.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Loading", Routes.Loading.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.MFAEnrollmentSelection", Routes.MFAEnrollmentSelection.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Main", Routes.Main.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordAuthenticate", Routes.PasswordAuthenticate.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordForgot", Routes.PasswordForgot.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordReset", Routes.PasswordReset.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordResetVerifyConfirmation", Routes.PasswordResetVerifyConfirmation.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordSetNew", Routes.PasswordSetNew.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordSetNewConfirmation", Routes.PasswordSetNewConfirmation.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.RecoveryCodeEntry", Routes.RecoveryCodeEntry.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.RecoveryCodeSave", Routes.RecoveryCodeSave.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SMSOTPEnrollment", Routes.SMSOTPEnrollment.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SMSOTPEntry", Routes.SMSOTPEntry.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryEmail", Routes.SSODiscoveryEmail.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryFallback", Routes.SSODiscoveryFallback.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryMenu", Routes.SSODiscoveryMenu.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Success", Routes.Success.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.TOTPEnrollment", Routes.TOTPEnrollment.INSTANCE, new Annotation[0]), new if3("com.stytch.sdk.ui.b2b.navigation.Routes.TOTPEntry", Routes.TOTPEntry.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }
}
