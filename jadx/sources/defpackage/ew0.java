package defpackage;

import java.util.ArrayList;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ew0 implements IntConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ew0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (i >= 44032 && i < 55204) {
                    int i3 = i - 44032;
                    arrayList.add(new kw0((Character) lw0.f.get(i3 / 588), (Character) lw0.g.get((i3 % 588) / 28), (Character) lw0.h.get(i3 % 28)));
                } else if (i <= 65535) {
                    char c = (char) i;
                    if (lw0.i.contains(Character.valueOf(c))) {
                        arrayList.add(new kw0(Character.valueOf(c), null, null));
                    } else if (lw0.j.contains(Character.valueOf(c))) {
                        arrayList.add(new kw0(null, Character.valueOf(c), null));
                    }
                }
                break;
            default:
                cu4 cu4Var = (cu4) ((zr2) obj).d;
                if (!cu4Var.v2) {
                    cu4Var.d1(1, Integer.valueOf(i), 19);
                    break;
                }
                break;
        }
    }
}
