package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fie extends iie {
    public final Method e;
    public final Method f;

    public /* synthetic */ fie(Provider provider, Method method, Method method2) {
        super(provider);
        this.e = method;
        this.f = method2;
    }

    @Override // defpackage.iie
    public final void a(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jie jieVar = (jie) it.next();
            if (jieVar != jie.HTTP_1_0) {
                arrayList.add(jieVar.a);
            }
        }
        try {
            this.e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e) {
            ms4.l(e);
        } catch (InvocationTargetException e2) {
            ms4.l(e2);
        }
    }

    @Override // defpackage.iie
    public final String b(SSLSocket sSLSocket) {
        try {
            return (String) this.f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e) {
            ms4.l(e);
            return null;
        } catch (InvocationTargetException e2) {
            ms4.l(e2);
            return null;
        }
    }

    @Override // defpackage.iie
    public final int c() {
        return 1;
    }
}
