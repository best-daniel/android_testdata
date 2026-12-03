package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b5c implements bb5 {
    public final /* synthetic */ int A1;
    public final /* synthetic */ int B1;
    public final /* synthetic */ int C1;
    public final /* synthetic */ CharSequence D1;
    public final /* synthetic */ Object E1;
    public final /* synthetic */ Object F1;
    public final /* synthetic */ int X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Modifier b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ c1c f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int y1;
    public final /* synthetic */ i6c z1;

    public /* synthetic */ b5c(su suVar, Modifier modifier, long j, long j2, long j3, c1c c1cVar, long j4, int i, boolean z, int i2, int i3, Map map, Function1 function1, i6c i6cVar, int i4, int i5, int i6) {
        this.D1 = suVar;
        this.b = modifier;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = c1cVar;
        this.g = j4;
        this.X = i;
        this.Y = z;
        this.Z = i2;
        this.y1 = i3;
        this.E1 = map;
        this.F1 = function1;
        this.z1 = i6cVar;
        this.A1 = i4;
        this.B1 = i5;
        this.C1 = i6;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.B1;
        int i3 = this.A1;
        Object obj3 = this.F1;
        Object obj4 = this.E1;
        CharSequence charSequence = this.D1;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i3 | 1);
                int iH2 = bc3.h(i2);
                c5c.e((su) charSequence, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, (Map) obj4, (Function1) obj3, this.z1, (Composer) obj, iH, iH2, this.C1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i3 | 1);
                int iH4 = bc3.h(i2);
                c5c.d((String) charSequence, this.b, this.c, this.d, (w65) obj4, (w55) obj3, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, (Composer) obj, iH3, iH4, this.C1);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ b5c(String str, Modifier modifier, long j, long j2, w65 w65Var, w55 w55Var, long j3, c1c c1cVar, long j4, int i, boolean z, int i2, int i3, i6c i6cVar, int i4, int i5, int i6) {
        this.D1 = str;
        this.b = modifier;
        this.c = j;
        this.d = j2;
        this.E1 = w65Var;
        this.F1 = w55Var;
        this.e = j3;
        this.f = c1cVar;
        this.g = j4;
        this.X = i;
        this.Y = z;
        this.Z = i2;
        this.y1 = i3;
        this.z1 = i6cVar;
        this.A1 = i4;
        this.B1 = i5;
        this.C1 = i6;
    }
}
