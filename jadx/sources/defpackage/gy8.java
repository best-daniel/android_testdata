package defpackage;

import com.google.i18n.phonenumbers.MissingMetadataException;
import com.google.i18n.phonenumbers.NumberParseException;
import io.jsonwebtoken.JwtParser;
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
public final class gy8 {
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
    public static gy8 y;
    public final b85 a;
    public final HashMap b;
    public final r26 c = new r26(17);
    public final HashSet d = new HashSet(35);
    public final d26 e = new d26(100);
    public final HashSet f = new HashSet(320);
    public final HashSet g = new HashSet();

    static {
        Character chValueOf = Character.valueOf(JwtParser.SEPARATOR_CHAR);
        h = Logger.getLogger(gy8.class.getName());
        HashMap map = new HashMap();
        map.put(54, "9");
        i = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        hashSet2.add(54);
        hashSet2.add(55);
        hashSet2.add(62);
        hashSet2.addAll(hashSet);
        Collections.unmodifiableSet(hashSet2);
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
        o = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        p = Pattern.compile("(\\p{Nd})");
        q = Pattern.compile("[+＋\\p{Nd}]");
        r = Pattern.compile("[\\\\/] *x");
        s = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        t = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        String strM = oe9.m("\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*", string, "\\p{Nd}]*");
        String strA = a(true);
        a(false);
        u = Pattern.compile("(?:" + strA + ")$", 66);
        v = Pattern.compile(strM + "(?:" + strA + ")?", 66);
        Pattern.compile("(\\D+)");
        w = Pattern.compile("(\\$\\d)");
        x = Pattern.compile("\\(?\\$1\\)?");
        y = null;
    }

    public gy8(b85 b85Var, HashMap map) {
        this.a = b85Var;
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() == 1 && "001".equals(list.get(0))) {
                this.g.add(entry.getKey());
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
        String strL = ch0.l(ch0.o(";ext=".concat(b(20)), "|", "[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|anexo)[:\\.．]?[  \\t,-]*" + b(20) + "#?", "|", "[  \\t,]*(?:[xｘ#＃~～]|int|ｉｎｔ)[:\\.．]?[  \\t,-]*" + b(9) + "#?"), "|", "[- ]+" + b(6) + "#");
        if (!z) {
            return strL;
        }
        return px3.j(strL, "|", "[  \\t]*(?:,{2}|;)[:\\.．]?[  \\t,-]*" + b(15) + "#?", "|", "[  \\t]*(?:,)+[:\\.．]?[  \\t,-]*" + b(9) + "#?");
    }

    public static String b(int i2) {
        return qq6.f(i2, "(\\p{Nd}{1,", "})");
    }

    public static synchronized gy8 e() {
        gy8 gy8Var;
        gy8Var = y;
        if (gy8Var == null) {
            ou3 ou3Var = ou3.d;
            gy8Var = new gy8(new b85(ou3Var.c, ou3Var.b, ou3Var.a), ukf.o());
            synchronized (gy8.class) {
                y = gy8Var;
            }
        }
        return gy8Var;
    }

    public static az8 h(zy8 zy8Var, int i2) {
        switch (hh3.B(i2)) {
            case 0:
            case 2:
                return zy8Var.d;
            case 1:
                return zy8Var.f;
            case 3:
                return zy8Var.X;
            case 4:
                return zy8Var.Z;
            case 5:
                return zy8Var.z1;
            case 6:
                return zy8Var.D1;
            case 7:
                return zy8Var.B1;
            case 8:
                return zy8Var.F1;
            case 9:
                return zy8Var.H1;
            case 10:
                return zy8Var.L1;
            default:
                return zy8Var.b;
        }
    }

    public static void m(StringBuilder sb) {
        if (t.matcher(sb).matches()) {
            sb.replace(0, sb.length(), o(sb, l));
        } else {
            sb.replace(0, sb.length(), n(sb));
        }
    }

