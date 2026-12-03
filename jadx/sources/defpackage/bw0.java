package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bw0 implements IntConsumer {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ StringBuilder b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bw0(StringBuilder sb, ArrayList arrayList) {
        this.b = sb;
        this.c = arrayList;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        int i2 = this.a;
        StringBuilder sb = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (Character.isWhitespace(i) || Character.isSpaceChar(i) || i == 133) {
                    kxe.i(sb, arrayList);
                } else {
                    sb.appendCodePoint(i);
                }
                break;
            default:
                String str = (String) ((LinkedHashMap) obj).get(Integer.valueOf(i));
                if (str == null) {
                    sb.appendCodePoint(i);
                } else {
                    sb.append(str);
                }
                break;
        }
    }

    public /* synthetic */ bw0(LinkedHashMap linkedHashMap, StringBuilder sb) {
        this.c = linkedHashMap;
        this.b = sb;
    }
}
