package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g62 {
    public static final kp9 d = new kp9("https?://[^\\s<>()\\[\\]]+");
    public static final Set e = x40.O(new Character[]{Character.valueOf(JwtParser.SEPARATOR_CHAR), ',', ';', ':', '!', '?', '\'', '\"'});
    public static final kp9 f = new kp9("<[bB][rR]\\s*/?>");
    public final String a;
    public final ArrayList b;
    public final List c;

    public g62(String str, ArrayList arrayList, List list) {
        list.getClass();
        this.a = str;
        this.b = arrayList;
        this.c = list;
    }
}
