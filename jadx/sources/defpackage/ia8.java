package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ia8 extends mv6 implements bb5 {
    public final /* synthetic */ Function1 X;
    public final /* synthetic */ Function1 Y;
    public final /* synthetic */ Function1 Z;
    public final /* synthetic */ ha8 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Modifier c;
    public final /* synthetic */ zh d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia8(ha8 ha8Var, Object obj, Modifier modifier, zh zhVar, Map map, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i) {
        super(2);
        this.a = ha8Var;
        this.b = obj;
        this.c = modifier;
        this.d = zhVar;
        this.e = map;
        this.f = function1;
        this.g = function2;
        this.X = function3;
        this.Y = function4;
        this.Z = function5;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iH = bc3.h(1);
        mlf.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, (Composer) obj, iH);
        return iic.a;
    }
}
