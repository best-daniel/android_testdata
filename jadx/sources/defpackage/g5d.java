package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g5d extends s3a {
    public u3a c;

    @Override // defpackage.rd5
    public final String b() {
        StringBuilder sb = new StringBuilder("z=");
        ListIterator<E> listIterator = this.c.listIterator();
        int i = 0;
        while (listIterator.hasNext()) {
            f5d f5dVar = (f5d) listIterator.next();
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(f5dVar.b());
            i++;
        }
        sb.append("\r\n");
        return sb.toString();
    }

    @Override // defpackage.rd5
    public final Object clone() {
        g5d g5dVar = (g5d) super.clone();
        u3a u3aVar = this.c;
        if (u3aVar != null) {
            g5dVar.c = (u3a) u3aVar.clone();
        }
        return g5dVar;
    }
}
