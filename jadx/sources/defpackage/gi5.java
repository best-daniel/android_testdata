package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gi5 extends li5 {
    public final int b;
    public final boolean c;

    public gi5(int i, boolean z) {
        super("GRAPH_ERROR");
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.li5
    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(cameraError=");
        sb.append((Object) ae1.a(this.b));
        sb.append(", willAttemptRetry=");
        return oe9.o(sb, this.c, ')');
    }
}
