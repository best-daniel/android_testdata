package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface af1 extends zb1, fkc {
    @Override // defpackage.zb1
    default ve1 a() {
        return q();
    }

    fh8 b();

    default boolean e() {
        return a().n() == 0;
    }

    kd1 g();

    default bd1 h() {
        return ed1.a;
    }

    default boolean l() {
        return false;
    }

    void m(ArrayList arrayList);

    void n(ArrayList arrayList);

    default boolean o() {
        return true;
    }

    ye1 q();

    n67 release();

    default void c() {
    }

    default void j(bd1 bd1Var) {
    }

    default void k(boolean z) {
    }

    default void p(boolean z) {
    }
}
