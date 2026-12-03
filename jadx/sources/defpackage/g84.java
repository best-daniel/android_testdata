package defpackage;

import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g84 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public m30 g;
    public int h;
    public final /* synthetic */ k84 i;

    public g84(k84 k84Var, String str) {
        this.i = k84Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append(JwtParser.SEPARATOR_CHAR);
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.a.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.a.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final h84 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            k84 k84Var = this.i;
            if (i >= size) {
                this.h++;
                return new h84(k84Var, this);
            }
            if (!k84Var.E1.p((du8) arrayList.get(i))) {
                try {
                    k84Var.u(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
