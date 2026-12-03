package com.stytch.sdk.consumer.sessions;

import com.squareup.moshi.JsonDataException;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.StorageHelper;
import com.stytch.sdk.common.StytchLog;
import com.stytch.sdk.common.errors.StytchNoCurrentSessionError;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.biometrics.BiometricsImplKt;
import com.stytch.sdk.consumer.extensions.UserDataExtKt;
import com.stytch.sdk.consumer.network.models.SessionData;
import com.stytch.sdk.consumer.network.models.UserData;
import defpackage.anf;
import defpackage.clb;
import defpackage.cn6;
import defpackage.lmc;
import defpackage.lw9;
import defpackage.m18;
import defpackage.qj1;
import defpackage.rg6;
import defpackage.the;
import defpackage.z68;
import defpackage.zkb;
import java.security.KeyStoreException;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerSessionStorage {
    public static final int $stable = 8;
    private final z68 _lastValidatedAtFlow;
    private final z68 _sessionFlow;
    private final z68 _userFlow;
    private final zkb lastValidatedAtFlow;
    private String methodId;
    private final m18 moshi;
    private final cn6 moshiLastAuthMethodUsedAdapter;
    private final cn6 moshiSessionDataAdapter;
    private final cn6 moshiUserDataAdapter;
    private final zkb sessionFlow;
    private final StorageHelper storageHelper;
    private final zkb userFlow;

    public ConsumerSessionStorage(StorageHelper storageHelper) {
        storageHelper.getClass();
        this.storageHelper = storageHelper;
        the theVar = new the(8);
        theVar.g(new lw9(0));
        m18 m18Var = new m18(theVar);
        this.moshi = m18Var;
        Set set = lmc.a;
        this.moshiSessionDataAdapter = m18Var.a(SessionData.class, set, null).lenient();
        this.moshiUserDataAdapter = m18Var.a(UserData.class, set, null).lenient();
        this.moshiLastAuthMethodUsedAdapter = m18Var.a(ConsumerAuthMethod.class, set, null).lenient();
        clb clbVarA = anf.a(null);
        this._sessionFlow = clbVarA;
        clb clbVarA2 = anf.a(null);
        this._userFlow = clbVarA2;
        clb clbVarA3 = anf.a(new Date(0L));
        this._lastValidatedAtFlow = clbVarA3;
        this.sessionFlow = qj1.c(clbVarA);
        this.userFlow = qj1.c(clbVarA2);
        this.lastValidatedAtFlow = qj1.c(clbVarA3);
    }

    private final String getLastAuthenticatedUserId() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTHENTICATED_USER_ID);
        }
        return strLoadValue$sdk_release;
    }

    private final void processPotentialBiometricRegistrationCleanups(UserData userData, String str) throws KeyStoreException {
        boolean zD = rg6.d(str, userData.getUserId());
        StorageHelper storageHelper = this.storageHelper;
        if (zD) {
            UserDataExtKt.keepLocalBiometricRegistrationsInSync(userData, storageHelper);
        } else if (storageHelper.loadValue$sdk_release(BiometricsImplKt.LAST_USED_BIOMETRIC_REGISTRATION_ID) != null) {
            this.storageHelper.deleteAllBiometricsKeys$sdk_release();
        }
    }

    private final void setLastAuthenticatedUserId(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTHENTICATED_USER_ID, str);
    }

    private final void setLastValidatedAt(Date date) {
        this.storageHelper.saveLong$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_VALIDATED_AT, date.getTime());
        this._lastValidatedAtFlow.d(date);
    }

    private final void setSession(SessionData sessionData) {
        if (sessionData != null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_DATA, this.moshiSessionDataAdapter.toJson(sessionData));
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_DATA, null);
        }
        setLastValidatedAt(new Date());
        this._sessionFlow.d(sessionData);
    }

    private final void setSessionJwt(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_JWT, str);
    }

    private final void setSessionToken(String str) {
        this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, str);
    }

    public static /* synthetic */ void updateSession$default(ConsumerSessionStorage consumerSessionStorage, String str, String str2, SessionData sessionData, int i, Object obj) {
        if ((i & 4) != 0) {
            sessionData = null;
        }
        consumerSessionStorage.updateSession(str, str2, sessionData);
    }

    public final void emitCurrent() {
        this._sessionFlow.d(getSession());
        this._userFlow.d(getUser());
        this._lastValidatedAtFlow.d(getLastValidatedAt());
    }

    public final void ensureSessionIsValidOrThrow() throws StytchNoCurrentSessionError {
        if (getSessionToken() == null && getSessionJwt() == null) {
            throw new StytchNoCurrentSessionError();
        }
    }

    public final ConsumerAuthMethod getLastAuthMethodUsed$sdk_release() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            return (ConsumerAuthMethod) this.moshiLastAuthMethodUsedAdapter.fromJson(strLoadValue$sdk_release);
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

    public final String getMethodId() {
        return this.methodId;
    }

    public final boolean getPersistedSessionIdentifiersExist() {
        return (getSessionToken() == null && getSessionJwt() == null) ? false : true;
    }

    public final SessionData getSession() {
        String strLoadValue$sdk_release;
        SessionData sessionData;
        Date date;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_SESSION_DATA);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            sessionData = (SessionData) this.moshiSessionDataAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted SessionData";
            }
            stytchLog.e(message);
            sessionData = null;
        }
        if (sessionData == null || (date = sessionData.getExpiresAt()) == null) {
            date = new Date(0L);
        }
        if (!date.before(new Date())) {
            return sessionData;
        }
        revoke();
        return null;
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
        return strLoadValue$sdk_release;
    }

    public final UserData getUser() {
        String strLoadValue$sdk_release;
        synchronized (this) {
            strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(ConstantsKt.PREFERENCES_NAME_USER_DATA);
        }
        if (strLoadValue$sdk_release == null) {
            return null;
        }
        try {
            return (UserData) this.moshiUserDataAdapter.fromJson(strLoadValue$sdk_release);
        } catch (JsonDataException e) {
            StytchLog stytchLog = StytchLog.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "Error parsing persisted UserData";
            }
            stytchLog.e(message);
            return null;
        }
    }

    public final zkb getUserFlow() {
        return this.userFlow;
    }

    public final void revoke() {
        synchronized (this) {
            setSessionToken(null);
            setSessionJwt(null);
            setSession(null);
            setUser$sdk_release(null);
            setLastValidatedAt(new Date(0L));
        }
    }

    public final void setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod consumerAuthMethod) {
        if (consumerAuthMethod == null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED, null);
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_LAST_AUTH_METHOD_USED, this.moshiLastAuthMethodUsedAdapter.toJson(consumerAuthMethod));
        }
    }

    public final void setMethodId(String str) {
        this.methodId = str;
    }

    public final void setUser$sdk_release(UserData userData) {
        if (userData != null) {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_USER_DATA, this.moshiUserDataAdapter.toJson(userData));
            String lastAuthenticatedUserId = getLastAuthenticatedUserId();
            if (lastAuthenticatedUserId != null) {
                processPotentialBiometricRegistrationCleanups(userData, lastAuthenticatedUserId);
            } else {
                UserDataExtKt.keepLocalBiometricRegistrationsInSync(userData, this.storageHelper);
            }
            setLastAuthenticatedUserId(userData.getUserId());
        } else {
            this.storageHelper.saveValue$sdk_release(ConstantsKt.PREFERENCES_NAME_USER_DATA, null);
        }
        setLastValidatedAt(new Date());
        this._userFlow.d(userData);
    }

    public final void updateSession(String str, String str2, SessionData sessionData) {
        synchronized (this) {
            setSessionToken(str);
            setSessionJwt(str2);
            setSession(sessionData);
        }
    }
}
