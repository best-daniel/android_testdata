package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cq4 {
    public static final xec a = new xec(e43.Y, e43.Z);
    public static final rib b = uhd.g(0.0f, 400.0f, null, 5);
    public static final rib c;
    public static final rib d;

    static {
        Map map = vuc.a;
        c = uhd.g(0.0f, 400.0f, new pa6(4294967297L), 1);
        d = uhd.g(0.0f, 400.0f, new xa6(4294967297L), 1);
    }

    public static final hq4 a(fs0 fs0Var, f05 f05Var, Function1 function1, boolean z) {
        return new hq4(new hdc((sw4) null, (e9b) null, new so1(fs0Var, f05Var, function1, z), (haa) null, (LinkedHashMap) null, 123));
    }

    public static hq4 b(f05 f05Var, int i) {
        if ((i & 1) != 0) {
            f05Var = uhd.g(0.0f, 400.0f, null, 5);
        }
        return new hq4(new hdc(new sw4(f05Var), (e9b) null, (so1) null, (haa) null, (LinkedHashMap) null, 126));
    }

    public static ht4 c(f05 f05Var, int i) {
        if ((i & 1) != 0) {
            f05Var = uhd.g(0.0f, 400.0f, null, 5);
        }
        return new ht4(new hdc(new sw4(f05Var), (e9b) null, (so1) null, (haa) null, (LinkedHashMap) null, 126));
    }

    public static hq4 d(f05 f05Var, float f) {
        return new hq4(new hdc((sw4) null, (e9b) null, (so1) null, new haa(f, icc.b, f05Var), (LinkedHashMap) null, 119));
    }

    public static ht4 e(f05 f05Var, float f) {
        return new ht4(new hdc((sw4) null, (e9b) null, (so1) null, new haa(f, icc.b, f05Var), (LinkedHashMap) null, 119));
    }

    public static final ht4 f(fs0 fs0Var, f05 f05Var, Function1 function1, boolean z) {
        return new ht4(new hdc((sw4) null, (e9b) null, new so1(fs0Var, f05Var, function1, z), (haa) null, (LinkedHashMap) null, 123));
    }

    public static final hq4 g(f05 f05Var, Function1 function1) {
        return new hq4(new hdc((sw4) null, new e9b(f05Var, new z51(1, function1)), (so1) null, (haa) null, (LinkedHashMap) null, 125));
    }

    public static final ht4 h(f05 f05Var, Function1 function1) {
        return new ht4(new hdc((sw4) null, new e9b(f05Var, new z51(2, function1)), (so1) null, (haa) null, (LinkedHashMap) null, 125));
    }
}
