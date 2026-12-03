package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gd implements eh3 {
    public final eh3 a;
    public final float b;

    public gd(float f, eh3 eh3Var) {
        while (eh3Var instanceof gd) {
            eh3Var = ((gd) eh3Var).a;
            f += ((gd) eh3Var).b;
        }
        this.a = eh3Var;
        this.b = f;
    }

    @Override // defpackage.eh3
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        return this.a.equals(gdVar.a) && this.b == gdVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
