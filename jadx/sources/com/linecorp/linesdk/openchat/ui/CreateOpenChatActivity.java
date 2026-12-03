package com.linecorp.linesdk.openchat.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.google.android.material.appbar.AppBarLayout;
import com.linecorp.linesdk.openchat.OpenChatRoomInfo;
import com.linecorp.linesdk.openchat.ui.CreateOpenChatActivity;
import com.pickle.client.R;
import defpackage.bl8;
import defpackage.c96;
import defpackage.db9;
import defpackage.fkf;
import defpackage.hh3;
import defpackage.hh8;
import defpackage.kw;
import defpackage.mi3;
import defpackage.mo0;
import defpackage.ms2;
import defpackage.ny7;
import defpackage.oq3;
import defpackage.otc;
import defpackage.qo;
import defpackage.rg6;
import defpackage.s16;
import defpackage.si3;
import defpackage.x21;
import defpackage.xub;
import defpackage.yk8;
import defpackage.yo9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CreateOpenChatActivity extends kw {
    public static final /* synthetic */ int f = 0;
    public c96 b;
    public bl8 d;
    public final xub c = new xub(new qo(this, 6));
    public final int e = 1;

    public final int j(int i, boolean z) {
        Fragment yk8Var;
        String str;
        j supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        mo0 mo0Var = new mo0(supportFragmentManager);
        if (z) {
            if (i == 1) {
                str = "ChatroomInfo";
            } else {
                if (i != 2) {
                    throw null;
                }
                str = "UserProfile";
            }
            if (!mo0Var.h) {
                oq3.j("This FragmentTransaction is not allowed to be added to the back stack.");
                return 0;
            }
            mo0Var.g = true;
            mo0Var.i = str;
        }
        int iB = hh3.B(i);
        if (iB == 0) {
            yk8Var = new yk8();
        } else {
            if (iB != 1) {
                x21.d();
                return 0;
            }
            yk8Var = new db9();
        }
        mo0Var.f(R.id.container, yk8Var, null, 2);
        return mo0Var.d(false);
    }

    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_create_open_chat, (ViewGroup) null, false);
        int i2 = R.id.appbar;
        if (((AppBarLayout) fkf.l(viewInflate, R.id.appbar)) != null) {
            i2 = R.id.container;
            if (((ConstraintLayout) fkf.l(viewInflate, R.id.container)) != null) {
                i2 = R.id.progressBar;
                ProgressBar progressBar = (ProgressBar) fkf.l(viewInflate, R.id.progressBar);
                if (progressBar != null) {
                    i2 = R.id.toolbar;
                    Toolbar toolbar = (Toolbar) fkf.l(viewInflate, R.id.toolbar);
                    if (toolbar != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        this.b = new c96(constraintLayout, progressBar, toolbar);
                        setContentView(constraintLayout);
                        mi3 mi3Var = new mi3(getSharedPreferences("openchat", 0), this);
                        otc viewModelStore = getViewModelStore();
                        si3 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        ny7 ny7Var = new ny7(viewModelStore, mi3Var, defaultViewModelCreationExtras);
                        ms2 ms2VarA = yo9.a(bl8.class);
                        String strF = ms2VarA.f();
                        if (strF == null) {
                            oq3.n("Local and anonymous classes can not be ViewModels");
                            return;
                        }
                        bl8 bl8Var = (bl8) ny7Var.x(ms2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
                        this.d = bl8Var;
                        bl8Var.h.e(this, new hh8(this) { // from class: ji3
                            public final /* synthetic */ CreateOpenChatActivity b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Type inference failed for: r3v2, types: [ki3] */
                            @Override // defpackage.hh8
                            public final void a(Object obj) {
                                int i3 = i;
                                int i4 = 0;
                                final CreateOpenChatActivity createOpenChatActivity = this.b;
                                switch (i3) {
                                    case 0:
                                        int i5 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_open_chatroom_info", (OpenChatRoomInfo) obj));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 1:
                                        int i6 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_error_result", ((u37) obj).c));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 2:
                                        Boolean bool = (Boolean) obj;
                                        int i7 = CreateOpenChatActivity.f;
                                        c96 c96Var = createOpenChatActivity.b;
                                        if (c96Var == null) {
                                            rg6.l("binding");
                                            throw null;
                                        }
                                        ProgressBar progressBar2 = (ProgressBar) c96Var.b;
                                        bool.getClass();
                                        progressBar2.setVisibility(bool.booleanValue() ? 0 : 8);
                                        return;
                                    default:
                                        Boolean bool2 = (Boolean) obj;
                                        int i8 = CreateOpenChatActivity.f;
                                        bool2.getClass();
                                        if (bool2.booleanValue()) {
                                            int i9 = 1;
                                            boolean z = w37.a(createOpenChatActivity) != null;
                                            nh nhVar = new nh(createOpenChatActivity);
                                            jh jhVar = nhVar.a;
                                            jhVar.f = jhVar.a.getText(R.string.openchat_not_agree_with_terms);
                                            jhVar.k = new DialogInterface.OnDismissListener() { // from class: ki3
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    int i10 = CreateOpenChatActivity.f;
                                                    createOpenChatActivity.finish();
                                                }
                                            };
                                            if (z) {
                                                nhVar.setPositiveButton(R.string.open_line, new li3(createOpenChatActivity, i4));
                                                nhVar.setNegativeButton(R.string.common_cancel, new li3(createOpenChatActivity, i9));
                                            } else {
                                                nhVar.setPositiveButton(android.R.string.ok, new li3(createOpenChatActivity, 2));
                                            }
                                            nhVar.create().show();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        bl8 bl8Var2 = this.d;
                        if (bl8Var2 == null) {
                            rg6.l("viewModel");
                            throw null;
                        }
                        final int i3 = 1;
                        bl8Var2.i.e(this, new hh8(this) { // from class: ji3
                            public final /* synthetic */ CreateOpenChatActivity b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Type inference failed for: r3v2, types: [ki3] */
                            @Override // defpackage.hh8
                            public final void a(Object obj) {
                                int i4 = i3;
                                int i5 = 0;
                                final CreateOpenChatActivity createOpenChatActivity = this.b;
                                switch (i4) {
                                    case 0:
                                        int i6 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_open_chatroom_info", (OpenChatRoomInfo) obj));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 1:
                                        int i7 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_error_result", ((u37) obj).c));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 2:
                                        Boolean bool = (Boolean) obj;
                                        int i8 = CreateOpenChatActivity.f;
                                        c96 c96Var = createOpenChatActivity.b;
                                        if (c96Var == null) {
                                            rg6.l("binding");
                                            throw null;
                                        }
                                        ProgressBar progressBar2 = (ProgressBar) c96Var.b;
                                        bool.getClass();
                                        progressBar2.setVisibility(bool.booleanValue() ? 0 : 8);
                                        return;
                                    default:
                                        Boolean bool2 = (Boolean) obj;
                                        int i9 = CreateOpenChatActivity.f;
                                        bool2.getClass();
                                        if (bool2.booleanValue()) {
                                            int i10 = 1;
                                            boolean z = w37.a(createOpenChatActivity) != null;
                                            nh nhVar = new nh(createOpenChatActivity);
                                            jh jhVar = nhVar.a;
                                            jhVar.f = jhVar.a.getText(R.string.openchat_not_agree_with_terms);
                                            jhVar.k = new DialogInterface.OnDismissListener() { // from class: ki3
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    int i11 = CreateOpenChatActivity.f;
                                                    createOpenChatActivity.finish();
                                                }
                                            };
                                            if (z) {
                                                nhVar.setPositiveButton(R.string.open_line, new li3(createOpenChatActivity, i5));
                                                nhVar.setNegativeButton(R.string.common_cancel, new li3(createOpenChatActivity, i10));
                                            } else {
                                                nhVar.setPositiveButton(android.R.string.ok, new li3(createOpenChatActivity, 2));
                                            }
                                            nhVar.create().show();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        bl8 bl8Var3 = this.d;
                        if (bl8Var3 == null) {
                            rg6.l("viewModel");
                            throw null;
                        }
                        final int i4 = 2;
                        bl8Var3.j.e(this, new hh8(this) { // from class: ji3
                            public final /* synthetic */ CreateOpenChatActivity b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Type inference failed for: r3v2, types: [ki3] */
                            @Override // defpackage.hh8
                            public final void a(Object obj) {
                                int i5 = i4;
                                int i6 = 0;
                                final CreateOpenChatActivity createOpenChatActivity = this.b;
                                switch (i5) {
                                    case 0:
                                        int i7 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_open_chatroom_info", (OpenChatRoomInfo) obj));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 1:
                                        int i8 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_error_result", ((u37) obj).c));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 2:
                                        Boolean bool = (Boolean) obj;
                                        int i9 = CreateOpenChatActivity.f;
                                        c96 c96Var = createOpenChatActivity.b;
                                        if (c96Var == null) {
                                            rg6.l("binding");
                                            throw null;
                                        }
                                        ProgressBar progressBar2 = (ProgressBar) c96Var.b;
                                        bool.getClass();
                                        progressBar2.setVisibility(bool.booleanValue() ? 0 : 8);
                                        return;
                                    default:
                                        Boolean bool2 = (Boolean) obj;
                                        int i10 = CreateOpenChatActivity.f;
                                        bool2.getClass();
                                        if (bool2.booleanValue()) {
                                            int i11 = 1;
                                            boolean z = w37.a(createOpenChatActivity) != null;
                                            nh nhVar = new nh(createOpenChatActivity);
                                            jh jhVar = nhVar.a;
                                            jhVar.f = jhVar.a.getText(R.string.openchat_not_agree_with_terms);
                                            jhVar.k = new DialogInterface.OnDismissListener() { // from class: ki3
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    int i12 = CreateOpenChatActivity.f;
                                                    createOpenChatActivity.finish();
                                                }
                                            };
                                            if (z) {
                                                nhVar.setPositiveButton(R.string.open_line, new li3(createOpenChatActivity, i6));
                                                nhVar.setNegativeButton(R.string.common_cancel, new li3(createOpenChatActivity, i11));
                                            } else {
                                                nhVar.setPositiveButton(android.R.string.ok, new li3(createOpenChatActivity, 2));
                                            }
                                            nhVar.create().show();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        bl8 bl8Var4 = this.d;
                        if (bl8Var4 == null) {
                            rg6.l("viewModel");
                            throw null;
                        }
                        final int i5 = 3;
                        bl8Var4.k.e(this, new hh8(this) { // from class: ji3
                            public final /* synthetic */ CreateOpenChatActivity b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Type inference failed for: r3v2, types: [ki3] */
                            @Override // defpackage.hh8
                            public final void a(Object obj) {
                                int i6 = i5;
                                int i7 = 0;
                                final CreateOpenChatActivity createOpenChatActivity = this.b;
                                switch (i6) {
                                    case 0:
                                        int i8 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_open_chatroom_info", (OpenChatRoomInfo) obj));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 1:
                                        int i9 = CreateOpenChatActivity.f;
                                        createOpenChatActivity.setResult(-1, new Intent().putExtra("arg_error_result", ((u37) obj).c));
                                        createOpenChatActivity.finish();
                                        return;
                                    case 2:
                                        Boolean bool = (Boolean) obj;
                                        int i10 = CreateOpenChatActivity.f;
                                        c96 c96Var = createOpenChatActivity.b;
                                        if (c96Var == null) {
                                            rg6.l("binding");
                                            throw null;
                                        }
                                        ProgressBar progressBar2 = (ProgressBar) c96Var.b;
                                        bool.getClass();
                                        progressBar2.setVisibility(bool.booleanValue() ? 0 : 8);
                                        return;
                                    default:
                                        Boolean bool2 = (Boolean) obj;
                                        int i11 = CreateOpenChatActivity.f;
                                        bool2.getClass();
                                        if (bool2.booleanValue()) {
                                            int i12 = 1;
                                            boolean z = w37.a(createOpenChatActivity) != null;
                                            nh nhVar = new nh(createOpenChatActivity);
                                            jh jhVar = nhVar.a;
                                            jhVar.f = jhVar.a.getText(R.string.openchat_not_agree_with_terms);
                                            jhVar.k = new DialogInterface.OnDismissListener() { // from class: ki3
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    int i13 = CreateOpenChatActivity.f;
                                                    createOpenChatActivity.finish();
                                                }
                                            };
                                            if (z) {
                                                nhVar.setPositiveButton(R.string.open_line, new li3(createOpenChatActivity, i7));
                                                nhVar.setNegativeButton(R.string.common_cancel, new li3(createOpenChatActivity, i12));
                                            } else {
                                                nhVar.setPositiveButton(android.R.string.ok, new li3(createOpenChatActivity, 2));
                                            }
                                            nhVar.create().show();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        j(this.e, false);
                        return;
                    }
                }
            }
        }
        s16.u("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }
}
