package defpackage;

import java.security.KeyPair;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ht9 {
    public final KeyPair a;
    public final String b;

    public ht9(KeyPair keyPair) {
        this.a = keyPair;
        String strEncodeToString = Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
        strEncodeToString.getClass();
        this.b = strEncodeToString;
    }
}
