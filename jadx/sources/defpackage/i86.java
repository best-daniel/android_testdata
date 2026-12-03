package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i86 implements ex6, Serializable {
    public final Object a;

    public i86(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.ex6
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ex6
    public final Object getValue() {
        return this.a;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
