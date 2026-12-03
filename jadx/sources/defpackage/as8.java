package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class as8 extends rof {
    public final /* synthetic */ int c = 1;
    public final Method d;
    public final int e;
    public final hg3 f;
    public final Object g;

    public as8(Method method, int i, hg3 hg3Var, String str) {
        this.d = method;
        this.e = i;
        this.f = hg3Var;
        this.g = str;
    }

    @Override // defpackage.rof
    public final void a(xs9 xs9Var, Object obj) {
        int i = this.c;
        hg3 hg3Var = this.f;
        Object obj2 = this.g;
        Method method = this.d;
        int i2 = this.e;
        switch (i) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    xs9Var.c((Headers) obj2, (RequestBody) hg3Var.d(obj));
                    return;
                } catch (IOException e) {
                    throw lof.m(method, i2, "Unable to convert " + obj + " to RequestBody", e);
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw lof.m(method, i2, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw lof.m(method, i2, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw lof.m(method, i2, oe9.m("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String[] strArr = {"Content-Disposition", oe9.m("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2};
                    Headers headers = Headers.b;
                    xs9Var.c(Headers.Companion.a(strArr), (RequestBody) hg3Var.d(value));
                }
                return;
        }
    }

    public as8(Method method, int i, Headers headers, hg3 hg3Var) {
        this.d = method;
        this.e = i;
        this.g = headers;
        this.f = hg3Var;
    }
}