    public static String n(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            int iDigit = Character.digit(charSequence.charAt(i2), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            }
        }
        return sb.toString();
    }

    public static String o(CharSequence charSequence, Map map) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            Character ch = (Character) map.get(Character.valueOf(Character.toUpperCase(charSequence.charAt(i2))));
            if (ch != null) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void q(int i2, int i3, StringBuilder sb) {
        int iB = hh3.B(i3);
        if (iB == 0) {
            sb.insert(0, i2).insert(0, '+');
        } else if (iB == 1) {
            sb.insert(0, " ").insert(0, i2).insert(0, '+');
        } else {
            if (iB != 3) {
                return;
            }
            sb.insert(0, "-").insert(0, i2).insert(0, '+').insert(0, "tel:");
        }
    }

    public static int r(StringBuilder sb, zy8 zy8Var, int i2) {
        az8 az8VarH = h(zy8Var, i2);
        ArrayList arrayList = az8VarH.d.isEmpty() ? zy8Var.b.d : az8VarH.d;
        ArrayList arrayList2 = az8VarH.e;
        if (i2 == 3) {
            az8 az8VarH2 = h(zy8Var, 1);
            if (az8VarH2.d.size() == 1 && ((Integer) az8VarH2.d.get(0)).intValue() == -1) {
                return r(sb, zy8Var, 2);
            }
            az8 az8VarH3 = h(zy8Var, 2);
            ArrayList arrayList3 = az8VarH3.d;
            ArrayList arrayList4 = az8VarH3.d;
            boolean z = (arrayList3.size() == 1 && ((Integer) arrayList4.get(0)).intValue() == -1) ? false : true;
            ArrayList arrayList5 = az8VarH3.e;
            if (z) {
                ArrayList arrayList6 = new ArrayList(arrayList);
                if (arrayList4.size() == 0) {
                    arrayList4 = zy8Var.b.d;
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

    public final int c(StringBuilder sb, StringBuilder sb2) {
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

    public final String d(cz8 cz8Var, int i2) {
        d26 d26Var;
        vy8 vy8Var;
        int i3;
        StringBuilder sb = new StringBuilder(20);
        int i4 = 0;
        sb.setLength(0);
        int i5 = cz8Var.a;
        StringBuilder sb2 = new StringBuilder();
        if (cz8Var.f && (i3 = cz8Var.X) > 0) {
            char[] cArr = new char[i3];
            Arrays.fill(cArr, '0');
            sb2.append(new String(cArr));
        }
        sb2.append(cz8Var.b);
        String string = sb2.toString();
        if (i2 == 1) {
            sb.append(string);
            q(i5, 1, sb);
        } else if (this.b.containsKey(Integer.valueOf(i5))) {
            String strI = i(i5);
            zy8 zy8VarF = "001".equals(strI) ? f(i5) : g(strI);
            ArrayList arrayList = (zy8VarF.l2.size() == 0 || i2 == 3) ? zy8VarF.k2 : zy8VarF.l2;
            int size = arrayList.size();
            while (true) {
                d26Var = this.e;
                if (i4 >= size) {
                    vy8Var = null;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                vy8Var = (vy8) obj;
                int size2 = vy8Var.c.size();
                if (size2 != 0) {
                    if (!d26Var.u((String) vy8Var.c.get(size2 - 1)).matcher(string).lookingAt()) {
                        continue;
                    }
                }
                if (d26Var.u(vy8Var.a).matcher(string).matches()) {
                    break;
                }
            }
            if (vy8Var != null) {
                String str = vy8Var.b;
                Matcher matcher = d26Var.u(vy8Var.a).matcher(string);
                String str2 = vy8Var.e;
                string = (i2 != 3 || str2 == null || str2.length() <= 0) ? matcher.replaceAll(str) : matcher.replaceAll(w.matcher(str).replaceFirst(str2));
                if (i2 == 4) {
                    Matcher matcher2 = o.matcher(string);
                    if (matcher2.lookingAt()) {
                        string = matcher2.replaceFirst("");
                    }
                    string = matcher2.reset(string).replaceAll("-");
                }
            }
            sb.append(string);
            if (cz8Var.c && cz8Var.d.length() > 0) {
                if (i2 == 4) {
                    sb.append(";ext=");
                    sb.append(cz8Var.d);
                } else if (zy8VarF.d2) {
                    sb.append(zy8VarF.e2);
                    sb.append(cz8Var.d);
                } else {
                    sb.append(" ext. ");
                    sb.append(cz8Var.d);
                }
            }
            q(i5, i2, sb);
        } else {
            sb.append(string);
        }
        return sb.toString();
    }

    public final zy8 f(int i2) {
        if (!this.g.contains(Integer.valueOf(i2))) {
            return null;
        }
        List list = (List) ukf.o().get(Integer.valueOf(i2));
        if (list != null && !list.contains("001")) {
            oq3.n(ih1.g(i2, " calling code belongs to a geo entity"));
            return null;
        }
        b85 b85Var = this.a;
        b85 b85Var2 = (b85) ((pz0) ((c96) b85Var.c).u(((g48) b85Var.b).a(Integer.valueOf(i2)))).b;
        zy8 zy8Var = (zy8) ((ConcurrentHashMap) b85Var2.b).get(Integer.valueOf(i2));
        String strJ = oe9.j(i2, "Missing metadata for country code ");
        if (zy8Var != null) {
            return zy8Var;
        }
        throw new MissingMetadataException(strJ);
    }

    public final zy8 g(String str) {
        if (!j(str)) {
            return null;
        }
        if (str.equals("001")) {
            oq3.n(str.concat(" region code is a non-geo entity"));
            return null;
        }
        b85 b85Var = this.a;
        zy8 zy8Var = (zy8) ((ConcurrentHashMap) ((b85) ((pz0) ((c96) b85Var.c).u(((g48) b85Var.b).a(str))).c).b).get(str);
        String strConcat = "Missing metadata for region code ".concat(str);
        if (zy8Var != null) {
            return zy8Var;
        }
        throw new MissingMetadataException(strConcat);
    }

    public final String i(int i2) {
        List list = (List) this.b.get(Integer.valueOf(i2));
        return list == null ? "ZZ" : (String) list.get(0);
    }

    public final boolean j(String str) {
        return str != null && this.f.contains(str);
    }

    public final int k(CharSequence charSequence, zy8 zy8Var, StringBuilder sb, cz8 cz8Var) throws NumberParseException {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder(charSequence);
        String str = zy8Var != null ? zy8Var.Y1 : "NonMatch";
        if (sb2.length() != 0) {
            Matcher matcher = n.matcher(sb2);
            if (matcher.lookingAt()) {
                sb2.delete(0, matcher.end());
                m(sb2);
            } else {
                Pattern patternU = this.e.u(str);
                m(sb2);
                Matcher matcher2 = patternU.matcher(sb2);
                if (matcher2.lookingAt()) {
                    int iEnd = matcher2.end();
                    Matcher matcher3 = p.matcher(sb2.substring(iEnd));
                    if (!matcher3.find() || !n(matcher3.group(1)).equals("0")) {
                        sb2.delete(0, iEnd);
                    }
                }
            }
            if (sb2.length() <= 2) {
                throw new NumberParseException(3, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int iC = c(sb2, sb);
            if (iC == 0) {
                throw new NumberParseException(1, "Country calling code supplied was not recognised.");
            }
            cz8Var.a = iC;
            return iC;
        }
        if (zy8Var != null) {
            int i2 = zy8Var.X1;
            String strValueOf = String.valueOf(i2);
            String string = sb2.toString();
            if (string.startsWith(strValueOf)) {
                StringBuilder sb3 = new StringBuilder(string.substring(strValueOf.length()));
                az8 az8Var = zy8Var.b;
                l(sb3, zy8Var, null);
                r26 r26Var = this.c;
                if ((!r26Var.r(sb2, az8Var) && r26Var.r(sb3, az8Var)) || r(sb2, zy8Var, 12) == 6) {
                    sb.append((CharSequence) sb3);
                    cz8Var.a = i2;
                    return i2;
                }
            }
        }
        cz8Var.a = 0;
        return 0;
    }

    public final void l(StringBuilder sb, zy8 zy8Var, StringBuilder sb2) {
        int length = sb.length();
        String str = zy8Var.g2;
        if (length == 0 || str.length() == 0) {
            return;
        }
        Matcher matcher = this.e.u(str).matcher(sb);
        if (matcher.lookingAt()) {
            az8 az8Var = zy8Var.b;
            r26 r26Var = this.c;
            boolean zR = r26Var.r(sb, az8Var);
            int iGroupCount = matcher.groupCount();
            String str2 = zy8Var.i2;
            if (str2 == null || str2.length() == 0 || matcher.group(iGroupCount) == null) {
                if (!zR || r26Var.r(sb.substring(matcher.end()), az8Var)) {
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
            if (!zR || r26Var.r(sb3.toString(), az8Var)) {
                if (sb2 != null && iGroupCount > 1) {
                    sb2.append(matcher.group(1));
                }
                sb.replace(0, sb.length(), sb3.toString());
            }
        }
    }

    public final cz8 p(String str, String str2) throws NumberParseException {
        CharSequence charSequenceSubSequence;
        int iK;
        cz8 cz8Var = new cz8();
        if (str == null) {
            throw new NumberParseException(2, "The phone number supplied was null.");
        }
        if (str.length() > 250) {
            throw new NumberParseException(5, "The string supplied was too long to parse.");
        }
        StringBuilder sb = new StringBuilder();
        String string = str.toString();
        int iIndexOf = string.indexOf(";phone-context=");
        String strGroup = "";
        if (iIndexOf >= 0) {
            int i2 = iIndexOf + 15;
            if (i2 < string.length() - 1 && string.charAt(i2) == '+') {
                int iIndexOf2 = string.indexOf(59, i2);
                if (iIndexOf2 > 0) {
                    sb.append(string.substring(i2, iIndexOf2));
                } else {
                    sb.append(string.substring(i2));
                }
            }
            int iIndexOf3 = string.indexOf("tel:");
            sb.append(string.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf));
        } else {
            Matcher matcher = q.matcher(string);
            if (matcher.find()) {
                charSequenceSubSequence = string.subSequence(matcher.start(), string.length());
                Matcher matcher2 = s.matcher(charSequenceSubSequence);
                if (matcher2.find()) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
                }
                Matcher matcher3 = r.matcher(charSequenceSubSequence);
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
        Pattern pattern = v;
        if (!(length < 2 ? false : pattern.matcher(sb).matches())) {
            throw new NumberParseException(2, "The string supplied did not seem to be a phone number.");
        }
        boolean zJ = j(str2);
        Pattern pattern2 = n;
        if (!zJ && (sb.length() == 0 || !pattern2.matcher(sb).lookingAt())) {
            throw new NumberParseException(1, "Missing or invalid default region.");
        }
        Matcher matcher4 = u.matcher(sb);
        if (matcher4.find()) {
            String strSubstring = sb.substring(0, matcher4.start());
            if (strSubstring.length() < 2 ? false : pattern.matcher(strSubstring).matches()) {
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
            cz8Var.c = true;
            cz8Var.d = strGroup;
        }
        zy8 zy8VarG = g(str2);
        StringBuilder sb2 = new StringBuilder();
        try {
            iK = k(sb, zy8VarG, sb2, cz8Var);
        } catch (NumberParseException e) {
            Matcher matcher5 = pattern2.matcher(sb);
            int i4 = e.a;
            if (i4 != 1 || !matcher5.lookingAt()) {
                throw new NumberParseException(i4, e.getMessage());
            }
            iK = k(sb.substring(matcher5.end()), zy8VarG, sb2, cz8Var);
            if (iK == 0) {
                throw new NumberParseException(1, "Could not interpret numbers after plus-sign.");
            }
        }
        if (iK != 0) {
            String strI = i(iK);
            if (!strI.equals(str2)) {
                zy8VarG = "001".equals(strI) ? f(iK) : g(strI);
            }
        } else {
            m(sb);
            sb2.append((CharSequence) sb);
            if (str2 != null) {
                cz8Var.a = zy8VarG.X1;
            }
        }
        if (sb2.length() < 2) {
            throw new NumberParseException(4, "The string supplied is too short to be a phone number.");
        }
        if (zy8VarG != null) {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder(sb2);
            l(sb4, zy8VarG, sb3);
            int iR = r(sb4, zy8VarG, 12);
            if (iR != 4 && iR != 2 && iR != 5) {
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
            cz8Var.e = true;
            cz8Var.f = true;
            int i5 = 1;
            while (i5 < sb2.length() - 1 && sb2.charAt(i5) == '0') {
                i5++;
            }
            if (i5 != 1) {
                cz8Var.g = true;
                cz8Var.X = i5;
            }
        }
        cz8Var.b = Long.parseLong(sb2.toString());
        return cz8Var;
    }
}
