package com.stytch.sdk.ui.b2b.extensions;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.MfaMethods;
import com.stytch.sdk.b2b.network.models.PrimaryRequired;
import defpackage.bn4;
import defpackage.jv2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class IB2BAuthDataWithMFAExtKt {
    public static final List<AllowedAuthMethods> getAuthMethodsForMember(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        List<AllowedAuthMethods> allowedAuthMethods;
        iB2BAuthDataWithMFA.getClass();
        boolean z = iB2BAuthDataWithMFA.getMember().getMemberPasswordId() != null;
        PrimaryRequired primaryRequired = iB2BAuthDataWithMFA.getPrimaryRequired();
        if (primaryRequired == null || (allowedAuthMethods = primaryRequired.getAllowedAuthMethods()) == null) {
            allowedAuthMethods = bn4.a;
        }
        if (z) {
            return allowedAuthMethods;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : allowedAuthMethods) {
            if (((AllowedAuthMethods) obj) != AllowedAuthMethods.PASSWORD) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final MfaMethod getDefaultMFAMethod(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        iB2BAuthDataWithMFA.getClass();
        MfaMethod defaultMfaMethod = iB2BAuthDataWithMFA.getMember().getDefaultMfaMethod();
        if (defaultMfaMethod != null && supportsMethod(getOrganizationMfaOptionsSupported(iB2BAuthDataWithMFA), defaultMfaMethod) && getEnrolledMfaMethods(iB2BAuthDataWithMFA).contains(defaultMfaMethod)) {
            return defaultMfaMethod;
        }
        return null;
    }

    public static final List<MfaMethod> getEnrolledMfaMethods(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        iB2BAuthDataWithMFA.getClass();
        ArrayList arrayList = new ArrayList();
        String totpRegistrationId = iB2BAuthDataWithMFA.getMember().getTotpRegistrationId();
        if (totpRegistrationId != null && totpRegistrationId.length() != 0) {
            arrayList.add(MfaMethod.TOTP);
        }
        if (iB2BAuthDataWithMFA.getMember().getMfaPhoneNumberVerified()) {
            arrayList.add(MfaMethod.SMS);
        }
        return jv2.v0(arrayList);
    }

    public static final List<MfaMethod> getOrganizationMfaOptionsSupported(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        List<MfaMethod> allowedMfaMethods;
        iB2BAuthDataWithMFA.getClass();
        return (iB2BAuthDataWithMFA.getOrganization().getMfaMethods() != MfaMethods.RESTRICTED || iB2BAuthDataWithMFA.getOrganization().getAllowedMfaMethods() == null || (allowedMfaMethods = iB2BAuthDataWithMFA.getOrganization().getAllowedMfaMethods()) == null) ? bn4.a : jv2.v0(allowedMfaMethods);
    }

    public static final boolean supportsMethod(List<? extends MfaMethod> list, MfaMethod mfaMethod) {
        list.getClass();
        mfaMethod.getClass();
        return list.isEmpty() || list.contains(mfaMethod);
    }
}
