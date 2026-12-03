package androidx.credentials.exceptions;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CreateCredentialCustomException extends CreateCredentialException {
    public CreateCredentialCustomException(String str, String str2) {
        super(str2, str);
        if (str.length() > 0) {
            return;
        }
        oq3.n("type must not be empty");
        throw null;
    }
}
