package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ava {
    public static final byte[] a = new byte[0];
    public static o8f b;

    public static int a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    public static int b(int i, int i2) {
        int i3 = i - Integer.MIN_VALUE;
        int i4 = i2 - Integer.MIN_VALUE;
        if (i3 < i4) {
            return -1;
        }
        return i3 == i4 ? 0 : 1;
    }

    public static xua c(bb5 bb5Var) {
        xua xuaVar = new xua();
        xuaVar.d = kxe.b(xuaVar, xuaVar, bb5Var);
        return xuaVar;
    }
}
