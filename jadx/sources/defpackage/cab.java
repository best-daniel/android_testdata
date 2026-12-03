package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cab implements xx7 {
    public final ArrayList a;

    public cab(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((bab) arrayList.get(0)).b;
            for (int i = 1; i < arrayList.size(); i++) {
                if (((bab) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                }
                j = ((bab) arrayList.get(i)).b;
            }
        }
        crf.f(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cab.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cab) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
