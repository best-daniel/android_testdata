package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hm extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(int i, ArrayList arrayList) {
        super(1);
        this.a = i;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        ArrayList arrayList = this.b;
        switch (i) {
            case 0:
                o09 o09Var = (o09) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    o09.m(o09Var, (p09) arrayList.get(i2), 0, 0);
                }
                break;
            case 1:
                o09 o09Var2 = (o09) obj;
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    int i3 = 0;
                    while (true) {
                        o09.m(o09Var2, (p09) arrayList.get(i3), 0, 0);
                        if (i3 != size2) {
                            i3++;
                        }
                    }
                }
                break;
            case 2:
                o09 o09Var3 = (o09) obj;
                int size3 = arrayList.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    o09Var3.j(0.0f, 0, 0, (p09) arrayList.get(i4));
                }
                break;
            default:
                o09 o09Var4 = (o09) obj;
                int size4 = arrayList.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    o09.o(o09Var4, (p09) arrayList.get(i5), 0, 0);
                }
                break;
        }
        return iicVar;
    }
}
