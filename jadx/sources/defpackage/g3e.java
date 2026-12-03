package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g3e extends z6e {
    public static final /* synthetic */ int f = 0;
    public final SocketAddress a;
    public final InetSocketAddress b;
    public final Map c;
    public final String d;
    public final String e;

    public /* synthetic */ g3e(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, Map map, String str, String str2) {
        crf.l(inetSocketAddress, "proxyAddress");
        crf.l(inetSocketAddress2, "targetAddress");
        crf.s(!inetSocketAddress.isUnresolved(), "The proxy address %s is not resolved", inetSocketAddress);
        this.a = inetSocketAddress;
        this.b = inetSocketAddress2;
        this.c = map;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g3e)) {
            return false;
        }
        g3e g3eVar = (g3e) obj;
        return jmf.a(this.a, g3eVar.a) && jmf.a(this.b, g3eVar.b) && jmf.a(this.c, g3eVar.c) && jmf.a(this.d, g3eVar.d) && jmf.a(this.e, g3eVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.d, this.e, this.c});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(this.a, "proxyAddr");
        m30VarG.f(this.b, "targetAddr");
        m30VarG.f(this.c, "headers");
        m30VarG.f(this.d, "username");
        m30VarG.c("hasPassword", this.e != null);
        return m30VarG.toString();
    }
}
