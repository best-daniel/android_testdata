package defpackage;

import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eae extends s6e {
    public static final boolean a;

    static {
        boolean z = false;
        try {
            Class.forName("android.app.Application", false, eae.class.getClassLoader());
            z = true;
        } catch (Exception unused) {
        }
        a = z;
    }

    @Override // defpackage.g6e
    public final r6e a(URI uri, e6e e6eVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        crf.l(path, "targetPath");
        crf.i(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String strSubstring = path.substring(1);
        uri.getAuthority();
        return new dae(strSubstring, e6eVar, abe.p, new qmb(), a);
    }

    @Override // defpackage.g6e
    public final r6e b(r7e r7eVar, e6e e6eVar) {
        String string = null;
        if (!"dns".equals(r7eVar.a)) {
            return null;
        }
        String str = r7eVar.e;
        x56 x56VarO = b66.o();
        r7e.b(str, x56VarO);
        up9 up9VarG = x56VarO.g();
        crf.i(!up9VarG.isEmpty(), "expected 1 path segment in target %s but found %s", r7eVar, up9VarG);
        String str2 = (String) up9VarG.get(0);
        if (r7eVar.c != null) {
            StringBuilder sb = new StringBuilder();
            r7eVar.c(sb);
            string = sb.toString();
        }
        r7e.e(string);
        return new dae(str2, e6eVar, abe.p, new qmb(), a);
    }

    @Override // defpackage.s6e
    public final Collection c() {
        return Collections.singleton(InetSocketAddress.class);
    }
}
