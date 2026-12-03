package com.stytch.sdk.consumer.extensions;

import com.stytch.sdk.common.StorageHelper;
import com.stytch.sdk.common.network.models.BiometricRegistrations;
import com.stytch.sdk.consumer.biometrics.BiometricsImplKt;
import com.stytch.sdk.consumer.network.models.UserData;
import defpackage.kv2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UserDataExtKt {
    public static final void keepLocalBiometricRegistrationsInSync(UserData userData, StorageHelper storageHelper) {
        userData.getClass();
        storageHelper.getClass();
        String strLoadValue$sdk_release = storageHelper.loadValue$sdk_release(BiometricsImplKt.LAST_USED_BIOMETRIC_REGISTRATION_ID);
        if (strLoadValue$sdk_release != null) {
            List<BiometricRegistrations> biometricRegistrations = userData.getBiometricRegistrations();
            ArrayList arrayList = new ArrayList(kv2.d(biometricRegistrations, 10));
            Iterator<T> it = biometricRegistrations.iterator();
            while (it.hasNext()) {
                arrayList.add(((BiometricRegistrations) it.next()).getId());
            }
            if (arrayList.contains(strLoadValue$sdk_release)) {
                return;
            }
            storageHelper.deleteAllBiometricsKeys$sdk_release();
        }
    }
}
