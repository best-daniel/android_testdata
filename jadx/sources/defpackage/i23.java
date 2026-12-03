package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface i23 {
    default Object a(Class cls) {
        return i(ei9.a(cls));
    }

    default Set c(ei9 ei9Var) {
        return (Set) g(ei9Var).get();
    }

    default xe9 d(Class cls) {
        return h(ei9.a(cls));
    }

    xe9 g(ei9 ei9Var);

    xe9 h(ei9 ei9Var);

    default Object i(ei9 ei9Var) {
        xe9 xe9VarH = h(ei9Var);
        if (xe9VarH == null) {
            return null;
        }
        return xe9VarH.get();
    }
}
