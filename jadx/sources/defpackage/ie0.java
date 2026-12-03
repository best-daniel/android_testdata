package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ie0 {
    public boolean a;
    public boolean b;
    public boolean c;

    public je0 a() {
        if (this.a || !(this.b || this.c)) {
            return new je0(this);
        }
        oq3.j("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public int[] b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(12324);
        arrayList.add(8);
        arrayList.add(12323);
        arrayList.add(8);
        arrayList.add(12322);
        arrayList.add(8);
        if (this.a) {
            arrayList.add(12321);
            arrayList.add(8);
        }
        arrayList.add(12352);
        arrayList.add(4);
        if (this.b) {
            arrayList.add(12339);
            arrayList.add(5);
        }
        if (this.c) {
            arrayList.add(12610);
            arrayList.add(1);
        }
        arrayList.add(12344);
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Integer) arrayList.get(i)).intValue();
        }
        return iArr;
    }

    public boolean c() {
        return (this.c || this.b) && this.a;
    }
}
