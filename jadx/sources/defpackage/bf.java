package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bf implements ok3 {
    public static final bf c;
    public static final bf d;
    public static final bf e;
    public static final bf f;
    public static final bf g;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i = 0;
        c = new bf("TINK", i);
        d = new bf("CRUNCHY", i);
        e = new bf("NO_PREFIX", i);
        int i2 = 1;
        f = new bf("FLAT", i2);
        g = new bf("HALF_OPENED", i2);
    }

    public bf(String str) {
        this.a = 5;
        this.b = str.concat("_");
    }

    public static bf c(os8 os8Var) {
        String str;
        os8Var.N(2);
        int iZ = os8Var.z();
        int i = iZ >> 1;
        int iZ2 = ((os8Var.z() >> 3) & 31) | ((iZ & 1) << 5);
        int i2 = 4;
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        return new bf(px3.g(iZ2, iZ2 < 10 ? ".0" : ".", sb), i2);
    }

    @Override // defpackage.ok3
    public String a() {
        switch (this.a) {
            case 2:
                break;
        }
        return this.b;
    }

    public String b(Object obj) {
        String string = obj.toString();
        if (string != null && string.length() != 0) {
            int length = string.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = string.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            return this.b + obj;
        }
        oq3.n(ch0.i("Invalid key: ", string));
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ bf(ee eeVar) {
        this.a = 6;
        this.b = eeVar.b;
    }

    public /* synthetic */ bf(String str, int i) {
        this.a = i;
        this.b = str;
    }
}
