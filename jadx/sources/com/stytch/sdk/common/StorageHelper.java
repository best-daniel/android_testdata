package com.stytch.sdk.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.stytch.sdk.common.extensions.ContextExtKt;
import com.stytch.sdk.consumer.biometrics.BiometricsImplKt;
import com.stytch.sdk.consumer.biometrics.BiometricsProviderImplKt;
import defpackage.bb5;
import defpackage.cf3;
import defpackage.dm6;
import defpackage.f6f;
import defpackage.fv3;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.q84;
import defpackage.qkf;
import defpackage.rg6;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StorageHelper {
    public static final int $stable;
    public static final StorageHelper INSTANCE = new StorageHelper();
    private static final KeyStore keyStore;
    public static SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: com.stytch.sdk.common.StorageHelper$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.StorageHelper$initialize$1", f = "StorageHelper.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$context = context;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$context, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException, CertificateException {
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            SharedPreferences sharedPreferences = StorageHelper.sharedPreferences;
            iic iicVar = iic.a;
            if (sharedPreferences != null) {
                return iicVar;
            }
            StorageHelper.keyStore.load(null);
            if (!StorageHelper.keyStore.containsAlias(EncryptionManager.MASTER_KEY_ALIAS)) {
                ContextExtKt.clearPreferences(this.$context, kv2.n(StorageHelperKt.STYTCH_PREFERENCES_FILE_NAME, EncryptionManager.KEY_PREFERENCES_FILE_NAME));
            }
            EncryptionManager.INSTANCE.createNewKeys(this.$context, StorageHelper.keyStore);
            StorageHelper.INSTANCE.setSharedPreferences$sdk_release(this.$context.getSharedPreferences(StorageHelperKt.STYTCH_PREFERENCES_FILE_NAME, 0));
            return iicVar;
        }
    }

    static {
        KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
        keyStore2.getClass();
        keyStore = keyStore2;
        $stable = 8;
    }

    private StorageHelper() {
    }

    public static /* synthetic */ boolean getBoolean$sdk_release$default(StorageHelper storageHelper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return storageHelper.getBoolean$sdk_release(str, z);
    }

    public static /* synthetic */ long getLong$sdk_release$default(StorageHelper storageHelper, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return storageHelper.getLong$sdk_release(str, j);
    }

    public final boolean checkIfKeysetIsUsingKeystore$sdk_release() {
        try {
            return EncryptionManager.INSTANCE.isKeysetUsingKeystore();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void deleteAllBiometricsKeys$sdk_release() throws KeyStoreException {
        Iterator<T> it = BiometricsImplKt.getKEYS_REQUIRED_FOR_REGISTRATION().iterator();
        while (it.hasNext()) {
            INSTANCE.deletePreference$sdk_release((String) it.next());
        }
        keyStore.deleteEntry(BiometricsProviderImplKt.BIOMETRIC_KEY_NAME);
    }

    public final boolean deletePreference$sdk_release(String str) {
        str.getClass();
        try {
            SharedPreferences.Editor editorEdit = getSharedPreferences$sdk_release().edit();
            editorEdit.remove(str);
            editorEdit.apply();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean getBoolean$sdk_release(String str, boolean z) {
        str.getClass();
        try {
            return getSharedPreferences$sdk_release().getBoolean(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    public final long getLong$sdk_release(String str, long j) {
        str.getClass();
        try {
            return getSharedPreferences$sdk_release().getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    public final SharedPreferences getSharedPreferences$sdk_release() {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        rg6.l("sharedPreferences");
        throw null;
    }

    public final dm6 initialize(Context context) {
        context.getClass();
        cf3 cf3VarA = qkf.a(f6f.b());
        fv3 fv3Var = q84.a;
        return wye.e(cf3VarA, ut3.c, null, new AnonymousClass1(context, null), 2);
    }

    public final String loadValue$sdk_release(String str) {
        str.getClass();
        try {
            String string = getSharedPreferences$sdk_release().getString(str, null);
            if (string != null && string.length() != 0) {
                return EncryptionManager.INSTANCE.decryptString(string);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final boolean preferenceExists$sdk_release(String str) {
        str.getClass();
        try {
            return getSharedPreferences$sdk_release().contains(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void saveBoolean$sdk_release(String str, boolean z) {
        str.getClass();
        SharedPreferences.Editor editorEdit = getSharedPreferences$sdk_release().edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final void saveLong$sdk_release(String str, long j) {
        str.getClass();
        SharedPreferences.Editor editorEdit = getSharedPreferences$sdk_release().edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public final void saveValue$sdk_release(String str, String str2) {
        str.getClass();
        if (str2 == null || str2.length() == 0) {
            SharedPreferences.Editor editorEdit = getSharedPreferences$sdk_release().edit();
            editorEdit.putString(str, null);
            editorEdit.apply();
        } else {
            String strEncryptString = EncryptionManager.INSTANCE.encryptString(str2);
            SharedPreferences.Editor editorEdit2 = getSharedPreferences$sdk_release().edit();
            editorEdit2.putString(str, strEncryptString);
            editorEdit2.apply();
        }
    }

    public final void setSharedPreferences$sdk_release(SharedPreferences sharedPreferences2) {
        sharedPreferences2.getClass();
        sharedPreferences = sharedPreferences2;
    }

    public static /* synthetic */ void getSharedPreferences$sdk_release$annotations() {
    }
}
