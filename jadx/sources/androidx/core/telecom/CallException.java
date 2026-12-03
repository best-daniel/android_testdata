package androidx.core.telecom;

import defpackage.ch0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CallException extends RuntimeException {
    public final int a;

    public CallException(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CallException) {
            return this.a == ((CallException) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return ch0.h(this.a, "])", new StringBuilder("CallException(code=["));
    }
}
