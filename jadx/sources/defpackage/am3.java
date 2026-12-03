package defpackage;

import android.os.Handler;
import android.os.Message;
import androidx.media3.transformer.ExportException;
import com.kakao.sdk.auth.CustomTabLauncherActivity;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class am3 implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ am3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int i2 = CustomTabLauncherActivity.g;
                message.getClass();
                xub xubVar = bka.d;
                mvd.f("handle delay message");
                ((CustomTabLauncherActivity) obj).k(new ClientError(ClientErrorCause.Cancelled));
                return true;
            case 1:
                u67 u67Var = (u67) obj;
                s67 s67Var = (s67) u67Var.e;
                s67Var.getClass();
                for (t67 t67Var : (CopyOnWriteArraySet) u67Var.f) {
                    if (!t67Var.d && t67Var.c) {
                        t15 t15VarC = t67Var.b.c();
                        t67Var.b = new lx0(3);
                        t67Var.c = false;
                        s67Var.e(t67Var.a, t15VarC);
                    }
                    hxb hxbVar = (hxb) u67Var.d;
                    hxbVar.getClass();
                    if (hxbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                i9 i9Var = (i9) obj;
                int i3 = message.what;
                if (i3 == 1) {
                    ((epb) i9Var.h).a();
                } else if (i3 == 2) {
                    ((fpb) i9Var.i).a();
                } else if (i3 == 3) {
                    ((gpb) i9Var.j).a();
                } else {
                    if (i3 != 4) {
                        return false;
                    }
                    ((hpb) i9Var.k).a();
                }
                return true;
            default:
                ycc yccVar = (ycc) obj;
                if (!yccVar.B || message.what == 4) {
                    try {
                        int i4 = message.what;
                        if (i4 == 1) {
                            ArrayList arrayList = yccVar.j;
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                ((wua) arrayList.get(i5)).start();
                            }
                        } else if (i4 == 2) {
                            yccVar.m.add((v8a) message.obj);
                            if (!yccVar.v) {
                                yccVar.i.h(3);
                                yccVar.v = true;
                            }
                        } else if (i4 == 3) {
                            yccVar.a();
                        } else {
                            if (i4 != 4) {
                                return false;
                            }
                            yccVar.b(message.arg1, (ExportException) message.obj);
                        }
                    } catch (ExportException e) {
                        yccVar.b(2, e);
                    } catch (RuntimeException e2) {
                        yccVar.b(2, ExportException.d(e2));
                    }
                }
                return true;
        }
    }
}
