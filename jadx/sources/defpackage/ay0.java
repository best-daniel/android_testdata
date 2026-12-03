package defpackage;

import java.security.PrivilegedAction;
import java.security.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class ay0 implements PrivilegedAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ by0 d;

    public ay0(by0 by0Var, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = by0Var;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String str = this.a;
        String str2 = this.b;
        by0 by0Var = this.d;
        Provider.Service service = super/*java.security.Provider*/.getService(str, str2);
        if (service == null || service.getClassName() == null) {
            return null;
        }
        by0Var.a.put(this.c, service);
        by0Var.remove(service.getType() + "." + service.getAlgorithm());
        by0Var.putService(service);
        return service;
    }
}
