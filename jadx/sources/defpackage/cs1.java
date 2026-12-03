package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.ViewGroup;
import androidx.media3.exoplayer.ExoPlayer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cs1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExoPlayer b;

    public /* synthetic */ cs1(ExoPlayer exoPlayer, int i) {
        this.a = i;
        this.b = exoPlayer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        ExoPlayer exoPlayer = this.b;
        switch (i) {
            case 0:
                ((b94) obj).getClass();
                return new hs1(exoPlayer, 0);
            case 1:
                Context context = (Context) obj;
                context.getClass();
                TextureView textureView = new TextureView(context);
                textureView.setClickable(false);
                textureView.setFocusable(false);
                m8 m8Var = new m8(21, textureView, exoPlayer);
                textureView.addOnLayoutChangeListener(new um1(m8Var, 1));
                cu4 cu4Var = (cu4) exoPlayer;
                cu4Var.A1.a(new gs1(m8Var));
                cu4Var.l1(textureView);
                return textureView;
            case 2:
                TextureView textureView2 = (TextureView) obj;
                textureView2.getClass();
                cu4 cu4Var2 = (cu4) exoPlayer;
                cu4Var2.t1();
                if (textureView2 == cu4Var2.l2) {
                    cu4Var2.B0();
                }
                return iicVar;
            case 3:
                p49 p49Var = (p49) obj;
                p49Var.getClass();
                if (p49Var.getPlayer() != exoPlayer) {
                    p49Var.setPlayer(exoPlayer);
                }
                return iicVar;
            case 4:
                ((b94) obj).getClass();
                return new hs1(exoPlayer, 1);
            default:
                Context context2 = (Context) obj;
                context2.getClass();
                p49 p49Var2 = new p49(context2);
                p49Var2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                p49Var2.setPlayer(exoPlayer);
                return p49Var2;
        }
    }
}
