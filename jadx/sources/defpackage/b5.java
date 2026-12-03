package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b5 extends a5 {
    public static final eu9 X = eu9.b;
    public static final eu9 Y = eu9.a;
    public static b5 e;
    public static b5 f;
    public static b5 g;
    public final /* synthetic */ int c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(int i) {
        super(0);
        this.c = i;
    }

    @Override // defpackage.a5
    public final int[] C(int i) {
        int iD;
        switch (this.c) {
            case 0:
                int length = s().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            rg6.l("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return n(iPreceding, i);
                    }
                    if (breakIterator2 == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    i = breakIterator2.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                int length2 = s().length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !I(i - 1) && !H(i)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    i = breakIterator3.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    rg6.l("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i);
                if (iPreceding2 == -1 || !I(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !I(iPreceding2 - 1)) {
                    return n(iPreceding2, i);
                }
                return null;
            default:
                if (s().length() <= 0 || i <= 0) {
                    return null;
                }
                int length3 = s().length();
                f5c f5cVar = (f5c) this.d;
                eu9 eu9Var = Y;
                if (i > length3) {
                    if (f5cVar == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    iD = f5cVar.b.d(s().length());
                } else {
                    if (f5cVar == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    int iD2 = f5cVar.b.d(i);
                    iD = F(iD2, eu9Var) + 1 == i ? iD2 : iD2 - 1;
                }
                if (iD < 0) {
                    return null;
                }
                return n(F(iD, X), F(iD, eu9Var) + 1);
        }
    }

    public int F(int i, eu9 eu9Var) {
        f5c f5cVar = (f5c) this.d;
        if (f5cVar == null) {
            rg6.l("layoutResult");
            throw null;
        }
        int iH = f5cVar.h(i);
        f5c f5cVar2 = (f5c) this.d;
        if (f5cVar2 == null) {
            rg6.l("layoutResult");
            throw null;
        }
        eu9 eu9VarI = f5cVar2.i(iH);
        f5c f5cVar3 = (f5c) this.d;
        if (eu9Var != eu9VarI) {
            if (f5cVar3 != null) {
                return f5cVar3.h(i);
            }
            rg6.l("layoutResult");
            throw null;
        }
        if (f5cVar3 != null) {
            return f5cVar3.b.c(i, false) - 1;
        }
        rg6.l("layoutResult");
        throw null;
    }

    public void G(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    rg6.l("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    rg6.l("impl");
                    throw null;
                }
        }
    }

    public boolean H(int i) {
        if (i <= 0 || !I(i - 1)) {
            return false;
        }
        return i == s().length() || !I(i);
    }

    public boolean I(int i) {
        if (i < 0 || i >= s().length()) {
            return false;
        }
        return Character.isLetterOrDigit(s().codePointAt(i));
    }

    @Override // defpackage.a5
    public final int[] k(int i) {
        int iD;
        switch (this.c) {
            case 0:
                int length = s().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            rg6.l("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return n(i, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    i = breakIterator2.following(i);
                } while (i != -1);
                return null;
            case 1:
                if (s().length() <= 0 || i >= s().length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!I(i) && (!I(i) || (i != 0 && I(i - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        rg6.l("impl");
                        throw null;
                    }
                    i = breakIterator3.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    rg6.l("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i);
                if (iFollowing2 == -1 || !H(iFollowing2)) {
                    return null;
                }
                return n(i, iFollowing2);
            default:
                if (s().length() <= 0 || i >= s().length()) {
                    return null;
                }
                f5c f5cVar = (f5c) this.d;
                eu9 eu9Var = X;
                if (i < 0) {
                    if (f5cVar == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    iD = f5cVar.b.d(0);
                } else {
                    if (f5cVar == null) {
                        rg6.l("layoutResult");
                        throw null;
                    }
                    int iD2 = f5cVar.b.d(i);
                    iD = F(iD2, eu9Var) == i ? iD2 : iD2 + 1;
                }
                f5c f5cVar2 = (f5c) this.d;
                if (f5cVar2 == null) {
                    rg6.l("layoutResult");
                    throw null;
                }
                if (iD >= f5cVar2.b.f) {
                    return null;
                }
                return n(F(iD, eu9Var), F(iD, Y) + 1);
        }
    }
}
