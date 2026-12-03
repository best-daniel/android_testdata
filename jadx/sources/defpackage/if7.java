package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class if7 implements Comparator {
    public final /* synthetic */ int a;

    public if7(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        mpc mpcVarA = ((zqc) obj2).a();
        int iMax = Math.max(mpcVarA.a, mpcVarA.b);
        double d = this.a;
        Double dValueOf = Double.valueOf(d / ((double) iMax));
        mpc mpcVarA2 = ((zqc) obj).a();
        return dValueOf.compareTo(Double.valueOf(d / ((double) Math.max(mpcVarA2.a, mpcVarA2.b))));
    }
}
