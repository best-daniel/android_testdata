package defpackage;

import com.stytch.sdk.ui.b2b.components.ResendableOTPKt;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e53 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;

    public /* synthetic */ e53(y68 y68Var, int i) {
        this.a = i;
        this.b = y68Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    @Override // defpackage.ma5
    public final Object invoke() {
        double dDoubleValue;
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                y68Var.setValue(Boolean.FALSE);
                return iicVar;
            case 1:
                Boolean bool = (Boolean) y68Var.getValue();
                bool.booleanValue();
                return bool;
            case 2:
                ((ma5) y68Var.getValue()).invoke();
                return iicVar;
            case 3:
                ((ma5) y68Var.getValue()).invoke();
                return iicVar;
            case 4:
                return new qx6((Function1) y68Var.getValue());
            case 5:
                return (iz6) ((ma5) y68Var.getValue()).invoke();
            case 6:
                return new f07((Function1) y68Var.getValue());
            case 7:
                y68Var.setValue(Boolean.FALSE);
                return iicVar;
            case 8:
                uv6 uv6Var = (uv6) y68Var.getValue();
                if (uv6Var != null) {
                    return uv6Var;
                }
                r86.d("Required value was null.");
                rr3.d();
                return null;
            case 9:
                return ResendableOTPKt.ResendableOTP$lambda$16$lambda$15$lambda$14(y68Var);
            case 10:
                return ResendableOTPKt.ResendableOTP$lambda$18$lambda$17(y68Var);
            case 11:
                return ResendableOTPKt.ResendableOTP$lambda$20$lambda$19(y68Var);
            case 12:
                Boolean bool2 = (Boolean) y68Var.getValue();
                bool2.getClass();
                return bool2;
            case 13:
                return (p24) y68Var.getValue();
            case 14:
                y68Var.setValue(Boolean.FALSE);
                return iicVar;
            case 15:
                y68Var.setValue(Boolean.FALSE);
                return iicVar;
            case 16:
                y68Var.setValue(Boolean.TRUE);
                return iicVar;
            case 17:
                return (uv6) y68Var.getValue();
            default:
                ag6 ag6Var = (ag6) ((Map) y68Var.getValue()).get("device.safe_area_top");
                b bVar = ag6Var != null ? (b) ag6Var.a.invoke() : null;
                d dVar = bVar instanceof d ? (d) bVar : null;
                if (dVar != null) {
                    InlineClassDescriptor inlineClassDescriptor = tn6.a;
                    Double dH = yob.h(dVar.a());
                    if (dH != null) {
                        dDoubleValue = dH.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                } else {
                    dDoubleValue = 0.0d;
                }
                return Double.valueOf(dDoubleValue);
        }
    }
}
