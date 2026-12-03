package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fc8 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ iz2 b;
    public final /* synthetic */ Modifier c;

    public /* synthetic */ fc8(iz2 iz2Var, Modifier modifier, int i) {
        this.a = i;
        this.b = iz2Var;
        this.c = modifier;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        j48 j48Var = s43.a;
        final Modifier modifier = this.c;
        iz2 iz2Var = this.b;
        iic iicVar = iic.a;
        boolean z = false;
        final int i2 = 2;
        final int i3 = 1;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    pd6.f(this.b, this.c, null, qc5Var, 0, 4);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    pd6.f(this.b, this.c, null, qc5Var2, 0, 4);
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else {
                    tsf tsfVar = tsf.X;
                    List list = iz2Var.e;
                    boolean zG = qc5Var3.g(modifier);
                    Object objS = qc5Var3.S();
                    if (zG || objS == j48Var) {
                        final int i4 = 3;
                        objS = new Function1() { // from class: ejb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i5 = i4;
                                Modifier modifier2 = modifier;
                                iz2 iz2Var2 = (iz2) obj3;
                                switch (i5) {
                                    case 0:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                    case 1:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, true).e(modifier2);
                                    case 2:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, false).e(modifier2);
                                    default:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                }
                            }
                        };
                        qc5Var3.o0(objS);
                    }
                    tsfVar.b(list, (Function1) objS, 384, qc5Var3, 0);
                }
                break;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (!qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    qc5Var4.Y();
                } else {
                    tsf tsfVar2 = tsf.X;
                    List list2 = iz2Var.e;
                    boolean zG2 = qc5Var4.g(modifier);
                    Object objS2 = qc5Var4.S();
                    if (zG2 || objS2 == j48Var) {
                        objS2 = new Function1() { // from class: ejb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i5 = i2;
                                Modifier modifier2 = modifier;
                                iz2 iz2Var2 = (iz2) obj3;
                                switch (i5) {
                                    case 0:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                    case 1:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, true).e(modifier2);
                                    case 2:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, false).e(modifier2);
                                    default:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                }
                            }
                        };
                        qc5Var4.o0(objS2);
                    }
                    tsfVar2.b(list2, (Function1) objS2, 384, qc5Var4, 0);
                }
                break;
            case 4:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                qc5 qc5Var5 = (qc5) composer5;
                if (!qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    qc5Var5.Y();
                } else {
                    tsf tsfVar3 = tsf.X;
                    List list3 = iz2Var.e;
                    boolean zG3 = qc5Var5.g(modifier);
                    Object objS3 = qc5Var5.S();
                    if (zG3 || objS3 == j48Var) {
                        final int i5 = z ? 1 : 0;
                        objS3 = new Function1() { // from class: ejb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i6 = i5;
                                Modifier modifier2 = modifier;
                                iz2 iz2Var2 = (iz2) obj3;
                                switch (i6) {
                                    case 0:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                    case 1:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, true).e(modifier2);
                                    case 2:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, false).e(modifier2);
                                    default:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                }
                            }
                        };
                        qc5Var5.o0(objS3);
                    }
                    tsfVar3.b(list3, (Function1) objS3, 384, qc5Var5, 0);
                }
                break;
            case 5:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qc5 qc5Var6 = (qc5) composer6;
                if (!qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    qc5Var6.Y();
                } else {
                    tsf tsfVar4 = tsf.X;
                    List list4 = iz2Var.e;
                    boolean zG4 = qc5Var6.g(modifier);
                    Object objS4 = qc5Var6.S();
                    if (zG4 || objS4 == j48Var) {
                        objS4 = new Function1() { // from class: ejb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i6 = i3;
                                Modifier modifier2 = modifier;
                                iz2 iz2Var2 = (iz2) obj3;
                                switch (i6) {
                                    case 0:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                    case 1:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, true).e(modifier2);
                                    case 2:
                                        iz2Var2.getClass();
                                        return ljb.i(iz2Var2, false).e(modifier2);
                                    default:
                                        iz2Var2.getClass();
                                        return ljb.k(iz2Var2).e(modifier2);
                                }
                            }
                        };
                        qc5Var6.o0(objS4);
                    }
                    tsfVar4.b(list4, (Function1) objS4, 384, qc5Var6, 0);
                }
                break;
            case 6:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                qc5 qc5Var7 = (qc5) composer7;
                if (!qc5Var7.V(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    qc5Var7.Y();
                } else {
                    pd6.f(this.b, this.c, null, qc5Var7, 0, 4);
                }
                break;
            default:
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                qc5 qc5Var8 = (qc5) composer8;
                if (!qc5Var8.V(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    qc5Var8.Y();
                } else {
                    pd6.f(this.b, this.c, null, qc5Var8, 0, 4);
                }
                break;
        }
        return iicVar;
    }
}
