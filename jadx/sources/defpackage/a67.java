package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a67 implements tw7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public rv7 c;
    public ExpandedMenuView d;
    public sw7 e;
    public z57 f;

    public a67(Context context) {
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    @Override // defpackage.tw7
    public final boolean b(gqb gqbVar) {
        boolean zHasVisibleItems = gqbVar.hasVisibleItems();
        Context context = gqbVar.a;
        if (!zHasVisibleItems) {
            return false;
        }
        tv7 tv7Var = new tv7();
        tv7Var.a = gqbVar;
        nh nhVar = new nh(context);
        a67 a67Var = new a67(nhVar.getContext());
        tv7Var.c = a67Var;
        a67Var.e = tv7Var;
        gqbVar.b(a67Var, context);
        a67 a67Var2 = tv7Var.c;
        z57 z57Var = a67Var2.f;
        if (z57Var == null) {
            z57Var = new z57(a67Var2);
            a67Var2.f = z57Var;
        }
        jh jhVar = nhVar.a;
        jhVar.n = z57Var;
        jhVar.o = tv7Var;
        View view = gqbVar.C1;
        if (view != null) {
            jhVar.e = view;
        } else {
            jhVar.c = gqbVar.B1;
            nhVar.setTitle(gqbVar.A1);
        }
        jhVar.l = tv7Var;
        oh ohVarCreate = nhVar.create();
        tv7Var.b = ohVarCreate;
        ohVarCreate.setOnDismissListener(tv7Var);
        WindowManager.LayoutParams attributes = tv7Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        tv7Var.b.show();
        sw7 sw7Var = this.e;
        if (sw7Var == null) {
            return true;
        }
        sw7Var.F(gqbVar);
        return true;
    }

    @Override // defpackage.tw7
    public final void c(rv7 rv7Var, boolean z) {
        sw7 sw7Var = this.e;
        if (sw7Var != null) {
            sw7Var.c(rv7Var, z);
        }
    }

    @Override // defpackage.tw7
    public final boolean d() {
        return false;
    }

    @Override // defpackage.tw7
    public final boolean e(zv7 zv7Var) {
        return false;
    }

    @Override // defpackage.tw7
    public final void g(sw7 sw7Var) {
        throw null;
    }

    @Override // defpackage.tw7
    public final boolean h(zv7 zv7Var) {
        return false;
    }

    @Override // defpackage.tw7
    public final void i() {
        z57 z57Var = this.f;
        if (z57Var != null) {
            z57Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.tw7
    public final void k(Context context, rv7 rv7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = rv7Var;
        z57 z57Var = this.f;
        if (z57Var != null) {
            z57Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
