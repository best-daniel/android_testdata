package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import com.linecorp.linesdk.openchat.ui.CreateOpenChatActivity;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class db9 extends Fragment {
    public n08 k2;
    public bl8 l2;

    @Override // androidx.fragment.app.Fragment
    public final void s() {
        int i = 1;
        this.R1 = true;
        g gVarJ = J();
        otc viewModelStore = gVarJ.getViewModelStore();
        ktc defaultViewModelProviderFactory = gVarJ.getDefaultViewModelProviderFactory();
        si3 defaultViewModelCreationExtras = gVarJ.getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        ny7 ny7Var = new ny7(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        ms2 ms2VarA = yo9.a(bl8.class);
        String strF = ms2VarA.f();
        if (strF == null) {
            oq3.n("Local and anonymous classes can not be ViewModels");
            return;
        }
        bl8 bl8Var = (bl8) ny7Var.x(ms2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
        this.l2 = bl8Var;
        int i2 = 2;
        bl8Var.d.e(this, new y35(this, i2));
        c96 c96Var = ((CreateOpenChatActivity) J()).b;
        if (c96Var == null) {
            rg6.l("binding");
            throw null;
        }
        Toolbar toolbar = (Toolbar) c96Var.c;
        toolbar.setTitle(m(R.string.openchat_create_profile_title));
        toolbar.getMenu().clear();
        toolbar.m(R.menu.menu_profile_info);
        MenuItem menuItemFindItem = toolbar.getMenu().findItem(R.id.menu_item_create_profile_done);
        menuItemFindItem.setOnMenuItemClickListener(new wk8(this, i));
        bl8 bl8Var2 = this.l2;
        if (bl8Var2 == null) {
            rg6.l("viewModel");
            throw null;
        }
        bl8Var2.m.e(this, new xk8(1, menuItemFindItem));
        n08 n08Var = this.k2;
        if (n08Var == null) {
            rg6.l("binding");
            throw null;
        }
        ((EditText) n08Var.b).addTextChangedListener(new lu6(new ej8(this, i2), 0));
        n08 n08Var2 = this.k2;
        if (n08Var2 == null) {
            rg6.l("binding");
            throw null;
        }
        TextView textView = (TextView) n08Var2.c;
        Resources resourcesL = l();
        bl8 bl8Var3 = this.l2;
        if (bl8Var3 != null) {
            textView.setText(resourcesL.getString(R.string.openchat_create_profile_input_guide, bl8Var3.c.d()));
        } else {
            rg6.l("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (!this.P1) {
            this.P1 = true;
            if (!p() || q()) {
                return;
            }
            this.G1.X.invalidateMenu();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.profile_info_fragment, viewGroup, false);
        int i = R.id.displayNameEditText;
        EditText editText = (EditText) fkf.l(viewInflate, R.id.displayNameEditText);
        if (editText != null) {
            i = R.id.displayNameGuide;
            TextView textView = (TextView) fkf.l(viewInflate, R.id.displayNameGuide);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                this.k2 = new n08(constraintLayout, editText, textView);
                return constraintLayout;
            }
        }
        s16.u("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }
}
