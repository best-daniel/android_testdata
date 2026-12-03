package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bk6 {
    public static final Set a;
    public static final List b;
    public static final LinkedHashMap c;
    public static final Map d;
    public static final Map e;
    public static final uj6 f;

    static {
        String str;
        Set setO = x40.O(new Byte[]{(byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 5, (byte) 9, (byte) 10, (byte) 11});
        ArrayList arrayList = new ArrayList(kv2.d(setO, 10));
        Iterator it = setO.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) it.next()).byteValue()));
        }
        a = jv2.A0(arrayList);
        uj6 uj6Var = uj6.Kieuk;
        uj6 uj6Var2 = uj6.Giyeok;
        uj6 uj6Var3 = uj6.Nieun;
        uj6 uj6Var4 = uj6.Digeut;
        uj6 uj6Var5 = uj6.Rieul;
        uj6 uj6Var6 = uj6.Mieum;
        uj6 uj6Var7 = uj6.Bieup;
        uj6 uj6Var8 = uj6.Siot;
        uj6 uj6Var9 = uj6.Ieung;
        uj6 uj6Var10 = uj6.Jieut;
        uj6 uj6Var11 = uj6.Chieut;
        uj6 uj6Var12 = uj6.Tieut;
        uj6 uj6Var13 = uj6.Pieup;
        uj6 uj6Var14 = uj6.Hieut;
        b = kv2.n(uj6Var2, uj6Var2, uj6Var3, uj6Var4, uj6Var4, uj6Var5, uj6Var6, uj6Var7, uj6Var7, uj6Var8, uj6Var8, uj6Var9, uj6Var10, uj6Var10, uj6Var11, uj6Var, uj6Var12, uj6Var13, uj6Var14);
        qq4 qq4Var = uj6.F1;
        int iD = kq7.d(kv2.d(qq4Var, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        x2 x2Var = new x2(qq4Var, 0);
        while (x2Var.hasNext()) {
            Object next = x2Var.next();
            switch (((uj6) next).ordinal()) {
                case 0:
                    str = "ㄱ";
                    break;
                case 1:
                    str = "ㄴ";
                    break;
                case 2:
                    str = "ㄷ";
                    break;
                case 3:
                    str = "ㄹ";
                    break;
                case 4:
                    str = "ㅁ";
                    break;
                case 5:
                    str = "ㅂ";
                    break;
                case 6:
                    str = "ㅅ";
                    break;
                case 7:
                    str = "ㅇ";
                    break;
                case 8:
                    str = "ㅈ";
                    break;
                case 9:
                    str = "ㅊ";
                    break;
                case 10:
                    str = "ㅋ";
                    break;
                case 11:
                    str = "ㅌ";
                    break;
                case 12:
                    str = "ㅍ";
                    break;
                case 13:
                    str = "ㅎ";
                    break;
                default:
                    x21.d();
                    return;
            }
            linkedHashMap.put(str, next);
        }
        c = jq7.j(linkedHashMap, jq7.g(new lr8("ㄲ", uj6Var2), new lr8("ㄳ", uj6Var2), new lr8("ㄵ", uj6Var3), new lr8("ㄶ", uj6Var3), new lr8("ㄸ", uj6Var4), new lr8("ㄺ", uj6Var5), new lr8("ㄻ", uj6Var5), new lr8("ㄼ", uj6Var5), new lr8("ㄽ", uj6Var5), new lr8("ㄾ", uj6Var5), new lr8("ㄿ", uj6Var5), new lr8("ㅀ", uj6Var5), new lr8("ㅃ", uj6Var7), new lr8("ㅄ", uj6Var7), new lr8("ㅆ", uj6Var8), new lr8("ㅉ", uj6Var10)));
        d = jq7.g(new lr8("a", uj6Var9), new lr8("b", uj6Var7), new lr8("c", uj6Var11), new lr8("d", uj6Var4), new lr8("e", uj6Var9), new lr8("f", uj6Var13), new lr8("g", uj6Var2), new lr8("h", uj6Var14), new lr8("i", uj6Var9), new lr8("j", uj6Var10), new lr8("k", uj6Var2), new lr8("l", uj6Var5), new lr8("m", uj6Var6), new lr8("n", uj6Var3), new lr8("o", uj6Var9), new lr8("p", uj6Var13), new lr8("q", uj6Var2), new lr8("r", uj6Var5), new lr8("s", uj6Var8), new lr8("t", uj6Var12), new lr8("u", uj6Var9), new lr8("v", uj6Var7), new lr8("w", uj6Var9), new lr8("x", uj6Var10), new lr8("y", uj6Var9), new lr8("z", uj6Var10));
        e = jq7.g(new lr8("ł", "l"), new lr8("ø", "o"), new lr8("đ", "d"), new lr8("ħ", "h"), new lr8("ŧ", "t"), new lr8("ı", "i"), new lr8("ß", "s"), new lr8("æ", "a"), new lr8("œ", "o"), new lr8("ð", "d"), new lr8("þ", "t"));
        f = uj6Var9;
    }
}
