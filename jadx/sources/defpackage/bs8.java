package defpackage;

import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs8 extends rof {
    public final Method c;
    public final int d;
    public final String e;
    public final boolean f;

    public bs8(Method method, int i, String str, boolean z) {
        this.c = method;
        this.d = i;
        Objects.requireNonNull(str, "name == null");
        this.e = str;
        this.f = z;
    }

    @Override // defpackage.rof
    public final void a(xs9 xs9Var, Object obj) throws EOFException {
        String strC0;
        String str = this.e;
        if (obj == null) {
            throw lof.m(this.c, this.d, oe9.m("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String string = obj.toString();
        if (xs9Var.c == null) {
            lb8.q();
            return;
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strC0 = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z = this.f;
            int i = 47;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                z11 z11Var = new z11();
                z11Var.F0(0, iCharCount, string);
                z11 z11Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (z11Var2 == null) {
                                z11Var2 = new z11();
                            }
                            z11Var2.H0(iCodePointAt2);
                            while (!z11Var2.q()) {
                                byte b = z11Var2.readByte();
                                z11Var.z0(37);
                                char[] cArr = xs9.l;
                                z11Var.z0(cArr[((b & 255) >> 4) & 15]);
                                z11Var.z0(cArr[b & 15]);
                            }
                        } else {
                            z11Var.H0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                }
                strC0 = z11Var.c0();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = xs9Var.c.replace("{" + str + "}", strC0);
        if (xs9.m.matcher(strReplace).matches()) {
            oq3.n("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        } else {
            xs9Var.c = strReplace;
        }
    }
}
