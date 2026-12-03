package defpackage;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h9a implements e9a, v9a {
    public final /* synthetic */ f9a a;
    public c37 b;
    public t9a c;

    public h9a(f9a f9aVar) {
        this.a = f9aVar;
        Object objD = f9aVar.d("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objD instanceof Bundle ? (Bundle) objD : null;
        if (bundle != null && this.c == null) {
            t9a t9aVar = new t9a(new u9a(this, new nd6(this, 28)));
            this.c = t9aVar;
            t9aVar.a(bundle);
        }
        f9aVar.a("androidx.savedstate.SavedStateRegistry", new nd6(this, 26));
    }

    @Override // defpackage.e9a
    public final d9a a(String str, ma5 ma5Var) {
        return this.a.a(str, ma5Var);
    }

    @Override // defpackage.e9a
    public final boolean b(Object obj) {
        return this.a.b(obj);
    }

    @Override // defpackage.e9a
    public final Map c() {
        return this.a.c();
    }

    @Override // defpackage.e9a
    public final Object d(String str) {
        return this.a.d(str);
    }

    @Override // defpackage.a37
    public final j27 getLifecycle() {
        c37 c37Var = this.b;
        if (c37Var != null) {
            return c37Var;
        }
        c37 c37Var2 = new c37(this, false);
        this.b = c37Var2;
        return c37Var2;
    }

    @Override // defpackage.v9a
    public final s9a getSavedStateRegistry() {
        t9a t9aVar = this.c;
        if (t9aVar == null) {
            t9a t9aVar2 = new t9a(new u9a(this, new nd6(this, 28)));
            this.c = t9aVar2;
            t9aVar2.a(null);
            t9aVar = t9aVar2;
        }
        return t9aVar.b;
    }
}
