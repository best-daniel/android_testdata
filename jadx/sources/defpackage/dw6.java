package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface dw6 extends r14 {
    default int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        return d(new xg6(nl7Var, nl7Var.getLayoutDirection()), new tt3(fs7Var, af8.a, bf8.a, 2), dd3.b(0, 0, 0, i, 7)).getWidth();
    }

    ks7 d(ls7 ls7Var, fs7 fs7Var, long j);

    default int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        return d(new xg6(nl7Var, nl7Var.getLayoutDirection()), new tt3(fs7Var, af8.b, bf8.b, 2), dd3.b(0, i, 0, 0, 13)).getHeight();
    }

    default int g(nl7 nl7Var, fs7 fs7Var, int i) {
        return d(new xg6(nl7Var, nl7Var.getLayoutDirection()), new tt3(fs7Var, af8.b, bf8.a, 2), dd3.b(0, 0, 0, i, 7)).getWidth();
    }

    default int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        return d(new xg6(nl7Var, nl7Var.getLayoutDirection()), new tt3(fs7Var, af8.a, bf8.b, 2), dd3.b(0, i, 0, 0, 13)).getHeight();
    }
}
