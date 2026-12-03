package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class exa {
    public static final List k = kv2.n("CREATE TABLE documents (key TEXT PRIMARY KEY, kind TEXT NOT NULL, etag TEXT NOT NULL, validated_at REAL NOT NULL, shown_until REAL, stale INTEGER NOT NULL, bytes INTEGER NOT NULL)", "CREATE TABLE bodies (key TEXT PRIMARY KEY, body BLOB NOT NULL)", "CREATE TABLE session_source (id INTEGER PRIMARY KEY CHECK (id = 0), language TEXT NOT NULL, schema INTEGER NOT NULL, body BLOB NOT NULL)");
    public final File a;
    public final File b;
    public final vy c;
    public final cf3 d;
    public final oh3 e;
    public final ma5 f;
    public final cf3 g;
    public zw9 h;
    public final clb i;
    public final am9 j;

    public exa(File file, File file2, vy vyVar, cf3 cf3Var) {
        fv3 fv3Var = q84.a;
        oh3 oh3VarT = ut3.c.t(1);
        osa osaVar = new osa(3);
        this.a = file;
        this.b = file2;
        this.c = vyVar;
        this.d = cf3Var;
        this.e = oh3VarT;
        this.f = osaVar;
        this.g = qkf.a(jkf.u(f6f.b(), oh3VarT));
        clb clbVarA = anf.a(null);
        this.i = clbVarA;
        this.j = qj1.c(clbVarA);
    }

    public final String a() {
        Object ev9Var;
        try {
            ev9Var = sz4.l(this.b, zq1.a);
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        return (String) ev9Var;
    }

    public final zw9 b(String str) {
        zw9 zw9Var = this.h;
        if (zw9Var == null || !rg6.d((String) ((u67) zw9Var.b).c, str)) {
            return null;
        }
        return zw9Var;
    }

    public final void c() {
        File file = this.b;
        file.delete();
        String strA = a();
        if (strA == null || strA.length() == 0) {
            return;
        }
        try {
            sz4.o(file, "");
        } catch (Throwable unused) {
        }
    }
}
