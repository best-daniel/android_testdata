package androidx.credentials.exceptions;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class NoCredentialException extends GetCredentialException {
    public NoCredentialException(String str) {
        super(str, "android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL");
    }
}
