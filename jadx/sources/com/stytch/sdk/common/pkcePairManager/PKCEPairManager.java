package com.stytch.sdk.common.pkcePairManager;

import com.stytch.sdk.common.PKCECodePair;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface PKCEPairManager {
    void clearPKCECodePair();

    PKCECodePair generateAndReturnPKCECodePair();

    PKCECodePair getPKCECodePair();
}
