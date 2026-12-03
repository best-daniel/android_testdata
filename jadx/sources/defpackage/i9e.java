package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i9e implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ nce b;

    public i9e(nce nceVar, long j) {
        this.a = j;
        this.b = nceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.a;
        long jAbs = Math.abs(j) / 1000000000;
        long jAbs2 = Math.abs(j) % 1000000000;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb.append("Deadline CallOptions was exceeded after ");
        }
        sb.append(jAbs);
        sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s waiting for ");
        nce nceVar = this.b;
        sb.append(nceVar.a);
        nceVar.g(f7e.h.e(sb.toString()), true);
    }
}
