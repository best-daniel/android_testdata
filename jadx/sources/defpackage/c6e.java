package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface c6e {
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    default void a(k5e k5eVar, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == k5eVar.b.size()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        b66 b66Var = k5eVar.b;
        b66 b66Var2 = k5eVar.c;
        crf.d("Incorrect number of required labels provided. Expected: %s", b66Var.size(), z);
        crf.d("Incorrect number of optional labels provided. Expected: %s", b66Var2.size(), list2 != null && list2.size() == b66Var2.size());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    default void c(k5e k5eVar, long j, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == k5eVar.b.size()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        b66 b66Var = k5eVar.b;
        b66 b66Var2 = k5eVar.c;
        crf.d("Incorrect number of required labels provided. Expected: %s", b66Var.size(), z);
        crf.d("Incorrect number of optional labels provided. Expected: %s", b66Var2.size(), list2 != null && list2.size() == b66Var2.size());
    }
}
