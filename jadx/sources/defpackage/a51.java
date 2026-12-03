package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class a51 extends d51 {
    public final byte[] d;

    public a51(byte[] bArr) {
        this.a = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // defpackage.d51
    public byte a(int i) {
        return this.d[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof d51) && size() == ((d51) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof a51)) {
                return obj.equals(this);
            }
            a51 a51Var = (a51) obj;
            int i = this.a;
            int i2 = a51Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > a51Var.size()) {
                    omc.e(size, size());
                    return false;
                }
                if (size > a51Var.size()) {
                    x21.h(a51Var.size(), px3.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = a51Var.d;
                int iL = l() + size;
                int iL2 = l();
                int iL3 = a51Var.l();
                while (iL2 < iL) {
                    if (this.d[iL2] == bArr[iL3]) {
                        iL2++;
                        iL3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.d51
    public void h(byte[] bArr, int i) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    @Override // defpackage.d51
    public byte i(int i) {
        return this.d[i];
    }

    public int l() {
        return 0;
    }

    @Override // defpackage.d51
    public int size() {
        return this.d.length;
    }
}
