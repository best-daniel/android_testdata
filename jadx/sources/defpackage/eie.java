package defpackage;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eie extends iie {
    public final s4e e;
    public final s4e f;
    public final s4e g;
    public final s4e h;
    public final int i;

    public eie(s4e s4eVar, s4e s4eVar2, s4e s4eVar3, s4e s4eVar4, Provider provider, int i) {
        super(provider);
        this.e = s4eVar;
        this.f = s4eVar2;
        this.g = s4eVar3;
        this.h = s4eVar4;
        this.i = i;
    }

    @Override // defpackage.iie
    public final void a(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.e.b(new Object[]{Boolean.TRUE}, sSLSocket);
            this.f.b(new Object[]{str}, sSLSocket);
        }
        Class<?> cls = sSLSocket.getClass();
        s4e s4eVar = this.h;
        if (s4eVar.f(cls) != null) {
            s4eVar.c(new Object[]{iie.e(list)}, sSLSocket);
        }
    }

    @Override // defpackage.iie
    public final String b(SSLSocket sSLSocket) {
        byte[] bArr;
        Class<?> cls = sSLSocket.getClass();
        s4e s4eVar = this.g;
        if (s4eVar.f(cls) == null || (bArr = (byte[]) s4eVar.c(new Object[0], sSLSocket)) == null) {
            return null;
        }
        return new String(bArr, lie.b);
    }

    @Override // defpackage.iie
    public final int c() {
        return this.i;
    }
}
