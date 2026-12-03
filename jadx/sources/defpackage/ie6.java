package defpackage;

import android.os.Bundle;
import com.stytch.sdk.ui.b2c.screens.MainScreenKt;
import com.stytch.sdk.ui.shared.components.OTPEntryKt;
import com.stytch.sdk.ui.shared.components.PhoneEntryKt;
import com.stytch.sdk.ui.shared.components.StytchAlertDialogKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ie6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ ie6(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        String str = this.b;
        switch (i) {
            case 0:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c(str, euaVar);
                return iicVar;
            case 1:
                ni6 ni6Var = (ni6) obj;
                ni6Var.getClass();
                return Boolean.valueOf(ni6Var.b <= 0.0f && !rg6.d(ni6Var.a, str));
            case 2:
                ni6 ni6Var2 = (ni6) obj;
                ni6Var2.getClass();
                return Boolean.valueOf(ni6Var2.b <= 0.0f && !rg6.d(ni6Var2.a, str));
            case 3:
                eua euaVar2 = (eua) obj;
                euaVar2.getClass();
                cua.c(str, euaVar2);
                return iicVar;
            case 4:
                eua euaVar3 = (eua) obj;
                euaVar3.getClass();
                cua.c(new i30("Code ".concat(str), "코드 ".concat(str), "コード ".concat(str), "Kod ".concat(str), "代碼".concat(str)).a(), euaVar3);
                return iicVar;
            case 5:
                return MainScreenKt.MainScreenComposable$lambda$22$lambda$21$lambda$11$lambda$8$lambda$7(str, (eua) obj);
            case 6:
                return MainScreenKt.MainScreenComposable$lambda$22$lambda$21$lambda$14$lambda$13(str, (eua) obj);
            case 7:
                Bundle bundle = (Bundle) obj;
                bundle.getClass();
                return Boolean.valueOf(rg6.d(bundle.getString("pickle.trigger"), str));
            case 8:
                eua euaVar4 = (eua) obj;
                cua.f(str, euaVar4);
                cua.l(euaVar4, 0.0f);
                return iicVar;
            case 9:
                eua euaVar5 = (eua) obj;
                euaVar5.getClass();
                cua.c(str, euaVar5);
                return iicVar;
            case 10:
                return OTPEntryKt.OTPEntry$lambda$6$lambda$5(str, (eua) obj);
            case 11:
                return PhoneEntryKt.PhoneEntry$lambda$10$lambda$9$lambda$6$lambda$5(str, (eua) obj);
            case 12:
                eua euaVar6 = (eua) obj;
                euaVar6.getClass();
                cua.c(str, euaVar6);
                return iicVar;
            case 13:
                sba sbaVar = (sba) obj;
                sbaVar.getClass();
                return Boolean.valueOf(sbaVar.b.equals(str));
            case 14:
                return StytchAlertDialogKt.StytchAlertDialog$lambda$3$lambda$2(str, (eua) obj);
            case 15:
                eua euaVar7 = (eua) obj;
                euaVar7.getClass();
                cua.g(euaVar7, 0);
                if (str != null) {
                    cua.c(str, euaVar7);
                }
                return iicVar;
            case 16:
                eua euaVar8 = (eua) obj;
                euaVar8.getClass();
                cua.g(euaVar8, 0);
                cua.c(str, euaVar8);
                return iicVar;
            case 17:
                eua euaVar9 = (eua) obj;
                euaVar9.getClass();
                su suVar = new su(str);
                fq6[] fq6VarArr = cua.a;
                euaVar9.a(aua.C, kv2.m(suVar));
                return iicVar;
            case 18:
                eua euaVar10 = (eua) obj;
                euaVar10.getClass();
                cua.c(str, euaVar10);
                return iicVar;
            default:
                return str + "/images/" + ((String) obj);
        }
    }
}
