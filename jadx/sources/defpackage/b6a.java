package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b6a implements Cloneable {
    public final float a;
    public final int b;

    public b6a(float f) {
        this.a = f;
        this.b = 1;
    }

    public final float b() {
        float f;
        float f2;
        int iB = hh3.B(this.b);
        float f3 = this.a;
        if (iB == 0) {
            return f3;
        }
        if (iB == 3) {
            return f3 * 96.0f;
        }
        if (iB == 4) {
            f = f3 * 96.0f;
            f2 = 2.54f;
        } else if (iB == 5) {
            f = f3 * 96.0f;
            f2 = 25.4f;
        } else if (iB == 6) {
            f = f3 * 96.0f;
            f2 = 72.0f;
        } else {
            if (iB != 7) {
                return f3;
            }
            f = f3 * 96.0f;
            f2 = 6.0f;
        }
        return f / f2;
    }

    public final float d(x7a x7aVar) {
        if (this.b != 9) {
            return g(x7aVar);
        }
        v7a v7aVar = (v7a) x7aVar.c;
        p68 p68Var = v7aVar.g;
        if (p68Var == null) {
            p68Var = v7aVar.f;
        }
        float f = this.a;
        if (p68Var == null) {
            return f;
        }
        float fSqrt = p68Var.d;
        float f2 = p68Var.e;
        if (fSqrt != f2) {
            fSqrt = (float) (Math.sqrt((f2 * f2) + (fSqrt * fSqrt)) / 1.414213562373095d);
        }
        return (f * fSqrt) / 100.0f;
    }

    public final float e(x7a x7aVar, float f) {
        return this.b == 9 ? (this.a * f) / 100.0f : g(x7aVar);
    }

    public final float g(x7a x7aVar) {
        float textSize;
        int iB = hh3.B(this.b);
        float f = this.a;
        switch (iB) {
            case 1:
                textSize = ((v7a) x7aVar.c).d.getTextSize();
                break;
            case 2:
                textSize = ((v7a) x7aVar.c).d.getTextSize() / 2.0f;
                break;
            case 3:
                x7aVar.getClass();
                return f * 96.0f;
            case 4:
                x7aVar.getClass();
                return (f * 96.0f) / 2.54f;
            case 5:
                x7aVar.getClass();
                return (f * 96.0f) / 25.4f;
            case 6:
                x7aVar.getClass();
                return (f * 96.0f) / 72.0f;
            case 7:
                x7aVar.getClass();
                return (f * 96.0f) / 6.0f;
            case 8:
                v7a v7aVar = (v7a) x7aVar.c;
                p68 p68Var = v7aVar.g;
                if (p68Var == null) {
                    p68Var = v7aVar.f;
                }
                if (p68Var != null) {
                    return (f * p68Var.d) / 100.0f;
                }
            default:
                return f;
        }
        return textSize * f;
    }

    public final float h(x7a x7aVar) {
        if (this.b != 9) {
            return g(x7aVar);
        }
        v7a v7aVar = (v7a) x7aVar.c;
        p68 p68Var = v7aVar.g;
        if (p68Var == null) {
            p68Var = v7aVar.f;
        }
        float f = this.a;
        return p68Var == null ? f : (f * p68Var.e) / 100.0f;
    }

    public final boolean i() {
        return this.a < 0.0f;
    }

    public final boolean j() {
        return this.a == 0.0f;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.a));
        switch (this.b) {
            case 1:
                str = "px";
                break;
            case 2:
                str = "em";
                break;
            case 3:
                str = "ex";
                break;
            case 4:
                str = "in";
                break;
            case 5:
                str = "cm";
                break;
            case 6:
                str = "mm";
                break;
            case 7:
                str = "pt";
                break;
            case 8:
                str = "pc";
                break;
            case 9:
                str = "percent";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        return sb.toString();
    }

    public b6a(int i, float f) {
        this.a = f;
        this.b = i;
    }
}
