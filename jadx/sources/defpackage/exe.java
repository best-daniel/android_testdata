package defpackage;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class exe implements kff {
    public final m7e a;
    public final jgf b;
    public final mff c;

    public exe(m7e m7eVar, jgf jgfVar, mff mffVar) {
        this.a = m7eVar;
        this.b = jgfVar;
        this.c = mffVar;
    }

    public static final int a(Task task) {
        if (task.isSuccessful()) {
            return 2;
        }
        Exception exception = task.getException();
        exception.getClass();
        int statusCode = (exception instanceof ApiException ? (ApiException) exception : new ApiException(new Status(13, exception.getMessage(), null, null))).getStatusCode();
        if (statusCode != 7) {
            return statusCode != 15 ? 1 : 3;
        }
        return 4;
    }

    public final bod b() {
        Locale localeB = this.c.b();
        Locale locale = Locale.getDefault();
        bod bodVarP = cod.p();
        String languageTag = localeB.toLanguageTag();
        bodVarP.i();
        ((cod) bodVarP.b).q(languageTag);
        if (!localeB.equals(locale)) {
            String languageTag2 = locale.toLanguageTag();
            bodVarP.i();
            ((cod) bodVarP.b).r(languageTag2);
        }
        return bodVarP;
    }

    public final void c(wkd wkdVar, int i, dle dleVar) {
        mmd mmdVarG = rsf.g(this.b, i, dleVar);
        mmdVarG.n(16);
        mmdVarG.i();
        ((nmd) mmdVarG.b).u(wkdVar);
        mmdVarG.m(this.c.a());
        this.a.h(mmdVarG);
    }
}
