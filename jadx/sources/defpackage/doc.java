package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class doc extends coc {
    public ev8[] a;
    public String b;
    public int c;

    public doc(doc docVar) {
        this.a = null;
        this.c = 0;
        this.b = docVar.b;
        ev8[] ev8VarArr = docVar.a;
        ev8[] ev8VarArr2 = new ev8[ev8VarArr.length];
        for (int i = 0; i < ev8VarArr.length; i++) {
            ev8VarArr2[i] = new ev8(ev8VarArr[i]);
        }
        this.a = ev8VarArr2;
    }

    public ev8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ev8[] ev8VarArr) {
        ev8[] ev8VarArr2 = this.a;
        if (ev8VarArr2 != null && ev8VarArr != null && ev8VarArr2.length == ev8VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= ev8VarArr2.length) {
                    ev8[] ev8VarArr3 = this.a;
                    for (int i2 = 0; i2 < ev8VarArr.length; i2++) {
                        ev8VarArr3[i2].a = ev8VarArr[i2].a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = ev8VarArr[i2].b;
                            if (i3 < fArr.length) {
                                ev8VarArr3[i2].b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                ev8 ev8Var = ev8VarArr2[i];
                char c = ev8Var.a;
                ev8 ev8Var2 = ev8VarArr[i];
                if (c != ev8Var2.a || ev8Var.b.length != ev8Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ev8[] ev8VarArr4 = new ev8[ev8VarArr.length];
        for (int i4 = 0; i4 < ev8VarArr.length; i4++) {
            ev8VarArr4[i4] = new ev8(ev8VarArr[i4]);
        }
        this.a = ev8VarArr4;
    }

    public doc() {
        this.a = null;
        this.c = 0;
    }
}
