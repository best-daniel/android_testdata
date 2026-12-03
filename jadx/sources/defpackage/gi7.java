package defpackage;

import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.user.LoginBridgeActivity;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gi7 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoginBridgeActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gi7(LoginBridgeActivity loginBridgeActivity, int i) {
        super(2);
        this.a = i;
        this.b = loginBridgeActivity;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        LoginBridgeActivity loginBridgeActivity = this.b;
        switch (i) {
            case 0:
                int i2 = LoginBridgeActivity.Y;
                loginBridgeActivity.j((OAuthToken) obj, (Throwable) obj2);
                loginBridgeActivity.finish();
                break;
            default:
                int i3 = LoginBridgeActivity.Y;
                loginBridgeActivity.j((OAuthToken) obj, (Throwable) obj2);
                loginBridgeActivity.finish();
                break;
        }
        return iicVar;
    }
}
