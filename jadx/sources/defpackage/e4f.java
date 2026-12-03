package defpackage;

import android.text.Spanned;
import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e4f {
    public static final pm7 a = new pm7(Boolean.TRUE);

    public static final long a(float f, int i, long j, boolean z) {
        int iH = ((z || i == 2 || i == 4 || i == 5) && bd3.d(j)) ? bd3.h(j) : Integer.MAX_VALUE;
        if (bd3.j(j) != iH) {
            iH = pj1.d(d8f.c(f), bd3.j(j), iH);
        }
        return ojf.c(0, iH, 0, bd3.g(j));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, zr2] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final int b(int i, String str) {
        ?? r3;
        ?? r4;
        int spanEnd;
        fl4 fl4VarD = d();
        Integer num = null;
        if (fl4VarD != null) {
            frf.e("Not initialized yet", fl4VarD.e());
            frf.d(str, "charSequence cannot be null");
            ?? r2 = fl4VarD.d.a;
            r2.getClass();
            if (i < 0 || i >= str.length()) {
                r4 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                pfc[] pfcVarArr = (pfc[]) spanned.getSpans(i, i + 1, pfc.class);
                if (pfcVarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(pfcVarArr[0]);
                    r4 = str;
                } else {
                    ?? r5 = str;
                    spanEnd = ((im4) r2.J(r5, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new im4(i))).c;
                    r4 = r5;
                }
            } else {
                ?? r6 = str;
                spanEnd = ((im4) r2.J(r6, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new im4(i))).c;
                r4 = r6;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r3 = r4;
            if (spanEnd != -1) {
                num = numValueOf;
            }
        } else {
            r3 = str;
        }
        if (num != null) {
            r3 = r4;
            return num.intValue();
        }
        r3 = r4;
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r3);
        return characterInstance.following(i);
    }

    public static final int c(int i, String str) {
        fl4 fl4VarD = d();
        Integer num = null;
        if (fl4VarD != null) {
            Integer numValueOf = Integer.valueOf(fl4VarD.b(Math.max(0, i - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final fl4 d() {
        if (!fl4.d()) {
            return null;
        }
        fl4 fl4VarA = fl4.a();
        if (fl4VarA.c() == 1) {
            return fl4VarA;
        }
        return null;
    }

    public static final Object e(nua nuaVar, Object obj) {
        Object objM = nuaVar.m(obj);
        if (!(objM instanceof mp1)) {
            return iic.a;
        }
        return ((np1) xye.g(ym4.a, new r1(nuaVar, obj, null, 27))).a;
    }
}
