package defpackage;

import androidx.compose.ui.Modifier;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cof {
    public static z64 a(m0 m0Var, int i) {
        z64 j4aVar;
        if (m0Var.r(x78.a)) {
            j4aVar = new f4a();
        } else {
            if (!m0Var.r(x78.m)) {
                ms4.m(m0Var, "unrecognized digest OID: ");
                return null;
            }
            j4aVar = new j4a(256);
        }
        return (x78.m.r(m0Var) || j4aVar.f() != i) ? new b74(i, 1, j4aVar) : j4aVar;
    }

    public static void b(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
    }

    public static void c(long j, int i, byte[] bArr) {
        b(bArr, (int) (j >>> 32), i);
        b(bArr, (int) (j & 4294967295L), i + 4);
    }

    public static final Modifier d(Modifier modifier, u5c u5cVar, Function1 function1, h3c h3cVar, Function1 function2) {
        return modifier.e(new e2c(u5cVar, function1, h3cVar, function2));
    }

    public static final fn9 e(fn9 fn9Var, uv6 uv6Var, uv6 uv6Var2) {
        if (!uv6Var.r() || !uv6Var2.r()) {
            return fn9.e;
        }
        return lq3.h(uv6Var2.I(j3f.e(uv6Var), fn9Var.f()), fn9Var.e());
    }

    public static final void f(StringBuilder sb, Iterator it, um6 um6Var) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(um6.b(entry.getKey()));
            sb.append(" : ");
            sb.append(um6.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(um6.b(entry2.getKey()));
                sb.append(" : ");
                sb.append(um6.b(entry2.getValue()));
            }
        }
    }
}
