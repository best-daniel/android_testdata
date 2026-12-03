package defpackage;

import androidx.credentials.exceptions.GetCredentialException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ bj3 b;
    public final /* synthetic */ GetCredentialException c;

    public /* synthetic */ aj3(bj3 bj3Var, GetCredentialException getCredentialException, int i) {
        this.a = i;
        this.b = bj3Var;
        this.c = getCredentialException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        GetCredentialException getCredentialException = this.c;
        bj3 bj3Var = this.b;
        switch (i) {
            case 0:
                bj3Var.e().a(getCredentialException);
                break;
            default:
                bj3Var.e().a(getCredentialException);
                break;
        }
    }
}
