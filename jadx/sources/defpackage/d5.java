package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d5 extends a5 {
    public static d5 c;

    @Override // defpackage.a5
    public final int[] C(int i) {
        int length = s().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && s().charAt(i - 1) == '\n' && !F(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (s().charAt(i2) == '\n' || (i2 != 0 && s().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return n(i2, i);
    }

    public final boolean F(int i) {
        if (i <= 0 || s().charAt(i - 1) == '\n') {
            return false;
        }
        return i == s().length() || s().charAt(i) == '\n';
    }

    @Override // defpackage.a5
    public final int[] k(int i) {
        int length = s().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && s().charAt(i) == '\n' && (s().charAt(i) == '\n' || (i != 0 && s().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !F(i2)) {
            i2++;
        }
        return n(i, i2);
    }
}
