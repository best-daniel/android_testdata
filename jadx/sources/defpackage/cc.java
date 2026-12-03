package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cc extends xb {
    public final /* synthetic */ int a;
    public final /* synthetic */ dc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qb d;

    public /* synthetic */ cc(dc dcVar, String str, qb qbVar, int i) {
        this.a = i;
        this.b = dcVar;
        this.c = str;
        this.d = qbVar;
    }

    @Override // defpackage.xb
    public final void a(Object obj, h9d h9dVar) {
        int i = this.a;
        qb qbVar = this.d;
        String str = this.c;
        dc dcVar = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = dcVar.d;
                Object obj2 = dcVar.b.get(str);
                if (obj2 == null) {
                    s16.w("Attempting to launch an unregistered ActivityResultLauncher with contract ", qbVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    dcVar.b(iIntValue, qbVar, obj, h9dVar);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = dcVar.d;
                Object obj3 = dcVar.b.get(str);
                if (obj3 == null) {
                    s16.w("Attempting to launch an unregistered ActivityResultLauncher with contract ", qbVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    dcVar.b(iIntValue2, qbVar, obj, h9dVar);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    @Override // defpackage.xb
    public final void b() {
        int i = this.a;
        String str = this.c;
        dc dcVar = this.b;
        switch (i) {
            case 0:
                dcVar.e(str);
                break;
            default:
                dcVar.e(str);
                break;
        }
    }
}
