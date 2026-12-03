package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d50 {
    public static final xy8 t;
    public static final Pattern u;
    public static final Pattern v;
    public static final Pattern w;
    public final String j;
    public final zy8 k;
    public zy8 l;
    public final StringBuilder a = new StringBuilder();
    public String b = "";
    public final StringBuilder c = new StringBuilder();
    public final StringBuilder d = new StringBuilder();
    public boolean e = true;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public final gy8 i = gy8.e();
    public int m = 0;
    public final StringBuilder n = new StringBuilder();
    public boolean o = false;
    public String p = "";
    public final StringBuilder q = new StringBuilder();
    public final ArrayList r = new ArrayList();
    public final d26 s = new d26(64);

    static {
        xy8 xy8Var = new xy8();
        xy8Var.W1 = "<ignored>";
        xy8Var.Y1 = "NA";
        t = xy8Var;
        u = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*\\$1[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*(\\$\\d[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*)*");
        v = Pattern.compile("[- ]");
        w = Pattern.compile("\u2008");
    }

    public d50(String str) {
        this.j = str;
        zy8 zy8VarF = f(str);
        this.l = zy8VarF;
        this.k = zy8VarF;
    }

    public final String a(String str) {
        StringBuilder sb = this.n;
        int length = sb.length();
        if (!this.o || length <= 0 || sb.charAt(length - 1) == ' ') {
            return ((Object) sb) + str;
        }
        return new String(sb) + ' ' + str;
    }

    public final String b() {
        StringBuilder sb = this.q;
        if (sb.length() < 3) {
            return a(sb.toString());
        }
        String string = sb.toString();
        ArrayList arrayList = (this.g && this.p.length() == 0 && this.l.l2.size() > 0) ? this.l.l2 : this.l.k2;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vy8 vy8Var = (vy8) obj;
            if (this.p.length() > 0) {
                String str = vy8Var.e;
                if ((str.length() == 0 || gy8.x.matcher(str).matches()) && !vy8Var.f && !vy8Var.g) {
                }
            }
            if (this.p.length() == 0 && !this.g) {
                String str2 = vy8Var.e;
                if (str2.length() == 0 || gy8.x.matcher(str2).matches() || vy8Var.f) {
                }
            }
            if (u.matcher(vy8Var.b).matches()) {
                this.r.add(vy8Var);
            }
        }
        k(string);
        String strE = e();
        if (strE.length() > 0) {
            return strE;
        }
        return j() ? g() : this.c.toString();
    }

    public final boolean c() {
        StringBuilder sb;
        gy8 gy8Var;
        int iC;
        StringBuilder sb2 = this.q;
        if (sb2.length() == 0 || (iC = (gy8Var = this.i).c(sb2, (sb = new StringBuilder()))) == 0) {
            return false;
        }
        sb2.setLength(0);
        sb2.append((CharSequence) sb);
        String strI = gy8Var.i(iC);
        if ("001".equals(strI)) {
            this.l = gy8Var.f(iC);
        } else if (!strI.equals(this.j)) {
            this.l = f(strI);
        }
        String string = Integer.toString(iC);
        StringBuilder sb3 = this.n;
        sb3.append(string);
        sb3.append(' ');
        this.p = "";
        return true;
    }

    public final boolean d() {
        Pattern patternU = this.s.u("\\+|" + this.l.Y1);
        StringBuilder sb = this.d;
        Matcher matcher = patternU.matcher(sb);
        if (!matcher.lookingAt()) {
            return false;
        }
        this.g = true;
        int iEnd = matcher.end();
        StringBuilder sb2 = this.q;
        sb2.setLength(0);
        sb2.append(sb.substring(iEnd));
        StringBuilder sb3 = this.n;
        sb3.setLength(0);
        sb3.append(sb.substring(0, iEnd));
        if (sb.charAt(0) != '+') {
            sb3.append(' ');
        }
        return true;
    }

    public final String e() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vy8 vy8Var = (vy8) obj;
            Matcher matcher = this.s.u(vy8Var.a).matcher(this.q);
            if (matcher.matches()) {
                this.o = v.matcher(vy8Var.e).find();
                String strA = a(matcher.replaceAll(vy8Var.b));
                if (gy8.o(strA, gy8.j).contentEquals(this.d)) {
                    return strA;
                }
            }
        }
        return "";
    }

    public final zy8 f(String str) {
        int i;
        gy8 gy8Var = this.i;
        if (gy8Var.j(str)) {
            zy8 zy8VarG = gy8Var.g(str);
            if (zy8VarG == null) {
                oq3.n(ch0.i("Invalid region code: ", str));
                return null;
            }
            i = zy8VarG.X1;
        } else {
            Logger logger = gy8.h;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder("Invalid or missing region code (");
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            sb.append(") provided.");
            logger.log(level, sb.toString());
            i = 0;
        }
        zy8 zy8VarG2 = gy8Var.g(gy8Var.i(i));
        return zy8VarG2 != null ? zy8VarG2 : t;
    }

    public final String g() {
        StringBuilder sb = this.q;
        int length = sb.length();
        if (length <= 0) {
            return this.n.toString();
        }
        String strH = "";
        for (int i = 0; i < length; i++) {
            strH = h(sb.charAt(i));
        }
        return this.e ? a(strH) : this.c.toString();
    }

    public final String h(char c) {
        Pattern pattern = w;
        StringBuilder sb = this.a;
        Matcher matcher = pattern.matcher(sb);
        if (!matcher.find(this.m)) {
            if (this.r.size() == 1) {
                this.e = false;
            }
            this.b = "";
            return this.c.toString();
        }
        String strReplaceFirst = matcher.replaceFirst(Character.toString(c));
        sb.replace(0, strReplaceFirst.length(), strReplaceFirst);
        int iStart = matcher.start();
        this.m = iStart;
        return sb.substring(0, iStart + 1);
    }

    public final String i(char c, boolean z) {
        StringBuilder sb = this.c;
        sb.append(c);
        if (z) {
            sb.length();
        }
        boolean zIsDigit = Character.isDigit(c);
        StringBuilder sb2 = this.d;
        StringBuilder sb3 = this.q;
        if (zIsDigit || (sb.length() == 1 && gy8.n.matcher(Character.toString(c)).matches())) {
            if (c == '+') {
                sb2.append(c);
            } else {
                c = Character.forDigit(Character.digit(c, 10), 10);
                sb2.append(c);
                sb3.append(c);
            }
            if (z) {
                sb2.length();
            }
        } else {
            this.e = false;
            this.f = true;
        }
        boolean z2 = this.e;
        ArrayList arrayList = this.r;
        StringBuilder sb4 = this.n;
        if (!z2) {
            if (this.f) {
                return sb.toString();
            }
            boolean zD = d();
            StringBuilder sb5 = this.a;
            if (!zD) {
                if (this.p.length() > 0) {
                    sb3.insert(0, this.p);
                    sb4.setLength(sb4.lastIndexOf(this.p));
                }
                if (!this.p.equals(l())) {
                    sb4.append(' ');
                    this.e = true;
                    this.h = false;
                    arrayList.clear();
                    this.m = 0;
                    sb5.setLength(0);
                    this.b = "";
                    return b();
                }
            } else if (c()) {
                this.e = true;
                this.h = false;
                arrayList.clear();
                this.m = 0;
                sb5.setLength(0);
                this.b = "";
                return b();
            }
            return sb.toString();
        }
        int length = sb2.length();
        if (length == 0 || length == 1 || length == 2) {
            return sb.toString();
        }
        if (length == 3) {
            if (!d()) {
                this.p = l();
                return b();
            }
            this.h = true;
        }
        if (this.h) {
            if (c()) {
                this.h = false;
            }
            return ((Object) sb4) + sb3.toString();
        }
        if (arrayList.size() <= 0) {
            return b();
        }
        String strH = h(c);
        String strE = e();
        if (strE.length() > 0) {
            return strE;
        }
        k(sb3.toString());
        if (j()) {
            return g();
        }
        return this.e ? a(strH) : sb.toString();
    }

    public final boolean j() {
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            vy8 vy8Var = (vy8) it.next();
            String str = vy8Var.a;
            if (this.b.equals(str)) {
                return false;
            }
            String str2 = vy8Var.a;
            StringBuilder sb = this.a;
            sb.setLength(0);
            String str3 = vy8Var.b;
            Matcher matcher = this.s.u(str2).matcher("999999999999999");
            matcher.find();
            String strGroup = matcher.group();
            String strReplaceAll = strGroup.length() < this.q.length() ? "" : strGroup.replaceAll(str2, str3).replaceAll("9", "\u2008");
            if (strReplaceAll.length() > 0) {
                sb.append(strReplaceAll);
                this.b = str;
                this.o = v.matcher(vy8Var.e).find();
                this.m = 0;
                return true;
            }
            it.remove();
        }
        this.e = false;
        return false;
    }

    public final void k(String str) {
        int length = str.length() - 3;
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            vy8 vy8Var = (vy8) it.next();
            ArrayList arrayList = vy8Var.c;
            ArrayList arrayList2 = vy8Var.c;
            if (arrayList.size() != 0) {
                if (!this.s.u((String) arrayList2.get(Math.min(length, arrayList2.size() - 1))).matcher(str).lookingAt()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    public final String l() {
        int i = this.l.X1;
        StringBuilder sb = this.n;
        StringBuilder sb2 = this.q;
        int iEnd = 1;
        if (i != 1 || sb2.charAt(0) != '1' || sb2.charAt(1) == '0' || sb2.charAt(1) == '1') {
            zy8 zy8Var = this.l;
            if (zy8Var.f2) {
                Matcher matcher = this.s.u(zy8Var.g2).matcher(sb2);
                if (!matcher.lookingAt() || matcher.end() <= 0) {
                    iEnd = 0;
                } else {
                    this.g = true;
                    iEnd = matcher.end();
                    sb.append(sb2.substring(0, iEnd));
                }
            } else {
                iEnd = 0;
            }
        } else {
            sb.append('1');
            sb.append(' ');
            this.g = true;
        }
        String strSubstring = sb2.substring(0, iEnd);
        sb2.delete(0, iEnd);
        return strSubstring;
    }
}
