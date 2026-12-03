package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bka {
    public static final xub d = new xub(wb8.Y);
    public final boolean a = nq6.c;
    public final LinkedList b = new LinkedList();
    public final xub c = new xub(wb8.Z);

    public final void a(int i, Object obj) {
        String str;
        if (i == 1) {
            str = "[💬]";
        } else if (i == 2) {
            str = "[ℹ️]";
        } else if (i == 3) {
            str = "[🔬]";
        } else if (i == 4) {
            str = "[⚠️]";
        } else {
            if (i != 5) {
                throw null;
            }
            str = "[‼️]";
        }
        String str2 = str + " " + obj;
        if (this.a) {
            if (i == 0) {
                throw null;
            }
            if (i - 3 >= 0) {
                String str3 = ((SimpleDateFormat) this.c.getValue()).format(new Date()) + " " + str2;
                LinkedList linkedList = this.b;
                linkedList.add(str3);
                if (linkedList.size() > 100) {
                    linkedList.poll();
                }
            }
        }
    }
}
