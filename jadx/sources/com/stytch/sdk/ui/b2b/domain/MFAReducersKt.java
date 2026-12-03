package com.stytch.sdk.ui.b2b.domain;

import com.google.i18n.phonenumbers.NumberParseException;
import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.MFARequired;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.MFASMSState;
import com.stytch.sdk.ui.b2b.extensions.IB2BAuthDataWithMFAExtKt;
import com.stytch.sdk.ui.b2b.extensions.OrganizationDataExtKt;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.bjc;
import defpackage.bn4;
import defpackage.cz8;
import defpackage.e86;
import defpackage.gy8;
import defpackage.hg7;
import defpackage.jv2;
import defpackage.l11;
import defpackage.rg6;
import defpackage.uo1;
import defpackage.vkb;
import defpackage.x21;
import defpackage.x40;
import defpackage.yz5;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFAReducersKt {
    private static final Set<MfaMethod> ALL_MFA_METHODS = x40.O(new MfaMethod[]{MfaMethod.TOTP, MfaMethod.SMS});
    public static final int DEFAULT_SMS_OTP_EXPIRATION_MS = 120000;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfaMethod.values().length];
            try {
                iArr[MfaMethod.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MfaMethod.TOTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MfaMethod.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final String extractCountryCode(String str) {
        cz8 phoneNumber = parsePhoneNumber(str);
        if (phoneNumber != null) {
            return Integer.valueOf(phoneNumber.a).toString();
        }
        return null;
    }

    private static final String extractPhoneNumber(String str) {
        cz8 phoneNumber = parsePhoneNumber(str);
        if (phoneNumber != null) {
            return Long.valueOf(phoneNumber.b).toString();
        }
        return null;
    }

    public static final Set<MfaMethod> getALL_MFA_METHODS() {
        return ALL_MFA_METHODS;
    }

    public static final Set<MfaMethod> getEnabledMethods(List<? extends MfaMethod> list, List<? extends MfaMethod> list2) {
        list.getClass();
        list2.getClass();
        if (list.isEmpty()) {
            return !list2.isEmpty() ? jv2.A0(list2) : ALL_MFA_METHODS;
        }
        return jv2.A0(list);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    private static final Route getNextEnrollmentScreen(MFAPrimaryInfoState mFAPrimaryInfoState, List<? extends MfaMethod> list) {
        Route route;
        Set<MfaMethod> enabledMethods = getEnabledMethods(mFAPrimaryInfoState.getOrganizationMfaOptionsSupported(), list);
        if (enabledMethods.size() != 1) {
            route = null;
        } else if (enabledMethods.contains(MfaMethod.SMS)) {
            route = Routes.SMSOTPEnrollment.INSTANCE;
        } else if (enabledMethods.contains(MfaMethod.TOTP)) {
            route = Routes.TOTPEnrollment.INSTANCE;
        } else {
            route = null;
        }
        return route == null ? Routes.MFAEnrollmentSelection.INSTANCE : route;
    }

    private static final Date getSmsOtpCodeExpiration() {
        return new Date(new Date().getTime() + 120000);
    }

    private static final uo1 handleAdditionalPrimaryAuthRequired(vkb vkbVar, IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        e86 e86Var = new e86(17, iB2BAuthDataWithMFA, IB2BAuthDataWithMFAExtKt.getAuthMethodsForMember(iB2BAuthDataWithMFA));
        vkbVar.getClass();
        return new bjc(e86Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BUIState handleAdditionalPrimaryAuthRequired$lambda$1(IB2BAuthDataWithMFA iB2BAuthDataWithMFA, List list, B2BUIState b2BUIState) {
        String strExtractCountryCode;
        String strExtractPhoneNumber;
        b2BUIState.getClass();
        AuthFlowType authFlowType = AuthFlowType.ORGANIZATION;
        InternalOrganizationData internalOrganizationData = OrganizationDataExtKt.toInternalOrganizationData(iB2BAuthDataWithMFA.getOrganization());
        EmailState emailStateCopy$default = EmailState.copy$default(b2BUIState.getEmailState(), iB2BAuthDataWithMFA.getMember().getEmail(), Boolean.valueOf(iB2BAuthDataWithMFA.getMember().getEmailAddressVerified()), Boolean.TRUE, null, null, false, false, 120, null);
        PhoneNumberState phoneNumberState = b2BUIState.getPhoneNumberState();
        String mfaPhoneNumber = iB2BAuthDataWithMFA.getMember().getMfaPhoneNumber();
        if (mfaPhoneNumber == null || (strExtractCountryCode = extractCountryCode(mfaPhoneNumber)) == null) {
            strExtractCountryCode = "1";
        }
        String str = strExtractCountryCode;
        String mfaPhoneNumber2 = iB2BAuthDataWithMFA.getMember().getMfaPhoneNumber();
        if (mfaPhoneNumber2 == null || (strExtractPhoneNumber = extractPhoneNumber(mfaPhoneNumber2)) == null) {
            strExtractPhoneNumber = "";
        }
        PhoneNumberState phoneNumberStateCopy$default = PhoneNumberState.copy$default(phoneNumberState, str, strExtractPhoneNumber, null, null, 12, null);
        Routes.Main main = Routes.Main.INSTANCE;
        String memberId = iB2BAuthDataWithMFA.getMemberId();
        String mfaPhoneNumber3 = iB2BAuthDataWithMFA.getMember().getMfaPhoneNumber();
        String organizationId = iB2BAuthDataWithMFA.getOrganization().getOrganizationId();
        bn4 bn4Var = bn4.a;
        B2BUIState b2BUIStateCopy$default = B2BUIState.copy$default(b2BUIState, main, false, null, emailStateCopy$default, phoneNumberStateCopy$default, null, authFlowType, internalOrganizationData, null, new MFAPrimaryInfoState(bn4Var, memberId, mfaPhoneNumber3, organizationId, bn4Var, false), null, null, null, null, null, null, list, false, null, 458022, null);
        return list.isEmpty() ? B2BUIState.copy$default(b2BUIStateCopy$default, Routes.Error.INSTANCE, false, null, null, null, null, null, null, null, null, null, null, null, null, B2BErrorType.CannotJoinOrgDueToAuthPolicy, null, null, false, null, 507902, null) : b2BUIStateCopy$default;
    }

    private static final uo1 handleMFARequired(vkb vkbVar, IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        uo1 uo1VarHandleUserIsEnrolledInMfa;
        List<MfaMethod> enrolledMfaMethods = IB2BAuthDataWithMFAExtKt.getEnrolledMfaMethods(iB2BAuthDataWithMFA);
        MfaMethod defaultMFAMethod = IB2BAuthDataWithMFAExtKt.getDefaultMFAMethod(iB2BAuthDataWithMFA);
        MFARequired mfaRequired = iB2BAuthDataWithMFA.getMfaRequired();
        Object obj = null;
        boolean zD = rg6.d(mfaRequired != null ? mfaRequired.getSecondaryAuthInitiated() : null, "sms_otp");
        MFAPrimaryInfoState mFAPrimaryInfoState = new MFAPrimaryInfoState(enrolledMfaMethods, iB2BAuthDataWithMFA.getMemberId(), iB2BAuthDataWithMFA.getMember().getMfaPhoneNumber(), iB2BAuthDataWithMFA.getOrganization().getOrganizationId(), IB2BAuthDataWithMFAExtKt.getOrganizationMfaOptionsSupported(iB2BAuthDataWithMFA), zD);
        if (zD) {
            defaultMFAMethod = MfaMethod.SMS;
        } else if (defaultMFAMethod == null) {
            for (Object obj2 : enrolledMfaMethods) {
                if (IB2BAuthDataWithMFAExtKt.supportsMethod(IB2BAuthDataWithMFAExtKt.getOrganizationMfaOptionsSupported(iB2BAuthDataWithMFA), (MfaMethod) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            defaultMFAMethod = (MfaMethod) obj;
        }
        return (defaultMFAMethod == null || (uo1VarHandleUserIsEnrolledInMfa = handleUserIsEnrolledInMfa(vkbVar, zD, mFAPrimaryInfoState, defaultMFAMethod)) == null) ? handleUserMustEnrollInMfa(vkbVar, mFAPrimaryInfoState) : uo1VarHandleUserIsEnrolledInMfa;
    }

    public static final uo1 handleResponseThatNeedsAdditionalAuthentication(vkb vkbVar, IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        vkbVar.getClass();
        iB2BAuthDataWithMFA.getClass();
        if (iB2BAuthDataWithMFA.getMemberSession() != null) {
            return handleUserIsFullyAuthenticated(vkbVar);
        }
        return iB2BAuthDataWithMFA.getPrimaryRequired() != null ? handleAdditionalPrimaryAuthRequired(vkbVar, iB2BAuthDataWithMFA) : handleMFARequired(vkbVar, iB2BAuthDataWithMFA);
    }

    private static final uo1 handleUserIsEnrolledInMfa(vkb vkbVar, boolean z, MFAPrimaryInfoState mFAPrimaryInfoState, MfaMethod mfaMethod) {
        l11 l11Var = new l11(mfaMethod, z, mFAPrimaryInfoState, 3);
        vkbVar.getClass();
        return new bjc(l11Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BUIState handleUserIsEnrolledInMfa$lambda$4(MfaMethod mfaMethod, boolean z, MFAPrimaryInfoState mFAPrimaryInfoState, B2BUIState b2BUIState) {
        String strExtractCountryCode;
        String strExtractPhoneNumber;
        b2BUIState.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[mfaMethod.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return B2BUIState.copy$default(b2BUIState, Routes.TOTPEntry.INSTANCE, false, null, null, null, null, null, null, null, mFAPrimaryInfoState, null, null, null, null, null, null, null, false, null, 523774, null);
            }
            if (i == 3) {
                return B2BUIState.copy$default(b2BUIState, Routes.MFAEnrollmentSelection.INSTANCE, false, null, null, null, null, null, null, null, mFAPrimaryInfoState, null, null, null, null, null, null, null, false, null, 523774, null);
            }
            x21.d();
            return null;
        }
        MFASMSState mFASMSState = new MFASMSState(false, false, z ? getSmsOtpCodeExpiration() : null, null, 11, null);
        Routes.SMSOTPEntry sMSOTPEntry = Routes.SMSOTPEntry.INSTANCE;
        PhoneNumberState phoneNumberState = b2BUIState.getPhoneNumberState();
        String memberPhoneNumber = mFAPrimaryInfoState.getMemberPhoneNumber();
        if (memberPhoneNumber == null || (strExtractCountryCode = extractCountryCode(memberPhoneNumber)) == null) {
            strExtractCountryCode = "1";
        }
        String str = strExtractCountryCode;
        String memberPhoneNumber2 = mFAPrimaryInfoState.getMemberPhoneNumber();
        if (memberPhoneNumber2 == null || (strExtractPhoneNumber = extractPhoneNumber(memberPhoneNumber2)) == null) {
            strExtractPhoneNumber = "";
        }
        return B2BUIState.copy$default(b2BUIState, sMSOTPEntry, false, null, null, PhoneNumberState.copy$default(phoneNumberState, str, strExtractPhoneNumber, null, null, 12, null), null, null, null, null, mFAPrimaryInfoState, mFASMSState, null, null, null, null, null, null, false, null, 522734, null);
    }

    private static final uo1 handleUserIsFullyAuthenticated(vkb vkbVar) {
        hg7 hg7Var = new hg7(2);
        vkbVar.getClass();
        return new bjc(hg7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BUIState handleUserIsFullyAuthenticated$lambda$0(B2BUIState b2BUIState) {
        b2BUIState.getClass();
        return B2BUIState.copy$default(b2BUIState, b2BUIState.getPostAuthScreen(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 524286, null);
    }

    private static final uo1 handleUserMustEnrollInMfa(vkb vkbVar, MFAPrimaryInfoState mFAPrimaryInfoState) {
        yz5 yz5Var = new yz5(mFAPrimaryInfoState, 26);
        vkbVar.getClass();
        return new bjc(yz5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BUIState handleUserMustEnrollInMfa$lambda$5(MFAPrimaryInfoState mFAPrimaryInfoState, B2BUIState b2BUIState) {
        b2BUIState.getClass();
        return B2BUIState.copy$default(b2BUIState, getNextEnrollmentScreen(mFAPrimaryInfoState, b2BUIState.getUiIncludedMfaMethods()), false, null, null, null, null, null, null, null, mFAPrimaryInfoState, null, null, null, null, null, null, null, false, null, 523774, null);
    }

    private static final cz8 parsePhoneNumber(String str) {
        try {
            return gy8.e().p(str, null);
        } catch (NumberParseException unused) {
            return null;
        }
    }
}
