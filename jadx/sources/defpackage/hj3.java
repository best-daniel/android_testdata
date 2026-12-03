package defpackage;

import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hj3 extends mv6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kj3 b;
    public final /* synthetic */ JSONException c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj3(kj3 kj3Var, JSONException jSONException, int i) {
        super(0);
        this.a = i;
        this.b = kj3Var;
        this.c = jSONException;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        final JSONException jSONException = this.c;
        final kj3 kj3Var = this.b;
        switch (i) {
            case 0:
                Executor executor = kj3Var.f;
                if (executor == null) {
                    rg6.l("executor");
                    throw null;
                }
                final int i2 = 0;
                executor.execute(new Runnable() { // from class: gj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        JSONException jSONException2 = jSONException;
                        kj3 kj3Var2 = kj3Var;
                        switch (i3) {
                            case 0:
                                vi3 vi3Var = kj3Var2.e;
                                if (vi3Var != null) {
                                    vi3Var.a(new CreatePublicKeyCredentialDomException(new a1(4), jSONException2.getMessage()));
                                    return;
                                } else {
                                    rg6.l("callback");
                                    throw null;
                                }
                            default:
                                vi3 vi3Var2 = kj3Var2.e;
                                if (vi3Var2 == null) {
                                    rg6.l("callback");
                                    throw null;
                                }
                                String message = jSONException2.getMessage();
                                vi3Var2.a((message == null || message.length() <= 0) ? new CreatePublicKeyCredentialDomException(new a1(4), "Unknown error") : new CreatePublicKeyCredentialDomException(new a1(4), message));
                                return;
                        }
                    }
                });
                return iicVar;
            default:
                Executor executor2 = kj3Var.f;
                if (executor2 == null) {
                    rg6.l("executor");
                    throw null;
                }
                final int i3 = 1;
                executor2.execute(new Runnable() { // from class: gj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        JSONException jSONException2 = jSONException;
                        kj3 kj3Var2 = kj3Var;
                        switch (i4) {
                            case 0:
                                vi3 vi3Var = kj3Var2.e;
                                if (vi3Var != null) {
                                    vi3Var.a(new CreatePublicKeyCredentialDomException(new a1(4), jSONException2.getMessage()));
                                    return;
                                } else {
                                    rg6.l("callback");
                                    throw null;
                                }
                            default:
                                vi3 vi3Var2 = kj3Var2.e;
                                if (vi3Var2 == null) {
                                    rg6.l("callback");
                                    throw null;
                                }
                                String message = jSONException2.getMessage();
                                vi3Var2.a((message == null || message.length() <= 0) ? new CreatePublicKeyCredentialDomException(new a1(4), "Unknown error") : new CreatePublicKeyCredentialDomException(new a1(4), message));
                                return;
                        }
                    }
                });
                return iicVar;
        }
    }
}
