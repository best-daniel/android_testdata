package defpackage;

import androidx.compose.runtime.Composer;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hp implements Serializable {
    public static final int $stable = 0;
    private final String key;

    public hp() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.key = "Screen#".concat(string);
    }

    public abstract void Content(Composer composer, int i);

    public String getKey() {
        return this.key;
    }

    public ada getLifecycleOwner() {
        return hv3.a;
    }
}
