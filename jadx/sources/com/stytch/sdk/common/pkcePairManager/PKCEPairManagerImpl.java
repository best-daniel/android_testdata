package com.stytch.sdk.common.pkcePairManager;

import com.stytch.sdk.common.EncryptionManager;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StorageHelper;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PKCEPairManagerImpl implements PKCEPairManager {
    public static final int $stable = 8;
    private final EncryptionManager encryptionManager;
    private final StorageHelper storageHelper;

    public PKCEPairManagerImpl(StorageHelper storageHelper, EncryptionManager encryptionManager) {
        storageHelper.getClass();
        encryptionManager.getClass();
        this.storageHelper = storageHelper;
        this.encryptionManager = encryptionManager;
    }

    @Override // com.stytch.sdk.common.pkcePairManager.PKCEPairManager
    public void clearPKCECodePair() {
        this.storageHelper.deletePreference$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE);
        this.storageHelper.deletePreference$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
    }

    @Override // com.stytch.sdk.common.pkcePairManager.PKCEPairManager
    public PKCECodePair generateAndReturnPKCECodePair() {
        String strGenerateCodeVerifier = this.encryptionManager.generateCodeVerifier();
        String strEncryptCodeChallengeFromVerifier = this.encryptionManager.encryptCodeChallengeFromVerifier(strGenerateCodeVerifier);
        this.storageHelper.saveValue$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, strEncryptCodeChallengeFromVerifier);
        this.storageHelper.saveValue$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, strGenerateCodeVerifier);
        return new PKCECodePair(strEncryptCodeChallengeFromVerifier, strGenerateCodeVerifier, null, 4, null);
    }

    @Override // com.stytch.sdk.common.pkcePairManager.PKCEPairManager
    public PKCECodePair getPKCECodePair() {
        String strLoadValue$sdk_release = this.storageHelper.loadValue$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE);
        String strLoadValue$sdk_release2 = this.storageHelper.loadValue$sdk_release(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        if (strLoadValue$sdk_release == null || strLoadValue$sdk_release.length() == 0 || strLoadValue$sdk_release2 == null || strLoadValue$sdk_release2.length() == 0) {
            return null;
        }
        return new PKCECodePair(strLoadValue$sdk_release, strLoadValue$sdk_release2, null, 4, null);
    }
}
