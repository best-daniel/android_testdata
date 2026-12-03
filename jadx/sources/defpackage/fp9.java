package defpackage;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fp9 extends ep9 {
    public final vg8 b;

    public fp9(vg8 vg8Var, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.b = vg8Var;
    }

    @Override // defpackage.ep9
    public final Object b() {
        return this.b.s();
    }

    @Override // defpackage.ep9
    public final void d(Object obj, so6 so6Var, dp9 dp9Var) throws IllegalAccessException {
        Field field = dp9Var.d;
        Object objA = dp9Var.e.a(so6Var);
        if (objA == null && dp9Var.f) {
            return;
        }
        if (dp9Var.g) {
            throw new JsonIOException("Cannot set value of 'static final' ".concat(cp9.c(field, false)));
        }
        field.set(obj, objA);
    }

    @Override // defpackage.ep9
    public final Object c(Object obj) {
        return obj;
    }
}
