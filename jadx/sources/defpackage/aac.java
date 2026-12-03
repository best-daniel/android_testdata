package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aac {
    public static WeakReference b;
    public yaa a;

    public final synchronized z9c a() {
        String str;
        z9c z9cVar;
        yaa yaaVar = this.a;
        synchronized (((ArrayDeque) yaaVar.c)) {
            str = (String) ((ArrayDeque) yaaVar.c).peek();
        }
        Pattern pattern = z9c.d;
        z9cVar = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                z9cVar = new z9c(strArrSplit[0], strArrSplit[1]);
            }
        }
        return z9cVar;
    }
}
