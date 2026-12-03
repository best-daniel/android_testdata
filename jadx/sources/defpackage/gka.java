package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gka implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ hka b;

    public /* synthetic */ gka(hka hkaVar, int i) {
        this.a = i;
        this.b = hkaVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        hka hkaVar = this.b;
        ns2 ns2Var = (ns2) obj;
        switch (i) {
            case 0:
                ns2Var.getClass();
                ns2.a(ns2Var, "type", lob.b);
                ns2.a(ns2Var, "value", swe.d("kotlinx.serialization.Sealed<" + hkaVar.a.g() + '>', hva.d, new SerialDescriptor[0], new gka(hkaVar, 1)));
                List list = hkaVar.b;
                list.getClass();
                ns2Var.b = list;
                break;
            default:
                ns2Var.getClass();
                for (Map.Entry entry : hkaVar.e.entrySet()) {
                    ns2.a(ns2Var, (String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor());
                }
                break;
        }
        return iicVar;
    }
}
