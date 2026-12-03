package androidx.credentials.exceptions.publickeycredential;

import defpackage.a1;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CreatePublicKeyCredentialDomException extends CreatePublicKeyCredentialException {
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public CreatePublicKeyCredentialDomException(a1 a1Var, String str) {
        String strConcat = "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(a1Var.a);
        super(str, strConcat);
        if (strConcat.length() > 0) {
            return;
        }
        oq3.n("type must not be empty");
        throw null;
    }
}
