package defpackage;

import java.util.List;
import java.util.function.IntPredicate;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cw0 implements IntPredicate {
    public final /* synthetic */ int a;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i) {
        switch (this.a) {
            case 0:
                List list = lw0.f;
                return (i >= 44032 && i < 55204) || (12593 <= i && i < 12644);
            case 1:
                return Character.isLetter(i);
            case 2:
                return 65 <= i && i < 592 && Character.isAlphabetic(i);
            case 3:
                return Character.isLetter(i);
            default:
                return i >= 4352;
        }
    }
}
