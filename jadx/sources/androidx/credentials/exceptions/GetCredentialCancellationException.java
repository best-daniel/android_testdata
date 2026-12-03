package androidx.credentials.exceptions;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class GetCredentialCancellationException extends GetCredentialException {
    public GetCredentialCancellationException(String str) {
        super(str, "android.credentials.GetCredentialException.TYPE_USER_CANCELED");
    }
}
