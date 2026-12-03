package defpackage;

import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ej3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ kj3 b;

    public /* synthetic */ ej3(kj3 kj3Var, int i) {
        this.a = i;
        this.b = kj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        kj3 kj3Var = this.b;
        switch (i) {
            case 0:
                vi3 vi3Var = kj3Var.e;
                if (vi3Var != null) {
                    vi3Var.a(new CreatePublicKeyCredentialDomException(new a1(26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    rg6.l("callback");
                    throw null;
                }
            default:
                vi3 vi3Var2 = kj3Var.e;
                if (vi3Var2 != null) {
                    vi3Var2.a(new CreateCredentialUnknownException("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context."));
                    return;
                } else {
                    rg6.l("callback");
                    throw null;
                }
        }
    }
}
