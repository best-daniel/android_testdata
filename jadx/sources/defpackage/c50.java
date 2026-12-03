package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c50 {
    public static final wy8 s;
    public static final Pattern t;
    public static final Pattern u;
    public static final Pattern v;
    public final fy8 i;
    public final String j;
    public yy8 k;
    public final StringBuilder a = new StringBuilder();
    public String b = "";
    public final StringBuilder c = new StringBuilder();
    public final StringBuilder d = new StringBuilder();
    public boolean e = true;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public int l = 0;
    public final StringBuilder m = new StringBuilder();
    public boolean n = false;
    public String o = "";
    public final StringBuilder p = new StringBuilder();
    public final ArrayList q = new ArrayList();
    public final nn6 r = new nn6(64);

    static {
        wy8 wy8Var = new wy8();
        wy8Var.W1 = "<ignored>";
        wy8Var.Y1 = "NA";
        s = wy8Var;
        t = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*\\$1[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*(\\$\\d[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*)*");
        u = Pattern.compile("[- ]");
        v = Pattern.compile("\u2008");
    }

    public c50(fy8 fy8Var, String str) {
        this.i = fy8Var;
        this.j = str;
        yy8 yy8VarG = fy8Var.g(fy8Var.l(fy8Var.e(str)));
        this.k = yy8VarG == null ? s : yy8VarG;
    }

    public final String a(String str) {
        StringBuilder sb = this.m;
        int length = sb.length();
        if (!this.n || length <= 0 || sb.charAt(length - 1) == ' ') {
            return ((Object) sb) + str;
        }
        return new String(sb) + ' ' + str;
    }

    public final String b() {
        StringBuilder sb = this.p;
        if (sb.length() < 3) {
            return a(sb.toString());
        }
        String string = sb.toString();
        ArrayList arrayList = (this.g && this.o.length() == 0 && this.k.l2.size() > 0) ? this.k.l2 : this.k.k2;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uy8 uy8Var = (uy8) obj;
            if (this.o.length() > 0) {
                String str = uy8Var.e;
                if ((str.length() == 0 || fy8.y.matcher(str).matches()) && !uy8Var.f && !uy8Var.g) {
                }
            }
            if (this.o.length() == 0 && !this.g) {
                String str2 = uy8Var.e;
                if (str2.length() == 0 || fy8.y.matcher(str2).matches() || uy8Var.f) {
                }
            }
            if (t.matcher(uy8Var.b).matches()) {
                this.q.add(uy8Var);
            }
        }
        i(string);
        String strE = e();
        if (strE.length() > 0) {
            return strE;
        }
        return h() ? f() : this.c.toString();
    }

    public final boolean c() {
        StringBuilder sb;
        fy8 fy8Var;
        int iD;
        StringBuilder sb2 = this.p;
        if (sb2.length() == 0 || (iD = (fy8Var = this.i).d(sb2, (sb = new StringBuilder()))) == 0) {
            return false;
        }
        sb2.setLength(0);
        sb2.append((CharSequence) sb);
        String strL = fy8Var.l(iD);
        if ("001".equals(strL)) {
            this.k = fy8Var.f(iD);
        } else if (!strL.equals(this.j)) {
            yy8 yy8VarG = fy8Var.g(fy8Var.l(fy8Var.e(strL)));
            if (yy8VarG == null) {
                yy8VarG = s;
            }
            this.k = yy8VarG;
        }
        String string = Integer.toString(iD);
        StringBuilder sb3 = this.m;
        sb3.append(string);
        sb3.append(' ');
        this.o = "";
        return true;
    }

    public final boolean d() {
        Pattern patternL = this.r.l("\\+|" + this.k.Y1);
        StringBuilder sb = this.d;
        Matcher matcher = patternL.matcher(sb);
        if (!matcher.lookingAt()) {
            return false;
        }
        this.g = true;
        int iEnd = matcher.end();
        StringBuilder sb2 = this.p;
        sb2.setLength(0);
        sb2.append(sb.substring(iEnd));
        StringBuilder sb3 = this.m;
        sb3.setLength(0);
        sb3.append(sb.substring(0, iEnd));
        if (sb.charAt(0) != '+') {
            sb3.append(' ');
        }
        return true;
    }

    public final String e() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uy8 uy8Var = (uy8) obj;
            Matcher matcher = this.r.l(uy8Var.a).matcher(this.p);
            if (matcher.matches()) {
                this.n = u.matcher(uy8Var.e).find();
                String strA = a(matcher.replaceAll(uy8Var.b));
                if (fy8.s(strA, fy8.j).contentEquals(this.d)) {
                    return strA;
                }
            }
        }
        return "";
    }

    public final String f() {
        StringBuilder sb = this.p;
        int length = sb.length();
        if (length <= 0) {
            return this.m.toString();
        }
        String strG = "";
        for (int i = 0; i < length; i++) {
            strG = g(sb.charAt(i));
        }
        return this.e ? a(strG) : this.c.toString();
    }

    public final String g(char c) {
        Pattern pattern = v;
        StringBuilder sb = this.a;
        Matcher matcher = pattern.matcher(sb);
        if (!matcher.find(this.l)) {
            if (this.q.size() == 1) {
                this.e = false;
            }
            this.b = "";
            return this.c.toString();
        }
        String strReplaceFirst = matcher.replaceFirst(Character.toString(c));
        sb.replace(0, strReplaceFirst.length(), strReplaceFirst);
        int iStart = matcher.start();
        this.l = iStart;
        return sb.substring(0, iStart + 1);
    }

    public final boolean h() {
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            uy8 uy8Var = (uy8) it.next();
            String str = uy8Var.a;
            if (this.b.equals(str)) {
                return false;
            }
            String str2 = uy8Var.a;
            StringBuilder sb = this.a;
            sb.setLength(0);
            String str3 = uy8Var.b;
            Matcher matcher = this.r.l(str2).matcher("999999999999999");
            matcher.find();
            String strGroup = matcher.group();
            String strReplaceAll = strGroup.length() < this.p.length() ? "" : strGroup.replaceAll(str2, str3).replaceAll("9", "\u2008");
            if (strReplaceAll.length() > 0) {
                sb.append(strReplaceAll);
                this.b = str;
                this.n = u.matcher(uy8Var.e).find();
                this.l = 0;
                return true;
            }
            it.remove();
        }
        this.e = false;
        return false;
    }

    public final void i(String str) {
        int length = str.length() - 3;
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            uy8 uy8Var = (uy8) it.next();
            ArrayList arrayList = uy8Var.c;
            ArrayList arrayList2 = uy8Var.c;
            if (arrayList.size() != 0) {
                if (!this.r.l((String) arrayList2.get(Math.min(length, arrayList2.size() - 1))).matcher(str).lookingAt()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    public final String j() {
        int i = this.k.X1;
        StringBuilder sb = this.m;
        StringBuilder sb2 = this.p;
        int iEnd = 1;
        if (i != 1 || sb2.charAt(0) != '1' || sb2.charAt(1) == '0' || sb2.charAt(1) == '1') {
            yy8 yy8Var = this.k;
            if (yy8Var.f2) {
                Matcher matcher = this.r.l(yy8Var.g2).matcher(sb2);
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
