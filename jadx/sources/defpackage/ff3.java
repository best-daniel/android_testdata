package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ff3 extends hf3 {
    public final iq3 a;

    public ff3(iq3 iq3Var) {
        this.a = iq3Var;
    }

    @Override // defpackage.hf3
    public final KSerializer a(List list) {
        list.getClass();
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ff3) && ((ff3) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
