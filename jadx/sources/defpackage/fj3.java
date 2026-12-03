package defpackage;

import androidx.credentials.exceptions.CreateCredentialException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fj3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ kj3 b;
    public final /* synthetic */ CreateCredentialException c;

    public /* synthetic */ fj3(kj3 kj3Var, CreateCredentialException createCredentialException, int i) {
        this.a = i;
        this.b = kj3Var;
        this.c = createCredentialException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        CreateCredentialException createCredentialException = this.c;
        kj3 kj3Var = this.b;
        switch (i) {
            case 0:
                vi3 vi3Var = kj3Var.e;
                if (vi3Var != null) {
                    vi3Var.a(createCredentialException);
                    return;
                } else {
                    rg6.l("callback");
                    throw null;
                }
            default:
                vi3 vi3Var2 = kj3Var.e;
                if (vi3Var2 != null) {
                    vi3Var2.a(createCredentialException);
                    return;
                } else {
                    rg6.l("callback");
                    throw null;
                }
        }
    }
}
