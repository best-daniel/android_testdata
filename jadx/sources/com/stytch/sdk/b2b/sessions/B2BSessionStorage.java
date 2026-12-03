package com.stytch.sdk.b2b.sessions;

import com.squareup.moshi.JsonDataException;
import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.network.models.B2BSessionData;
import com.stytch.sdk.b2b.network.models.MemberData;
import com.stytch.sdk.b2b.network.models.OrganizationData;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.StorageHelper;
import com.stytch.sdk.common.StytchLog;
import defpackage.anf;
import defpackage.clb;
import defpackage.cn6;
import defpackage.lmc;
import defpackage.lw9;
import defpackage.m18;
import defpackage.qj1;
import defpackage.sob;
import defpackage.the;
import defpackage.z68;
import defpackage.zkb;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BSessionStorage {
    public static final int $stable = 8;
    private final z68 _lastValidatedAtFlow;
    private final z68 _memberFlow;
    private final z68 _organizationFlow;
    private final z68 _sessionFlow;
    private final zkb lastValidatedAtFlow;
    private final zkb memberFlow;
    private final m18 moshi;
    private final cn6 moshiB2BSessionDataAdapter;
    private final cn6 moshiLastAuthMethodUsedAdapter;
    private final cn6 moshiMemberDataAdapter;
    private final cn6 moshiOrganizationDataAdapter;
    private final zkb organizationFlow;
    private final zkb sessionFlow;
    private final StorageHelper storageHelper;

    public B2BSessionStorage(StorageHelper storageHelper) {
        storageHelper.getClass();
        this.storageHelper = storageHelper;
        the theVar = new the(8);
        theVar.g(new lw9(0));
        m18 m18Var = new m18(theVar);
        this.moshi = m18Var;
        Set set = lmc.a;
        this.moshiB2BSessionDataAdapter = m18Var.a(B2BSessionData.class, set, null).lenient();
        this.moshiMemberDataAdapter = m18Var.a(MemberData.class, set, null).lenient();
        this.moshiOrganizationDataAdapter = m18Var.a(OrganizationData.class, set, null).lenient();
        this.moshiLastAuthMethodUsedAdapter = m18Var.a(B2BAuthMethod.class, set, null).lenient();
        clb clbVarA = anf.a(null);
        this._sessionFlow = clbVarA;
        clb clbVarA2 = anf.a(null);
        this._memberFlow = clbVarA2;
        clb clbVarA3 = anf.a(null);
        this._organizationFlow = clbVarA3;
        clb clbVarA4 = anf.a(new Date(0L));
        this._lastValidatedAtFlow = clbVarA4;
        this.sessionFlow = qj1.c(clbVarA);
        this.memberFlow = qj1.c(clbVarA2);
        this.organizationFlow = qj1.c(clbVarA3);
        this.lastValidatedAtFlow = qj1.c(clbVarA4);
    }

    private final long getIntermediateSessionTokenExpiration() {
        long long$sdk_release$default;
        synchronized (this) {
            long$sdk_release$default = StorageHelper.getLong$sdk_release$default(this.storageHelper, ConstantsKt.PREFERENCES_NAME_IST_EXPIRATION, 0L, 2, null);
        }
        return long$sdk_release$default;
    }

    private final void setIntermediateSessionTokenExpiration(long j) {
        this.storageHelper.saveLong$sdk_release(ConstantsKt.PREFERENCES_NAME_IST_EXPIRATION, j);
    }

    private final void setLastValidatedAt(Date date) {
        this.storageHelper.saveLong$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_VALIDATED_AT, date.getTime());
        this._lastValidatedAtFlow.d(date);
    }

    private final void setMemberSession(B2BSessionData b2BSessionData) {
        if (b2BSessionData != null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_SESSION_DATA, this.moshiB2BSessionDataAdapter.toJson(b2BSessionData));
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_SESSION_DATA, null);
        }
        setLastValidatedAt(new Date());
        this._sessionFlow.d(b2BSessionData);
    }

    private final void setSessionJwt(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_JWT, str);
    }

    private final void setSessionToken(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, str);
    }

    public static /* synthetic */ void updateSession$default(B2BSessionStorage b2BSessionStorage, String str, String str2, B2BSessionData b2BSessionData, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            b2BSessionData = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        b2BSessionStorage.updateSession(str, str2, b2BSessionData, str3);
    }

    public final void emitCurrent() {
        this._sessionFlow.d(getMemberSession());
        this._memberFlow.d(getMember());
        this._organizationFlow.d(getOrganization());
        this._lastValidatedAtFlow.d(getLastValidatedAt());
    }

    public final String getIntermediateSessionToken() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            try {
                if (getIntermediateSessionTokenExpiration() >= new Date().getTime()) {
                    strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_IST);
                } else {
                    strLoadValue$sdk_release = null;
                    setIntermediateSessionToken$sdk_release(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strLoadValue$sdk_release;
    }

    public final B2BAuthMethod getLastAuthMethodUsed$sdk_release() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            return (B2BAuthMethod) this.moshiLastAuthMethodUsedAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted last auth method";
            }
            stytchLog.e(message);
            return null;
        }
    }

    public final Date getLastValidatedAt() {
        Long lValueOf;
        synchronized (this) {
            lValueOf = Long.valueOf(StorageHelper.getLong$sdk_release$default(this.storageHelper, ConstantsKt.PREFERENCES_NAME_LAST_VALIDATED_AT, 0L, 2, null));
        }
        return new Date(lValueOf.longValue());
    }

    public final zkb getLastValidatedAtFlow() {
        return this.lastValidatedAtFlow;
    }

    public final MemberData getMember() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_DATA);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            return (MemberData) this.moshiMemberDataAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted MemberData";
            }
            stytchLog.e(message);
            return null;
        }
    }

    public final zkb getMemberFlow() {
        return this.memberFlow;
    }

    public final B2BSessionData getMemberSession() {
        String strLoadValue$sdk_release;
        B2BSessionData b2BSessionData;
        Date date;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_SESSION_DATA);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            b2BSessionData = (B2BSessionData) this.moshiB2BSessionDataAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted B2BSessionData";
            }
            stytchLog.e(message);
            b2BSessionData = null;
        }
        if (b2BSessionData == null || (date = b2BSessionData.getExpiresAt()) == null) {
            date = new Date(0L);
        }
        if (!date.before(new Date())) {
            return b2BSessionData;
        }
        revoke();
        return null;
    }

    public final OrganizationData getOrganization() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_ORGANIZATION_DATA);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            return (OrganizationData) this.moshiOrganizationDataAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted OrganizationData";
            }
            stytchLog.e(message);
            return null;
        }
    }

    public final zkb getOrganizationFlow() {
        return this.organizationFlow;
    }

    public final boolean getPersistedSessionIdentifiersExist() {
        return (getSessionToken() == null && getSessionJwt() == null) ? false : true;
    }

    public final zkb getSessionFlow() {
        return this.sessionFlow;
    }

    public final String getSessionJwt() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        }
        return strLoadValue$sdk_release;
    }

    public final String getSessionToken() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        }
        if (strLoadValue$sdk_release == null || strLoadValue$sdk_release.length() != 0) {
            return strLoadValue$sdk_release;
        }
        return null;
    }

    public final void revoke() {
        synchronized (this) {
            setSessionToken(null);
            setSessionJwt(null);
            setMemberSession(null);
            setMember$sdk_release(null);
            setLastValidatedAt(new Date(0L));
        }
    }

    public final void setIntermediateSessionToken$sdk_release(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_IST, str);
        if (str != null && !sob.K(str)) {
            setSessionToken(null);
            setSessionJwt(null);
        }
        setIntermediateSessionTokenExpiration((str == null || sob.K(str)) ? 0L : new Date().getTime() + ConstantsKt.IST_EXPIRATION_TIME);
    }

    public final void setLastAuthMethodUsed$sdk_release(B2BAuthMethod b2BAuthMethod) {
        if (b2BAuthMethod == null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED, null);
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED, this.moshiLastAuthMethodUsedAdapter.toJson(b2BAuthMethod));
        }
    }

    public final void setMember$sdk_release(MemberData memberData) {
        if (memberData != null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_DATA, this.moshiMemberDataAdapter.toJson(memberData));
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_MEMBER_DATA, null);
        }
        setLastValidatedAt(new Date());
        this._memberFlow.d(memberData);
    }

    public final void setOrganization$sdk_release(OrganizationData organizationData) {
        if (organizationData != null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_ORGANIZATION_DATA, this.moshiOrganizationDataAdapter.toJson(organizationData));
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_ORGANIZATION_DATA, null);
        }
        setLastValidatedAt(new Date());
        this._organizationFlow.d(organizationData);
    }

    public final void updateSession(String str, String str2, B2BSessionData b2BSessionData, String str3) {
        synchronized (this) {
            if (str3 != null) {
                try {
                    if (!sob.K(str3)) {
                        str = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            setSessionToken(str);
            if (str3 != null && !sob.K(str3)) {
                str2 = null;
            }
            setSessionJwt(str2);
            setMemberSession(b2BSessionData);
            setIntermediateSessionToken$sdk_release(str3);
        }
    }
}
