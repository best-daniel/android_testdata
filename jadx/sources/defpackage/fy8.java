package defpackage;

import android.content.Context;
import io.jsonwebtoken.JwtParser;
import io.michaelrocks.libphonenumber.android.MissingMetadataException;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fy8 {
    public static final Logger h;
    public static final Map i;
    public static final Map j;
    public static final Map k;
    public static final Map l;
    public static final Map m;
    public static final Pattern n;
    public static final Pattern o;
    public static final Pattern p;
    public static final Pattern q;
    public static final Pattern r;
    public static final Pattern s;
    public static final Pattern t;
    public static final Pattern u;
    public static final Pattern v;
    public static final Pattern w;
    public static final Pattern x;
    public static final Pattern y;
    public final b85 a;
    public final HashMap b;
    public final o26 c = new o26(17, (byte) 0);
    public final HashSet d = new HashSet(35);
    public final nn6 e = new nn6(100);
    public final HashSet f = new HashSet(320);
    public final HashSet g = new HashSet();

    static {
        Character chValueOf = Character.valueOf(JwtParser.SEPARATOR_CHAR);
        h = Logger.getLogger(fy8.class.getName());
        HashMap map = new HashMap();
        map.put(54, "9");
        i = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add(52);
        hashSet3.add(54);
        hashSet3.add(55);
        hashSet3.add(62);
        hashSet3.addAll(hashSet);
        Collections.unmodifiableSet(hashSet3);
        HashMap map2 = new HashMap();
        map2.put('0', '0');
        map2.put('1', '1');
        map2.put('2', '2');
        map2.put('3', '3');
        map2.put('4', '4');
        map2.put('5', '5');
        map2.put('6', '6');
        map2.put('7', '7');
        map2.put('8', '8');
        map2.put('9', '9');
        HashMap map3 = new HashMap(40);
        qq6.l('A', map3, '2', 'B', '2');
        qq6.l('C', map3, '2', 'D', '3');
        qq6.l('E', map3, '3', 'F', '3');
        qq6.l('G', map3, '4', 'H', '4');
        qq6.l('I', map3, '4', 'J', '5');
        qq6.l('K', map3, '5', 'L', '5');
        qq6.l('M', map3, '6', 'N', '6');
        qq6.l('O', map3, '6', 'P', '7');
        qq6.l('Q', map3, '7', 'R', '7');
        qq6.l('S', map3, '7', 'T', '8');
        qq6.l('U', map3, '8', 'V', '8');
        qq6.l('W', map3, '9', 'X', '9');
        qq6.l('Y', map3, '9', 'Z', '9');
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map3);
        k = mapUnmodifiableMap;
        HashMap map4 = new HashMap(100);
        map4.putAll(mapUnmodifiableMap);
        map4.putAll(map2);
        l = Collections.unmodifiableMap(map4);
        HashMap map5 = new HashMap();
        map5.putAll(map2);
        map5.put('+', '+');
        map5.put('*', '*');
        map5.put('#', '#');
        j = Collections.unmodifiableMap(map5);
        HashMap map6 = new HashMap();
        for (Character ch : mapUnmodifiableMap.keySet()) {
            map6.put(Character.valueOf(Character.toLowerCase(ch.charValue())), ch);
            map6.put(ch, ch);
        }
        map6.putAll(map2);
        map6.put('-', '-');
        map6.put((char) 65293, '-');
        map6.put((char) 8208, '-');
        qq6.l((char) 8209, map6, '-', (char) 8210, '-');
        qq6.l((char) 8211, map6, '-', (char) 8212, '-');
        qq6.l((char) 8213, map6, '-', (char) 8722, '-');
        map6.put('/', '/');
        map6.put((char) 65295, '/');
        map6.put(' ', ' ');
        map6.put((char) 12288, ' ');
        map6.put((char) 8288, ' ');
        map6.put(chValueOf, chValueOf);
        map6.put((char) 65294, chValueOf);
        m = Collections.unmodifiableMap(map6);
        Pattern.compile("[\\d]+(?:[~⁓∼～][\\d]+)?");
        StringBuilder sb = new StringBuilder();
        Map map7 = k;
        sb.append(Arrays.toString(map7.keySet().toArray()).replaceAll("[, \\[\\]]", ""));
        sb.append(Arrays.toString(map7.keySet().toArray()).toLowerCase().replaceAll("[, \\[\\]]", ""));
        String string = sb.toString();
        n = Pattern.compile("[+＋]+");
        Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        o = Pattern.compile("(\\p{Nd})");
        p = Pattern.compile("[+＋\\p{Nd}]");
        q = Pattern.compile("[\\\\/] *x");
        r = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        s = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        String strM = oe9.m("\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*", string, "\\p{Nd}]*");
        String strA = a(true);
        a(false);
        t = Pattern.compile("^\\+(\\p{Nd}|[\\-\\.\\(\\)]?)*\\p{Nd}(\\p{Nd}|[\\-\\.\\(\\)]?)*$");
        String strConcat = string.concat("\\p{Nd}");
        u = Pattern.compile("^(" + px3.j("[", strConcat, "]+((\\-)*[", strConcat, "])*") + "\\.)*" + px3.j("[", string, "]+((\\-)*[", strConcat, "])*") + "\\.?$");
        StringBuilder sb2 = new StringBuilder("(?:");
        sb2.append(strA);
        sb2.append(")$");
        v = Pattern.compile(sb2.toString(), 66);
        w = Pattern.compile(strM + "(?:" + strA + ")?", 66);
        Pattern.compile("(\\D+)");
        x = Pattern.compile("(\\$\\d)");
        y = Pattern.compile("\\(?\\$1\\)?");
    }

    public fy8(b85 b85Var, HashMap map) {
        this.a = b85Var;
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() == 1 && "001".equals(list.get(0))) {
                this.g.add((Integer) entry.getKey());
            } else {
                this.f.addAll(list);
            }
        }
        if (this.f.remove("001")) {
            h.log(Level.WARNING, "invalid metadata (country calling code was mapped to the non-geo entity as well as specific region(s))");
        }
        this.d.addAll((Collection) map.get(1));
    }

    public static String a(boolean z) {
        String strL = ch0.l(ch0.o(";ext=".concat(c(20)), "|", "[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|anexo)[:\\.．]?[  \\t,-]*" + c(20) + "#?", "|", "[  \\t,]*(?:[xｘ#＃~～]|int|ｉｎｔ)[:\\.．]?[  \\t,-]*" + c(9) + "#?"), "|", "[- ]+" + c(6) + "#");
        if (!z) {
            return strL;
        }
        return px3.j(strL, "|", "[  \\t]*(?:,{2}|;)[:\\.．]?[  \\t,-]*" + c(15) + "#?", "|", "[  \\t]*(?:,)+[:\\.．]?[  \\t,-]*" + c(9) + "#?");
    }

    public static fy8 b(Context context) {
        if (context == null) {
            oq3.n("context could not be null.");
            return null;
        }
        pm7 pm7Var = new pm7(context.getAssets());
        nu3 nu3Var = new nu3(pm7Var);
        return new fy8(new b85(nu3Var.b, pm7Var, nu3Var.a), tkf.c());
    }

    public static String c(int i2) {
        return qq6.f(i2, "(\\p{Nd}{1,", "})");
    }

    public static String h(bz8 bz8Var) {
        int i2;
        StringBuilder sb = new StringBuilder();
        if (bz8Var.g && (i2 = bz8Var.Y) > 0) {
            char[] cArr = new char[Math.min(i2, 10)];
            Arrays.fill(cArr, '0');
            sb.append(new String(cArr));
        }
        sb.append(bz8Var.c);
        return sb.toString();
    }

    public static az8 i(yy8 yy8Var, ey8 ey8Var) {
        switch (ey8Var.ordinal()) {
            case 0:
            case 2:
                return yy8Var.d;
            case 1:
                return yy8Var.f;
            case 3:
                return yy8Var.X;
            case 4:
                return yy8Var.Z;
            case 5:
                return yy8Var.z1;
            case 6:
                return yy8Var.D1;
            case 7:
                return yy8Var.B1;
            case 8:
                return yy8Var.F1;
            case 9:
                return yy8Var.H1;
            case 10:
                return yy8Var.L1;
            default:
                return yy8Var.b;
        }
    }

    public static void q(StringBuilder sb) {
        if (s.matcher(sb).matches()) {
            sb.replace(0, sb.length(), s(sb, l));
        } else {
            sb.replace(0, sb.length(), r(sb));
        }
    }

    public static String r(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            int iDigit = Character.digit(charSequence.charAt(i2), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            }
        }
        return sb.toString();
    }

    public static String s(CharSequence charSequence, Map map) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            Character ch = (Character) map.get(Character.valueOf(Character.toUpperCase(charSequence.charAt(i2))));
            if (ch != null) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static int u(StringBuilder sb, yy8 yy8Var, ey8 ey8Var) {
        az8 az8VarI = i(yy8Var, ey8Var);
        ArrayList arrayList = az8VarI.d.isEmpty() ? yy8Var.b.d : az8VarI.d;
        ArrayList arrayList2 = az8VarI.e;
        if (ey8Var == ey8.c) {
            az8 az8VarI2 = i(yy8Var, ey8.a);
            int size = az8VarI2.d.size();
            ey8 ey8Var2 = ey8.b;
            if (size == 1 && ((Integer) az8VarI2.d.get(0)).intValue() == -1) {
                return u(sb, yy8Var, ey8Var2);
            }
            az8 az8VarI3 = i(yy8Var, ey8Var2);
            ArrayList arrayList3 = az8VarI3.d;
            ArrayList arrayList4 = az8VarI3.d;
            boolean z = (arrayList3.size() == 1 && ((Integer) arrayList4.get(0)).intValue() == -1) ? false : true;
            ArrayList arrayList5 = az8VarI3.e;
            if (z) {
                ArrayList arrayList6 = new ArrayList(arrayList);
                if (arrayList4.size() == 0) {
                    arrayList4 = yy8Var.b.d;
                }
                arrayList6.addAll(arrayList4);
                Collections.sort(arrayList6);
                if (arrayList2.isEmpty()) {
                    arrayList2 = arrayList5;
                } else {
                    ArrayList arrayList7 = new ArrayList(arrayList2);
                    arrayList7.addAll(arrayList5);
                    Collections.sort(arrayList7);
                    arrayList2 = arrayList7;
                }
                arrayList = arrayList6;
            }
        }
        if (((Integer) arrayList.get(0)).intValue() == -1) {
            return 5;
        }
        int length = sb.length();
        if (arrayList2.contains(Integer.valueOf(length))) {
            return 2;
        }
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        if (iIntValue != length) {
            if (iIntValue > length) {
                return 4;
            }
            if (((Integer) arrayList.get(arrayList.size() - 1)).intValue() < length) {
                return 6;
            }
            if (!arrayList.subList(1, arrayList.size()).contains(Integer.valueOf(length))) {
                return 5;
            }
        }
        return 1;
    }

    public final int d(StringBuilder sb, StringBuilder sb2) {
        if (sb.length() != 0 && sb.charAt(0) != '0') {
            int length = sb.length();
            for (int i2 = 1; i2 <= 3 && i2 <= length; i2++) {
                int i3 = Integer.parseInt(sb.substring(0, i2));
                if (this.b.containsKey(Integer.valueOf(i3))) {
                    sb2.append(sb.substring(i2));
                    return i3;
                }
            }
        }
        return 0;
    }

    public final int e(String str) {
        if (n(str)) {
            yy8 yy8VarG = g(str);
            if (yy8VarG != null) {
                return yy8VarG.X1;
            }
            oq3.n("Invalid region code: ".concat(str));
            return 0;
        }
        h.log(Level.WARNING, "Invalid or missing region code (" + str + ") provided.");
        return 0;
    }

    public final yy8 f(int i2) {
        if (!this.g.contains(Integer.valueOf(i2))) {
            return null;
        }
        List list = (List) tkf.c().get(Integer.valueOf(i2));
        if (list != null && !list.contains("001")) {
            oq3.n(ih1.g(i2, " calling code belongs to a geo entity"));
            return null;
        }
        b85 b85Var = this.a;
        b85 b85Var2 = (b85) ((pz0) ((b20) b85Var.c).J(((bf) b85Var.b).b(Integer.valueOf(i2)))).b;
        yy8 yy8Var = (yy8) ((ConcurrentHashMap) b85Var2.b).get(Integer.valueOf(i2));
        String strJ = oe9.j(i2, "Missing metadata for country code ");
        if (yy8Var != null) {
            return yy8Var;
        }
        throw new MissingMetadataException(strJ);
    }

    public final yy8 g(String str) {
        if (!n(str)) {
            return null;
        }
        if (str.equals("001")) {
            oq3.n(str.concat(" region code is a non-geo entity"));
            return null;
        }
        b85 b85Var = this.a;
        yy8 yy8Var = (yy8) ((ConcurrentHashMap) ((b85) ((pz0) ((b20) b85Var.c).J(((bf) b85Var.b).b(str))).c).b).get(str);
        String strConcat = "Missing metadata for region code ".concat(str);
        if (yy8Var != null) {
            return yy8Var;
        }
        throw new MissingMetadataException(strConcat);
    }

    public final ey8 j(bz8 bz8Var) {
        int i2 = bz8Var.b;
        List<String> list = (List) this.b.get(Integer.valueOf(i2));
        ey8 ey8Var = ey8.z1;
        String str = null;
        if (list != null) {
            if (list.size() != 1) {
                String strH = h(bz8Var);
                for (String str2 : list) {
                    yy8 yy8VarG = g(str2);
                    if (!yy8VarG.n2) {
                        if (k(strH, yy8VarG) != ey8Var) {
                            str = str2;
                            break;
                        }
                    } else {
                        if (this.e.l(yy8VarG.o2).matcher(strH).lookingAt()) {
                            str = str2;
                            break;
                        }
                    }
                }
            } else {
                str = (String) list.get(0);
            }
        } else {
            h.log(Level.INFO, "Missing/invalid country_code (" + i2 + ")");
        }
        yy8 yy8VarF = "001".equals(str) ? f(bz8Var.b) : g(str);
        return yy8VarF == null ? ey8Var : k(h(bz8Var), yy8VarF);
    }

    public final ey8 k(String str, yy8 yy8Var) {
        if (m(str, yy8Var.b)) {
            if (m(str, yy8Var.Z)) {
                return ey8.e;
            }
            if (m(str, yy8Var.X)) {
                return ey8.d;
            }
            if (m(str, yy8Var.z1)) {
                return ey8.f;
            }
            if (m(str, yy8Var.D1)) {
                return ey8.g;
            }
            if (m(str, yy8Var.B1)) {
                return ey8.X;
            }
            if (m(str, yy8Var.F1)) {
                return ey8.Y;
            }
            if (m(str, yy8Var.H1)) {
                return ey8.Z;
            }
            if (m(str, yy8Var.L1)) {
                return ey8.y1;
            }
            boolean zM = m(str, yy8Var.d);
            boolean z = yy8Var.j2;
            if (zM) {
                return (z || m(str, yy8Var.f)) ? ey8.c : ey8.a;
            }
            if (!z && m(str, yy8Var.f)) {
                return ey8.b;
            }
        }
        return ey8.z1;
    }

    public final String l(int i2) {
        List list = (List) this.b.get(Integer.valueOf(i2));
        return list == null ? "ZZ" : (String) list.get(0);
    }

    public final boolean m(String str, az8 az8Var) {
        int length = str.length();
        ArrayList arrayList = az8Var.d;
        if (arrayList.size() <= 0 || arrayList.contains(Integer.valueOf(length))) {
            return this.c.A(str, az8Var);
        }
        return false;
    }

    public final boolean n(String str) {
        return str != null && this.f.contains(str);
    }

    public final int o(CharSequence charSequence, yy8 yy8Var, StringBuilder sb, bz8 bz8Var) throws NumberParseException {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder(charSequence);
        String str = yy8Var != null ? yy8Var.Y1 : "NonMatch";
        if (sb2.length() != 0) {
            Matcher matcher = n.matcher(sb2);
            if (matcher.lookingAt()) {
                sb2.delete(0, matcher.end());
                q(sb2);
            } else {
                Pattern patternL = this.e.l(str);
                q(sb2);
                Matcher matcher2 = patternL.matcher(sb2);
                if (matcher2.lookingAt()) {
                    int iEnd = matcher2.end();
                    Matcher matcher3 = o.matcher(sb2.substring(iEnd));
                    if (!matcher3.find() || !r(matcher3.group(1)).equals("0")) {
                        sb2.delete(0, iEnd);
                    }
                }
            }
            if (sb2.length() <= 2) {
                throw new NumberParseException(3, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int iD = d(sb2, sb);
            if (iD == 0) {
                throw new NumberParseException(1, "Country calling code supplied was not recognised.");
            }
            bz8Var.a = true;
            bz8Var.b = iD;
            return iD;
        }
        if (yy8Var != null) {
            int i2 = yy8Var.X1;
            String strValueOf = String.valueOf(i2);
            String string = sb2.toString();
            if (string.startsWith(strValueOf)) {
                StringBuilder sb3 = new StringBuilder(string.substring(strValueOf.length()));
                az8 az8Var = yy8Var.b;
                p(sb3, yy8Var, null);
                o26 o26Var = this.c;
                if ((!o26Var.A(sb2, az8Var) && o26Var.A(sb3, az8Var)) || u(sb2, yy8Var, ey8.z1) == 6) {
                    sb.append((CharSequence) sb3);
                    bz8Var.a = true;
                    bz8Var.b = i2;
                    return i2;
                }
            }
        }
        bz8Var.a = true;
        bz8Var.b = 0;
        return 0;
    }

    public final void p(StringBuilder sb, yy8 yy8Var, StringBuilder sb2) {
        int length = sb.length();
        String str = yy8Var.g2;
        if (length == 0 || str.length() == 0) {
            return;
        }
        Matcher matcher = this.e.l(str).matcher(sb);
        if (matcher.lookingAt()) {
            az8 az8Var = yy8Var.b;
            o26 o26Var = this.c;
            boolean zA = o26Var.A(sb, az8Var);
            int iGroupCount = matcher.groupCount();
            String str2 = yy8Var.i2;
            if (str2 == null || str2.length() == 0 || matcher.group(iGroupCount) == null) {
                if (!zA || o26Var.A(sb.substring(matcher.end()), az8Var)) {
                    if (sb2 != null && iGroupCount > 0 && matcher.group(iGroupCount) != null) {
                        sb2.append(matcher.group(1));
                    }
                    sb.delete(0, matcher.end());
                    return;
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder(sb);
            sb3.replace(0, length, matcher.replaceFirst(str2));
            if (!zA || o26Var.A(sb3.toString(), az8Var)) {
                if (sb2 != null && iGroupCount > 1) {
                    sb2.append(matcher.group(1));
                }
                sb.replace(0, sb.length(), sb3.toString());
            }
        }
    }

    public final bz8 t(String str, String str2) throws NumberParseException {
        String strSubstring;
        CharSequence charSequenceSubSequence;
        int iO;
        bz8 bz8Var = new bz8();
        bz8Var.b = 0;
        bz8Var.c = 0L;
        String strGroup = "";
        bz8Var.e = "";
        bz8Var.g = false;
        bz8Var.Y = 1;
        bz8Var.Z = "";
        bz8Var.z1 = "";
        bz8Var.y1 = 5;
        if (str == null) {
            throw new NumberParseException(2, "The phone number supplied was null.");
        }
        if (str.length() > 250) {
            throw new NumberParseException(5, "The string supplied was too long to parse.");
        }
        StringBuilder sb = new StringBuilder();
        String string = str.toString();
        int iIndexOf = string.indexOf(";phone-context=");
        if (iIndexOf == -1) {
            strSubstring = null;
        } else {
            int i2 = iIndexOf + 15;
            if (i2 >= string.length()) {
                strSubstring = "";
            } else {
                int iIndexOf2 = string.indexOf(59, i2);
                strSubstring = iIndexOf2 != -1 ? string.substring(i2, iIndexOf2) : string.substring(i2);
            }
        }
        if (strSubstring != null && (strSubstring.length() == 0 || !(t.matcher(strSubstring).matches() || u.matcher(strSubstring).matches()))) {
            throw new NumberParseException(2, "The phone-context value is invalid.");
        }
        if (strSubstring != null) {
            if (strSubstring.charAt(0) == '+') {
                sb.append(strSubstring);
            }
            int iIndexOf3 = string.indexOf("tel:");
            sb.append(string.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf));
        } else {
            Matcher matcher = p.matcher(string);
            if (matcher.find()) {
                charSequenceSubSequence = string.subSequence(matcher.start(), string.length());
                Matcher matcher2 = r.matcher(charSequenceSubSequence);
                if (matcher2.find()) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
                }
                Matcher matcher3 = q.matcher(charSequenceSubSequence);
                if (matcher3.find()) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher3.start());
                }
            } else {
                charSequenceSubSequence = "";
            }
            sb.append(charSequenceSubSequence);
        }
        int iIndexOf4 = sb.indexOf(";isub=");
        if (iIndexOf4 > 0) {
            sb.delete(iIndexOf4, sb.length());
        }
        int length = sb.length();
        Pattern pattern = w;
        if (!(length < 2 ? false : pattern.matcher(sb).matches())) {
            throw new NumberParseException(2, "The string supplied did not seem to be a phone number.");
        }
        boolean zN = n(str2);
        Pattern pattern2 = n;
        if (!zN && (sb.length() == 0 || !pattern2.matcher(sb).lookingAt())) {
            throw new NumberParseException(1, "Missing or invalid default region.");
        }
        Matcher matcher4 = v.matcher(sb);
        if (matcher4.find()) {
            String strSubstring2 = sb.substring(0, matcher4.start());
            if (strSubstring2.length() < 2 ? false : pattern.matcher(strSubstring2).matches()) {
                int iGroupCount = matcher4.groupCount();
                for (int i3 = 1; i3 <= iGroupCount; i3++) {
                    if (matcher4.group(i3) != null) {
                        strGroup = matcher4.group(i3);
                        sb.delete(matcher4.start(), sb.length());
                        break;
                    }
                }
            }
        }
        if (strGroup.length() > 0) {
            bz8Var.d = true;
            bz8Var.e = strGroup;
        }
        yy8 yy8VarG = g(str2);
        StringBuilder sb2 = new StringBuilder();
        try {
            iO = o(sb, yy8VarG, sb2, bz8Var);
        } catch (NumberParseException e) {
            Matcher matcher5 = pattern2.matcher(sb);
            int i4 = e.a;
            if (i4 != 1 || !matcher5.lookingAt()) {
                throw new NumberParseException(i4, e.getMessage());
            }
            iO = o(sb.substring(matcher5.end()), yy8VarG, sb2, bz8Var);
            if (iO == 0) {
                throw new NumberParseException(1, "Could not interpret numbers after plus-sign.");
            }
        }
        if (iO != 0) {
            String strL = l(iO);
            if (!strL.equals(str2)) {
                yy8VarG = "001".equals(strL) ? f(iO) : g(strL);
            }
        } else {
            q(sb);
            sb2.append((CharSequence) sb);
            int i5 = yy8VarG.X1;
            bz8Var.a = true;
            bz8Var.b = i5;
        }
        if (sb2.length() < 2) {
            throw new NumberParseException(4, "The string supplied is too short to be a phone number.");
        }
        if (yy8VarG != null) {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder(sb2);
            p(sb4, yy8VarG, sb3);
            int iU = u(sb4, yy8VarG, ey8.z1);
            if (iU != 4 && iU != 2 && iU != 5) {
                sb2 = sb4;
            }
        }
        int length2 = sb2.length();
        if (length2 < 2) {
            throw new NumberParseException(4, "The string supplied is too short to be a phone number.");
        }
        if (length2 > 17) {
            throw new NumberParseException(5, "The string supplied is too long to be a phone number.");
        }
        if (sb2.length() > 1 && sb2.charAt(0) == '0') {
            bz8Var.f = true;
            bz8Var.g = true;
            int i6 = 1;
            while (i6 < sb2.length() - 1 && sb2.charAt(i6) == '0') {
                i6++;
            }
            if (i6 != 1) {
                bz8Var.X = true;
                bz8Var.Y = i6;
            }
        }
        bz8Var.c = Long.parseLong(sb2.toString());
        return bz8Var;
    }
}
