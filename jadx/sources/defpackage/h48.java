package defpackage;

import java.io.Serializable;
import java.util.Comparator;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h48 implements Comparator, Serializable {
    public final /* synthetic */ int a;

    public /* synthetic */ h48(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                double d = ((b05) obj2).c - ((b05) obj).c;
                if (d < 0.0d) {
                    return -1;
                }
                return d > 0.0d ? 1 : 0;
            default:
                EnumMap enumMap = ((fv9) obj).c;
                mv9 mv9Var = mv9.c;
                return Integer.compare(((Integer) enumMap.get(mv9Var)).intValue(), ((Integer) ((fv9) obj2).c.get(mv9Var)).intValue());
        }
    }
}
