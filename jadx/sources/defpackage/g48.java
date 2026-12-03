package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g48 {
    public static final Pattern b = Pattern.compile("^[\\p{L}\\p{N}]+$");
    public final String a;

    public g48(String str) {
        this.a = str.concat("_");
    }

    public final String a(Object obj) {
        String string = obj.toString();
        if (!b.matcher(string).matches()) {
            oq3.n(ch0.i("Invalid key: ", string));
            return null;
        }
        return this.a + obj;
    }
}
