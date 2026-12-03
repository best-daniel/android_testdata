package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ebe {
    public final ArrayList a = new ArrayList();

    public final void a(Object obj, String str) {
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(str.length() + 1 + strValueOf.length());
        sb.append(str);
        sb.append('=');
        sb.append(strValueOf);
        this.a.add(sb.toString());
    }

    public final String toString() {
        return this.a.toString();
    }
}
