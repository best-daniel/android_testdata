package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ez6 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ ez6(c cVar, int i) {
        this.a = i;
        this.b = cVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        c cVar = this.b;
        switch (i) {
            case 0:
                return Integer.valueOf(cVar.a(((mz6) obj).getKey())).compareTo(Integer.valueOf(cVar.a(((mz6) obj2).getKey())));
            case 1:
                return Integer.valueOf(cVar.a(((mz6) obj).getKey())).compareTo(Integer.valueOf(cVar.a(((mz6) obj2).getKey())));
            case 2:
                return Integer.valueOf(cVar.a(((mz6) obj2).getKey())).compareTo(Integer.valueOf(cVar.a(((mz6) obj).getKey())));
            default:
                return Integer.valueOf(cVar.a(((mz6) obj2).getKey())).compareTo(Integer.valueOf(cVar.a(((mz6) obj).getKey())));
        }
    }
}
