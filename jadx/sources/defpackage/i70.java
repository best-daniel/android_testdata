package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.service.voice.VoiceInteractionSession;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.runtime.j;
import com.pickle.client.R;
import com.pickle.client.app.AssistantSessionService;
import com.pickle.client.app.PickleApplication;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i70 extends VoiceInteractionSession implements a37, v9a {
    public final y68 a;
    public final c37 b;
    public final t9a c;
    public final hxa d;

    public i70(AssistantSessionService assistantSessionService) {
        super(assistantSessionService);
        this.a = j.f(null);
        this.b = new c37(this, true);
        this.c = new t9a(new u9a(this, new nd6(this, 28)));
        Context applicationContext = assistantSessionService.getApplicationContext();
        applicationContext.getClass();
        this.d = new hxa((PickleApplication) applicationContext, new b1(this, 13));
    }

    @Override // defpackage.a37
    public final j27 getLifecycle() {
        return this.b;
    }

    @Override // defpackage.v9a
    public final s9a getSavedStateRegistry() {
        return this.c.b;
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onCreate() {
        super.onCreate();
        setDisabledShowContext(3);
        this.c.a(null);
        this.b.i(h27.c);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final View onCreateContentView() {
        Context context = getContext();
        context.getClass();
        n43 n43Var = new n43(context);
        n43Var.setTag(R.id.view_tree_lifecycle_owner, this);
        n43Var.setTag(R.id.view_tree_saved_state_registry_owner, this);
        n43Var.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: h70
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                view.getClass();
                windowInsets.getClass();
                WindowInsets rootWindowInsets = view.getRootWindowInsets();
                if (rootWindowInsets == null) {
                    rootWindowInsets = windowInsets;
                }
                ((tbb) this.a.a).setValue(rootWindowInsets);
                return windowInsets;
            }
        });
        n43Var.setContent(new z23(new eo(this, 4), true, 1146434941));
        return n43Var;
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onDestroy() {
        this.b.i(h27.a);
        super.onDestroy();
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onHide() {
        eu1 eu1Var;
        super.onHide();
        this.b.i(h27.c);
        hxa hxaVar = this.d;
        ((tbb) ((y68) hxaVar.d)).setValue(null);
        w10 w10Var = (w10) hxaVar.e;
        if (w10Var == null || !w10Var.s1) {
            return;
        }
        w10Var.s1 = false;
        if (!w10Var.r1 || (eu1Var = w10Var.t1) == null) {
            return;
        }
        eu1Var.invoke(Boolean.FALSE);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onShow(Bundle bundle, int i) {
        super.onShow(bundle, i);
        this.b.i(h27.e);
    }
}
