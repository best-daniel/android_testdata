package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g5e extends t4e {
    public static final f6e a = new f6e(new f5e());

    public abstract String b();

    public f6e c(Map map) {
        return a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(b(), "policy");
        m30VarG.g("priority", String.valueOf(5));
        m30VarG.c("available", true);
        return m30VarG.toString();
    }
}
