package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bo6 extends d {
    public final boolean a;
    public final SerialDescriptor b;
    public final String c;

    public bo6(Object obj, boolean z, SerialDescriptor serialDescriptor) {
        obj.getClass();
        this.a = z;
        this.b = serialDescriptor;
        this.c = obj.toString();
        if (serialDescriptor == null || serialDescriptor.isInline()) {
            return;
        }
        oq3.n("Failed requirement.");
        throw null;
    }

    @Override // kotlinx.serialization.json.d
    public final String a() {
        return this.c;
    }

    @Override // kotlinx.serialization.json.d
    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bo6.class != obj.getClass()) {
            return false;
        }
        bo6 bo6Var = (bo6) obj;
        return this.a == bo6Var.a && rg6.d(this.c, bo6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    @Override // kotlinx.serialization.json.d
    public final String toString() {
        boolean z = this.a;
        String str = this.c;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        kob.a(sb, str);
        return sb.toString();
    }
}
