package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.b;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.transformer.CompositionPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pickle.client.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b49 extends FrameLayout {
    public static final float[] V2;
    public final Method A1;
    public final Drawable A2;
    public final CopyOnWriteArrayList B1;
    public final Drawable B2;
    public final RecyclerView C1;
    public final String C2;
    public final w39 D1;
    public final String D2;
    public final tl4 E1;
    public p39 E2;
    public final r39 F1;
    public boolean F2;
    public final r39 G1;
    public boolean G2;
    public final yn7 H1;
    public boolean H2;
    public final PopupWindow I1;
    public boolean I2;
    public final int J1;
    public boolean J2;
    public final ImageView K1;
    public boolean K2;
    public final ImageView L1;
    public int L2;
    public final ImageView M1;
    public boolean M2;
    public final View N1;
    public int N2;
    public final View O1;
    public int O2;
    public final TextView P1;
    public long[] P2;
    public final TextView Q1;
    public boolean[] Q2;
    public final ImageView R1;
    public final long[] R2;
    public final ImageView S1;
    public final boolean[] S2;
    public final ImageView T1;
    public long T2;
    public final ImageView U1;
    public boolean U2;
    public final ImageView V1;
    public final ImageView W1;
    public final View X1;
    public final View Y1;
    public final View Z1;
    public final g49 a;
    public final TextView a2;
    public final Resources b;
    public final TextView b2;
    public final Handler c;
    public final fw3 c2;
    public final s39 d;
    public final StringBuilder d2;
    public final Class e;
    public final Formatter e2;
    public final Method f;
    public final z7c f2;
    public final Method g;
    public final a8c g2;
    public final q39 h2;
    public final Drawable i2;
    public final Drawable j2;
    public final Drawable k2;
    public final Drawable l2;
    public final Drawable m2;
    public final String n2;
    public final String o2;
    public final String p2;
    public final Drawable q2;
    public final Drawable r2;
    public final float s2;
    public final float t2;
    public final String u2;
    public final String v2;
    public final Drawable w2;
    public final Drawable x2;
    public final Class y1;
    public final String y2;
    public final Method z1;
    public final String z2;

    static {
        yt7.a("media3.ui");
        V2 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public b49(Context context) {
        Method method;
        Method method2;
        Method method3;
        Class<CompositionPlayer> cls;
        Method method4;
        super(context, null, 0);
        Class cls2 = Boolean.TYPE;
        this.I2 = true;
        this.L2 = 5000;
        this.O2 = 0;
        this.N2 = 200;
        LayoutInflater.from(context).inflate(R.layout.exo_player_control_view, this);
        setDescendantFocusability(262144);
        this.d = new s39(this);
        this.B1 = new CopyOnWriteArrayList();
        this.f2 = new z7c();
        this.g2 = new a8c();
        StringBuilder sb = new StringBuilder();
        this.d2 = sb;
        this.e2 = new Formatter(sb, Locale.getDefault());
        this.P2 = new long[0];
        this.Q2 = new boolean[0];
        this.R2 = new long[0];
        this.S2 = new boolean[0];
        this.h2 = new q39(this, 0);
        try {
            method = ExoPlayer.class.getMethod("setScrubbingModeEnabled", cls2);
            try {
                method2 = ExoPlayer.class.getMethod("isScrubbingModeEnabled", null);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                method2 = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            method = null;
        }
        this.e = ExoPlayer.class;
        this.f = method;
        this.g = method2;
        try {
            cls = CompositionPlayer.class;
            int i = CompositionPlayer.b;
            try {
                method3 = cls.getMethod("setScrubbingModeEnabled", cls2);
                try {
                    method4 = cls.getMethod("isScrubbingModeEnabled", null);
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    method4 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                method3 = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            method3 = null;
            cls = null;
        }
        this.y1 = cls;
        this.z1 = method3;
        this.A1 = method4;
        this.a2 = (TextView) findViewById(R.id.exo_duration);
        this.b2 = (TextView) findViewById(R.id.exo_position);
        ImageView imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.U1 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.d);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.V1 = imageView2;
        int i2 = 2;
        sm4 sm4Var = new sm4(this, i2);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(sm4Var);
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.W1 = imageView3;
        sm4 sm4Var2 = new sm4(this, i2);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(sm4Var2);
        }
        View viewFindViewById = findViewById(R.id.exo_settings);
        this.X1 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.d);
        }
        View viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.Y1 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.d);
        }
        View viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.Z1 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.d);
        }
        fw3 fw3Var = (fw3) findViewById(R.id.exo_progress);
        View viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (fw3Var != null) {
            this.c2 = fw3Var;
        } else if (viewFindViewById4 != null) {
            fw3Var = new fw3(context);
            fw3Var.setId(R.id.exo_progress);
            fw3Var.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(fw3Var, iIndexOfChild);
            this.c2 = fw3Var;
        } else {
            this.c2 = null;
            fw3Var = null;
        }
        if (fw3Var != null) {
            s39 s39Var = this.d;
            s39Var.getClass();
            fw3Var.O1.add(s39Var);
        }
        this.c = mmc.k(null);
        Resources resources = context.getResources();
        this.b = resources;
        ImageView imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
        this.M1 = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.d);
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.exo_prev);
        this.K1 = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_previous, context.getTheme()));
            imageView5.setOnClickListener(this.d);
        }
        ImageView imageView6 = (ImageView) findViewById(R.id.exo_next);
        this.L1 = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_next, context.getTheme()));
            imageView6.setOnClickListener(this.d);
        }
        Typeface typefaceA = xu9.a(context, R.font.roboto_medium_numbers);
        ImageView imageView7 = (ImageView) findViewById(R.id.exo_rew);
        TextView textView = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_simple_rewind, context.getTheme()));
            this.O1 = imageView7;
            this.Q1 = null;
        } else if (textView != null) {
            textView.setTypeface(typefaceA);
            this.Q1 = textView;
            this.O1 = textView;
        } else {
            this.Q1 = null;
            this.O1 = null;
        }
        View view = this.O1;
        if (view != null) {
            view.setOnClickListener(this.d);
        }
        ImageView imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
        TextView textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_simple_fastforward, context.getTheme()));
            this.N1 = imageView8;
            this.P1 = null;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceA);
            this.P1 = textView2;
            this.N1 = textView2;
        } else {
            this.P1 = null;
            this.N1 = null;
        }
        View view2 = this.N1;
        if (view2 != null) {
            view2.setOnClickListener(this.d);
        }
        ImageView imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.R1 = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(this.d);
        }
        ImageView imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
        this.S1 = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(this.d);
        }
        this.s2 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.t2 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        ImageView imageView11 = (ImageView) findViewById(R.id.exo_vr);
        this.T1 = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_vr, context.getTheme()));
            n(imageView11, false);
        }
        g49 g49Var = new g49(this);
        this.a = g49Var;
        g49Var.D = true;
        w39 w39Var = new w39(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.D1 = w39Var;
        this.J1 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.C1 = recyclerView;
        recyclerView.setAdapter(w39Var);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.I1 = popupWindow;
        popupWindow.setOnDismissListener(this.d);
        this.U2 = true;
        this.H1 = new yn7(getResources());
        this.w2 = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_on, context.getTheme());
        this.x2 = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_off, context.getTheme());
        this.y2 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.z2 = resources.getString(R.string.exo_controls_cc_disabled_description);
        this.F1 = new r39(this, 1);
        this.G1 = new r39(this, 0);
        this.E1 = new tl4(this, resources.getStringArray(R.array.exo_controls_playback_speeds), V2);
        this.i2 = resources.getDrawable(R.drawable.exo_styled_controls_play, context.getTheme());
        this.j2 = resources.getDrawable(R.drawable.exo_styled_controls_pause, context.getTheme());
        this.A2 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit, context.getTheme());
        this.B2 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter, context.getTheme());
        this.k2 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_off, context.getTheme());
        this.l2 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_one, context.getTheme());
        this.m2 = resources.getDrawable(R.drawable.exo_styled_controls_repeat_all, context.getTheme());
        this.q2 = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_on, context.getTheme());
        this.r2 = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_off, context.getTheme());
        this.C2 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.D2 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.n2 = resources.getString(R.string.exo_controls_repeat_off_description);
        this.o2 = resources.getString(R.string.exo_controls_repeat_one_description);
        this.p2 = resources.getString(R.string.exo_controls_repeat_all_description);
        this.u2 = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.v2 = resources.getString(R.string.exo_controls_shuffle_off_description);
        g49Var.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        g49Var.h(this.N1, true);
        g49Var.h(this.O1, true);
        g49Var.h(imageView5, true);
        g49Var.h(imageView6, true);
        g49Var.h(imageView10, false);
        g49Var.h(imageView, false);
        g49Var.h(imageView11, false);
        g49Var.h(imageView9, this.O2 != 0);
        addOnLayoutChangeListener(new um1(this, 3));
    }

    public static boolean b(p39 p39Var, a8c a8cVar) {
        b8c b8cVarL0;
        int iO;
        aq0 aq0Var = (aq0) p39Var;
        if (!aq0Var.K(17) || (iO = (b8cVarL0 = ((cu4) aq0Var).L0()).o()) <= 1 || iO > 100) {
            return false;
        }
        for (int i = 0; i < iO; i++) {
            if (b8cVarL0.m(i, a8cVar, 0L).k == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        p39 p39Var = this.E2;
        if (p39Var == null || !((aq0) p39Var).K(13)) {
            return;
        }
        cu4 cu4Var = (cu4) this.E2;
        cu4Var.t1();
        b39 b39Var = new b39(f, cu4Var.B2.o.b);
        cu4Var.t1();
        if (cu4Var.B2.o.equals(b39Var)) {
            return;
        }
        a39 a39VarG = cu4Var.B2.g(b39Var);
        cu4Var.X1++;
        cu4Var.z1.g.d(4, b39Var).b();
        cu4Var.r1(a39VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    public final boolean c(KeyEvent keyEvent) {
        aq0 aq0Var;
        int keyCode = keyEvent.getKeyCode();
        p39 p39Var = this.E2;
        if (p39Var == null || !(keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                if (((cu4) p39Var).Q0() != 4) {
                    aq0 aq0Var2 = (aq0) p39Var;
                    if (aq0Var2.K(12)) {
                        cu4 cu4Var = (cu4) aq0Var2;
                        cu4Var.t1();
                        aq0Var2.W(12, cu4Var.y2);
                    }
                }
            } else if (keyCode == 89) {
                aq0 aq0Var3 = (aq0) p39Var;
                if (aq0Var3.K(11)) {
                    cu4 cu4Var2 = (cu4) aq0Var3;
                    cu4Var2.t1();
                    aq0Var3.W(11, -cu4Var2.x2);
                } else if (keyEvent.getRepeatCount() == 0) {
                    if (keyCode != 79 || keyCode == 85) {
                        if (mmc.R(p39Var, this.I2)) {
                            mmc.z(p39Var);
                        } else {
                            aq0Var = (aq0) p39Var;
                            if (aq0Var.K(1)) {
                                ((cu4) aq0Var).h1(false);
                            }
                        }
                    } else if (keyCode == 87) {
                        aq0 aq0Var4 = (aq0) p39Var;
                        if (aq0Var4.K(9)) {
                            aq0Var4.V();
                        }
                    } else if (keyCode == 88) {
                        aq0 aq0Var5 = (aq0) p39Var;
                        if (aq0Var5.K(7)) {
                            aq0Var5.X();
                        }
                    } else if (keyCode == 126) {
                        mmc.z(p39Var);
                    } else if (keyCode == 127) {
                        String str = mmc.a;
                        aq0 aq0Var6 = (aq0) p39Var;
                        if (aq0Var6.K(1)) {
                            ((cu4) aq0Var6).h1(false);
                        }
                    }
                }
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode != 79) {
                    if (mmc.R(p39Var, this.I2)) {
                        mmc.z(p39Var);
                    } else {
                        aq0Var = (aq0) p39Var;
                        if (aq0Var.K(1)) {
                            ((cu4) aq0Var).h1(false);
                        }
                    }
                } else if (mmc.R(p39Var, this.I2)) {
                    mmc.z(p39Var);
                } else {
                    aq0Var = (aq0) p39Var;
                    if (aq0Var.K(1)) {
                        ((cu4) aq0Var).h1(false);
                    }
                }
            }
        }
        return true;
    }

    public final void d(kn9 kn9Var, View view) {
        this.C1.setAdapter(kn9Var);
        u();
        this.U2 = false;
        PopupWindow popupWindow = this.I1;
        popupWindow.dismiss();
        this.U2 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i = this.J1;
        popupWindow.showAsDropDown(view, width - i, (-popupWindow.getHeight()) - i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    public final up9 e(wbc wbcVar, int i) {
        String strM;
        String string;
        String strC;
        int i2 = 4;
        kcf.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        b66 b66Var = wbcVar.a;
        int i3 = 0;
        int i4 = 0;
        while (i3 < b66Var.size()) {
            vbc vbcVar = (vbc) b66Var.get(i3);
            if (vbcVar.b.c == i) {
                int i5 = 0;
                while (i5 < vbcVar.a) {
                    if (vbcVar.d[i5] == i2) {
                        b bVar = vbcVar.b.d[i5];
                        int i6 = bVar.e;
                        int i7 = bVar.k;
                        if ((i6 & 2) == 0) {
                            yn7 yn7Var = this.H1;
                            Resources resources = (Resources) yn7Var.b;
                            Resources resources2 = (Resources) yn7Var.b;
                            String str = bVar.p;
                            int i8 = bVar.J;
                            int i9 = bVar.x;
                            int i10 = i4;
                            int i11 = bVar.w;
                            String str2 = bVar.l;
                            int iG = vy7.g(str);
                            if (iG == -1) {
                                String str3 = null;
                                if (str2 == null) {
                                    strC = null;
                                    break;
                                }
                                String[] strArrSplit = TextUtils.isEmpty(str2) ? new String[0] : str2.trim().split("(\\s*,\\s*)", -1);
                                int length = strArrSplit.length;
                                String[] strArr = strArrSplit;
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= length) {
                                        strC = null;
                                        break;
                                    }
                                    strC = vy7.c(strArr[i12]);
                                    if (strC != null && vy7.k(strC)) {
                                        break;
                                    }
                                    i12++;
                                }
                                if (strC == null) {
                                    if (str2 != null) {
                                        for (String str4 : TextUtils.isEmpty(str2) ? new String[0] : str2.trim().split("(\\s*,\\s*)", -1)) {
                                            String strC2 = vy7.c(str4);
                                            if (strC2 != null && vy7.h(strC2)) {
                                                str3 = strC2;
                                                break;
                                            }
                                        }
                                    }
                                    if (str3 != null) {
                                        iG = 1;
                                    } else if (i11 != -1 || i9 != -1) {
                                        iG = 2;
                                    } else if (i8 == -1 && bVar.L == -1) {
                                        iG = -1;
                                    } else {
                                        iG = 1;
                                    }
                                } else {
                                    iG = 2;
                                }
                            }
                            if (iG == 2) {
                                strM = yn7Var.w(yn7Var.q(bVar), (i11 == -1 || i9 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i11), Integer.valueOf(i9)), i7 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                            } else if (iG == 1) {
                                String strM2 = yn7Var.m(bVar);
                                if (i8 == -1 || i8 < 1) {
                                    string = "";
                                } else if (i8 == 1) {
                                    string = resources.getString(R.string.exo_track_mono);
                                } else if (i8 == 2) {
                                    string = resources.getString(R.string.exo_track_stereo);
                                } else if (i8 == 6 || i8 == 7) {
                                    string = resources.getString(R.string.exo_track_surround_5_point_1);
                                } else {
                                    string = i8 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
                                }
                                strM = yn7Var.w(strM2, string, i7 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                            } else {
                                strM = yn7Var.m(bVar);
                            }
                            if (strM.isEmpty()) {
                                String str5 = bVar.d;
                                strM = (str5 == null || str5.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str5);
                            }
                            y39 y39Var = new y39(wbcVar, i3, i5, strM);
                            i4 = i10 + 1;
                            int iF = t56.f(objArrCopyOf.length, i4);
                            if (iF > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
                            }
                            objArrCopyOf[i10] = y39Var;
                        }
                    }
                    i5++;
                    b66Var = b66Var;
                    vbcVar = vbcVar;
                    i2 = 4;
                }
            }
            i3++;
            b66Var = b66Var;
            i2 = 4;
        }
        return b66.n(i4, objArrCopyOf);
    }

    public final void f() {
        g49 g49Var = this.a;
        int i = g49Var.A;
        if (i == 3 || i == 2) {
            return;
        }
        g49Var.f();
        if (!g49Var.D) {
            g49Var.i(2);
        } else if (g49Var.A == 1) {
            g49Var.n.start();
        } else {
            g49Var.o.start();
        }
    }

    public final boolean g(p39 p39Var) {
        Class cls;
        return (p39Var == null || (cls = this.y1) == null || !cls.isAssignableFrom(p39Var.getClass())) ? false : true;
    }

    public p39 getPlayer() {
        return this.E2;
    }

    public int getRepeatToggleModes() {
        return this.O2;
    }

    public boolean getShowShuffleButton() {
        return this.a.b(this.S1);
    }

    public boolean getShowSubtitleButton() {
        return this.a.b(this.U1);
    }

    public int getShowTimeoutMs() {
        return this.L2;
    }

    public boolean getShowVrButton() {
        return this.a.b(this.T1);
    }

    public final boolean h(p39 p39Var) {
        Class cls;
        return (p39Var == null || (cls = this.e) == null || !cls.isAssignableFrom(p39Var.getClass())) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean i() {
        g49 g49Var = this.a;
        return g49Var.A == 0 && g49Var.a.k();
    }

    public final boolean j(p39 p39Var) {
        try {
            if (h(p39Var)) {
                Method method = this.g;
                method.getClass();
                Object objInvoke = method.invoke(p39Var, null);
                objInvoke.getClass();
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            if (g(p39Var)) {
                Method method2 = this.A1;
                method2.getClass();
                Object objInvoke2 = method2.invoke(p39Var, null);
                objInvoke2.getClass();
                if (((Boolean) objInvoke2).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (IllegalAccessException | InvocationTargetException e) {
            ms4.l(e);
            return false;
        }
    }

    public final boolean k() {
        return getVisibility() == 0;
    }

    public final void l(p39 p39Var, long j) {
        if (this.J2) {
            aq0 aq0Var = (aq0) p39Var;
            if (aq0Var.K(17) && aq0Var.K(10)) {
                b8c b8cVarL0 = ((cu4) aq0Var).L0();
                int iO = b8cVarL0.o();
                int i = 0;
                while (true) {
                    long jT = mmc.T(b8cVarL0.m(i, this.g2, 0L).k);
                    if (j < jT) {
                        break;
                    }
                    if (i == iO - 1) {
                        j = jT;
                        break;
                    } else {
                        j -= jT;
                        i++;
                    }
                }
                aq0Var.U(i, j, false);
            }
        } else {
            aq0 aq0Var2 = (aq0) p39Var;
            if (aq0Var2.K(5)) {
                aq0Var2.U(((cu4) aq0Var2).H0(), j, false);
            }
        }
        s();
    }

    public final void m() {
        q();
        p();
        t();
        v();
        x();
        r();
        w();
    }

    public final void n(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.s2 : this.t2);
    }

    public final void o(boolean z) {
        if (this.F2 == z) {
            return;
        }
        this.F2 = z;
        String str = this.D2;
        Drawable drawable = this.B2;
        String str2 = this.C2;
        Drawable drawable2 = this.A2;
        ImageView imageView = this.V1;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            }
        }
        ImageView imageView2 = this.W1;
        if (imageView2 == null) {
            return;
        }
        if (z) {
            imageView2.setImageDrawable(drawable2);
            imageView2.setContentDescription(str2);
        } else {
            imageView2.setImageDrawable(drawable);
            imageView2.setContentDescription(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g49 g49Var = this.a;
        g49Var.a.addOnLayoutChangeListener(g49Var.y);
        this.G2 = true;
        if (i()) {
            g49Var.g();
        }
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g49 g49Var = this.a;
        g49Var.a.removeOnLayoutChangeListener(g49Var.y);
        this.G2 = false;
        removeCallbacks(this.h2);
        g49Var.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.a.b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void p() {
        boolean zK;
        boolean zK2;
        boolean zK3;
        boolean zK4;
        boolean zK5;
        long j;
        long j2;
        if (k() && this.G2) {
            p39 p39Var = this.E2;
            if (p39Var != null) {
                zK = (this.H2 && b(p39Var, this.g2)) ? ((aq0) p39Var).K(10) : ((aq0) p39Var).K(5);
                aq0 aq0Var = (aq0) p39Var;
                zK3 = aq0Var.K(7);
                zK4 = aq0Var.K(11);
                zK5 = aq0Var.K(12);
                zK2 = aq0Var.K(9);
            } else {
                zK = false;
                zK2 = false;
                zK3 = false;
                zK4 = false;
                zK5 = false;
            }
            Resources resources = this.b;
            View view = this.O1;
            if (zK4) {
                p39 p39Var2 = this.E2;
                if (p39Var2 != null) {
                    cu4 cu4Var = (cu4) p39Var2;
                    cu4Var.t1();
                    j2 = cu4Var.x2;
                } else {
                    j2 = 5000;
                }
                int i = (int) (j2 / 1000);
                TextView textView = this.Q1;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, i, Integer.valueOf(i)));
                }
            }
            View view2 = this.N1;
            if (zK5) {
                p39 p39Var3 = this.E2;
                if (p39Var3 != null) {
                    cu4 cu4Var2 = (cu4) p39Var3;
                    cu4Var2.t1();
                    j = cu4Var2.y2;
                } else {
                    j = 15000;
                }
                int i2 = (int) (j / 1000);
                TextView textView2 = this.P1;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(i2));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, i2, Integer.valueOf(i2)));
                }
            }
            n(this.K1, zK3);
            n(view, zK4);
            n(view2, zK5);
            n(this.L1, zK2);
            fw3 fw3Var = this.c2;
            if (fw3Var != null) {
                fw3Var.setEnabled(zK);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    public final void q() {
        ImageView imageView;
        boolean z;
        if (k() && this.G2 && (imageView = this.M1) != null) {
            boolean zR = mmc.R(this.E2, this.I2);
            Drawable drawable = zR ? this.i2 : this.j2;
            int i = zR ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.b.getString(i));
            p39 p39Var = this.E2;
            boolean z2 = false;
            if (p39Var != null) {
                int iQ0 = ((cu4) p39Var).Q0();
                aq0 aq0Var = (aq0) p39Var;
                if (aq0Var.K(16)) {
                    cu4 cu4Var = (cu4) aq0Var;
                    b8c b8cVarL0 = cu4Var.L0();
                    if ((b8cVarL0.p() ? null : b8cVarL0.m(cu4Var.H0(), (a8c) aq0Var.a, 0L).b) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                boolean zK = aq0Var.K(1);
                boolean z3 = iQ0 == 1 && aq0Var.K(2);
                boolean z4 = iQ0 == 4 && aq0Var.K(4);
                if (z && (zK || z3 || z4)) {
                    z2 = true;
                }
            }
            n(imageView, z2);
        }
    }

    public final void r() {
        tl4 tl4Var;
        p39 p39Var = this.E2;
        if (p39Var == null) {
            return;
        }
        cu4 cu4Var = (cu4) p39Var;
        cu4Var.t1();
        float f = cu4Var.B2.o.a;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            tl4Var = this.E1;
            float[] fArr = (float[]) tl4Var.f;
            if (i >= fArr.length) {
                break;
            }
            float fAbs = Math.abs(f - fArr[i]);
            if (fAbs < f2) {
                i2 = i;
                f2 = fAbs;
            }
            i++;
        }
        tl4Var.d = i2;
        String str = ((String[]) tl4Var.e)[i2];
        w39 w39Var = this.D1;
        w39Var.d[0] = str;
        n(this.X1, w39Var.k(1) || w39Var.k(0));
    }

    public final void s() {
        long jE0;
        long jD0;
        if (k() && this.G2) {
            p39 p39Var = this.E2;
            if (p39Var == null || !((aq0) p39Var).K(16)) {
                jE0 = 0;
                jD0 = 0;
            } else {
                long j = this.T2;
                cu4 cu4Var = (cu4) p39Var;
                cu4Var.t1();
                jE0 = cu4Var.E0(cu4Var.B2) + j;
                jD0 = cu4Var.D0() + this.T2;
            }
            TextView textView = this.b2;
            if (textView != null && !this.K2) {
                textView.setText(mmc.w(this.d2, this.e2, jE0));
            }
            fw3 fw3Var = this.c2;
            if (fw3Var != null) {
                fw3Var.setPosition(jE0);
                if (j(p39Var)) {
                    jD0 = jE0;
                }
                fw3Var.setBufferedPosition(jD0);
            }
            q39 q39Var = this.h2;
            removeCallbacks(q39Var);
            int iQ0 = p39Var == null ? 1 : ((cu4) p39Var).Q0();
            if (p39Var == null || !((aq0) p39Var).O()) {
                if (iQ0 == 4 || iQ0 == 1) {
                    return;
                }
                postDelayed(q39Var, 1000L);
                return;
            }
            long jMin = Math.min(fw3Var != null ? fw3Var.getPreferredUpdateDelay() : 1000L, 1000 - (jE0 % 1000));
            cu4 cu4Var2 = (cu4) p39Var;
            cu4Var2.t1();
            float f = cu4Var2.B2.o.a;
            postDelayed(q39Var, mmc.h(f > 0.0f ? (long) (jMin / f) : 1000L, this.N2, 1000L));
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.a.D = z;
    }

    public void setMediaRouteButtonViewProvider(fuc fucVar) {
        View viewFindViewById = findViewById(R.id.exo_media_route_button_placeholder);
        if (viewFindViewById == null) {
            oq3.j("The media route button placeholder is missing.");
            return;
        }
        if (fucVar == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            oq3.j("The media route button placeholder has no parent view.");
            return;
        }
        n67 n67VarA = fucVar.a();
        i46 i46Var = new i46(this, viewFindViewById, viewGroup);
        Handler handler = this.c;
        Objects.requireNonNull(handler);
        n67VarA.a(new zle(3, n67VarA, i46Var), new l63(handler, 1));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(t39 t39Var) {
        boolean z = t39Var != null;
        ImageView imageView = this.V1;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = t39Var != null;
        ImageView imageView2 = this.W1;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(p39 p39Var) {
        crf.q(Looper.myLooper() == Looper.getMainLooper());
        crf.f(p39Var == null || ((cu4) p39Var).H1 == Looper.getMainLooper());
        p39 p39Var2 = this.E2;
        if (p39Var2 == p39Var) {
            return;
        }
        s39 s39Var = this.d;
        if (p39Var2 != null) {
            ((cu4) p39Var2).b1(s39Var);
        }
        this.E2 = p39Var;
        if (p39Var != null) {
            u67 u67Var = ((cu4) p39Var).A1;
            s39Var.getClass();
            u67Var.a(s39Var);
        }
        m();
    }

    public void setRepeatToggleModes(int i) {
        this.O2 = i;
        p39 p39Var = this.E2;
        if (p39Var != null && ((aq0) p39Var).K(15)) {
            cu4 cu4Var = (cu4) this.E2;
            cu4Var.t1();
            int i2 = cu4Var.V1;
            if (i == 0 && i2 != 0) {
                ((cu4) this.E2).i1(0);
            } else if (i == 1 && i2 == 2) {
                ((cu4) this.E2).i1(1);
            } else if (i == 2 && i2 == 1) {
                ((cu4) this.E2).i1(2);
            }
        }
        this.a.h(this.R1, i != 0);
        t();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.h(this.N1, z);
        p();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.H2 = z;
        w();
    }

    public void setShowNextButton(boolean z) {
        this.a.h(this.L1, z);
        p();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.I2 = z;
        q();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.h(this.K1, z);
        p();
    }

    public void setShowRewindButton(boolean z) {
        this.a.h(this.O1, z);
        p();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.h(this.S1, z);
        v();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.h(this.U1, z);
    }

    public void setShowTimeoutMs(int i) {
        this.L2 = i;
        if (i()) {
            this.a.g();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.h(this.T1, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.N2 = mmc.g(i, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.M2 = z;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.T1;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            n(imageView, onClickListener != null);
        }
    }

    public final void t() {
        ImageView imageView;
        if (k() && this.G2 && (imageView = this.R1) != null) {
            if (this.O2 == 0) {
                n(imageView, false);
                return;
            }
            p39 p39Var = this.E2;
            String str = this.n2;
            Drawable drawable = this.k2;
            if (p39Var == null || !((aq0) p39Var).K(15)) {
                n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            n(imageView, true);
            cu4 cu4Var = (cu4) p39Var;
            cu4Var.t1();
            int i = cu4Var.V1;
            if (i == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (i == 1) {
                imageView.setImageDrawable(this.l2);
                imageView.setContentDescription(this.o2);
            } else {
                if (i != 2) {
                    return;
                }
                imageView.setImageDrawable(this.m2);
                imageView.setContentDescription(this.p2);
            }
        }
    }

    public final void u() {
        RecyclerView recyclerView = this.C1;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i = this.J1;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i * 2));
        PopupWindow popupWindow = this.I1;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i * 2), recyclerView.getMeasuredHeight()));
    }

    public final void v() {
        ImageView imageView;
        if (k() && this.G2 && (imageView = this.S1) != null) {
            p39 p39Var = this.E2;
            if (!this.a.b(imageView)) {
                n(imageView, false);
                return;
            }
            String str = this.v2;
            Drawable drawable = this.r2;
            if (p39Var == null || !((aq0) p39Var).K(14)) {
                n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            n(imageView, true);
            cu4 cu4Var = (cu4) p39Var;
            cu4Var.t1();
            if (cu4Var.W1) {
                drawable = this.q2;
            }
            imageView.setImageDrawable(drawable);
            cu4Var.t1();
            if (cu4Var.W1) {
                str = this.u2;
            }
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r4v18, types: [kc] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, z7c] */
    /* JADX WARN: Type inference failed for: r8v3, types: [b8c] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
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
    public final void w() {
        boolean z;
        long jI;
        int i;
        boolean z2;
        boolean[] zArr;
        boolean z3;
        p39 p39Var = this.E2;
        if (p39Var == null) {
            return;
        }
        boolean z4 = this.H2;
        a8c a8cVar = this.g2;
        boolean z5 = false;
        boolean z6 = true;
        this.J2 = z4 && b(p39Var, a8cVar);
        long j = 0;
        this.T2 = 0L;
        aq0 aq0Var = (aq0) p39Var;
        ?? L0 = aq0Var.K(17) ? ((cu4) p39Var).L0() : b8c.a;
        long j2 = -9223372036854775807L;
        if (L0.p()) {
            z = true;
            if (aq0Var.K(16)) {
                long jS = aq0Var.s();
                if (jS != -9223372036854775807L) {
                    jI = mmc.I(jS);
                } else {
                    jI = 0;
                }
            } else {
                jI = 0;
            }
            i = 0;
        } else {
            int iH0 = ((cu4) p39Var).H0();
            boolean z7 = this.J2;
            int i2 = z7 ? 0 : iH0;
            int iO = z7 ? L0.o() - 1 : iH0;
            i = 0;
            long j3 = 0;
            while (i2 <= iO) {
                long j4 = j;
                if (i2 == iH0) {
                    this.T2 = mmc.T(j3);
                }
                L0.n(i2, a8cVar);
                if (a8cVar.k == j2) {
                    crf.q(this.J2 ^ z6);
                    break;
                }
                int i3 = a8cVar.l;
                while (i3 <= a8cVar.m) {
                    ?? r7 = this.f2;
                    L0.f(i3, r7, z5);
                    r7.getClass();
                    long j5 = j2;
                    int i4 = kc.c.a;
                    for (?? r11 = z5; r11 < i4; r11++) {
                        r7.d(r11);
                        long j6 = r7.e;
                        if (j6 >= j4) {
                            long[] jArr = this.P2;
                            if (i == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.P2 = Arrays.copyOf(jArr, length);
                                this.Q2 = Arrays.copyOf(this.Q2, length);
                            }
                            this.P2[i] = mmc.T(j6 + j3);
                            boolean[] zArr2 = this.Q2;
                            ic icVarA = kc.c.a(r11);
                            int i5 = icVarA.a;
                            if (i5 == -1) {
                                zArr = zArr2;
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 < i5) {
                                        zArr = zArr2;
                                        int i7 = icVarA.d[i6];
                                        if (i7 != 0) {
                                            ic icVar = icVarA;
                                            z2 = true;
                                            if (i7 != 1) {
                                                i6++;
                                                zArr2 = zArr;
                                                icVarA = icVar;
                                            }
                                        }
                                        z3 = z2;
                                    } else {
                                        zArr = zArr2;
                                        z2 = true;
                                        z3 = false;
                                    }
                                    zArr[i] = z3 ^ z2;
                                    i++;
                                }
                            }
                            z2 = true;
                            z3 = z2;
                            zArr[i] = z3 ^ z2;
                            i++;
                        } else {
                            z2 = true;
                        }
                        z6 = z2;
                        iH0 = iH0;
                        j4 = 0;
                    }
                    i3++;
                    j2 = j5;
                    z5 = false;
                    j4 = 0;
                }
                j3 += a8cVar.k;
                i2++;
                z6 = z6;
                z5 = false;
                j = 0;
            }
            z = z6;
            jI = j3;
        }
        long jT = mmc.T(jI);
        TextView textView = this.a2;
        if (textView != null) {
            textView.setText(mmc.w(this.d2, this.e2, jT));
        }
        fw3 fw3Var = this.c2;
        if (fw3Var != null) {
            fw3Var.setDuration(jT);
            long[] jArr2 = this.R2;
            int length2 = jArr2.length;
            int i8 = i + length2;
            long[] jArr3 = this.P2;
            if (i8 > jArr3.length) {
                this.P2 = Arrays.copyOf(jArr3, i8);
                this.Q2 = Arrays.copyOf(this.Q2, i8);
            }
            System.arraycopy(jArr2, 0, this.P2, i, length2);
            System.arraycopy(this.S2, 0, this.Q2, i, length2);
            long[] jArr4 = this.P2;
            boolean[] zArr3 = this.Q2;
            if (i8 != 0 && (jArr4 == null || zArr3 == null)) {
                z = false;
            }
            crf.f(z);
            fw3Var.d2 = i8;
            fw3Var.e2 = jArr4;
            fw3Var.f2 = zArr3;
            fw3Var.e();
        }
        s();
    }

    public final void x() {
        r39 r39Var = this.F1;
        r39Var.getClass();
        List list = Collections.EMPTY_LIST;
        r39Var.c = list;
        r39 r39Var2 = this.G1;
        r39Var2.getClass();
        r39Var2.c = list;
        p39 p39Var = this.E2;
        ImageView imageView = this.U1;
        if (p39Var != null && ((aq0) p39Var).K(30) && ((aq0) this.E2).K(29)) {
            wbc wbcVarM0 = ((cu4) this.E2).M0();
            up9 up9VarE = e(wbcVarM0, 1);
            r39Var2.c = up9VarE;
            b49 b49Var = r39Var2.f;
            p39 p39Var2 = b49Var.E2;
            w39 w39Var = b49Var.D1;
            p39Var2.getClass();
            qbc qbcVarT0 = ((cu4) p39Var2).T0();
            if (up9VarE.isEmpty()) {
                w39Var.d[1] = b49Var.getResources().getString(R.string.exo_track_selection_none);
            } else if (r39Var2.k(qbcVarT0)) {
                for (int i = 0; i < up9VarE.d; i++) {
                    y39 y39Var = (y39) up9VarE.get(i);
                    if (y39Var.a.e[y39Var.b]) {
                        w39Var.d[1] = y39Var.c;
                        break;
                    }
                }
            } else {
                w39Var.d[1] = b49Var.getResources().getString(R.string.exo_track_selection_auto);
            }
            if (this.a.b(imageView)) {
                r39Var.l(e(wbcVarM0, 3));
            } else {
                f45 f45Var = b66.b;
                r39Var.l(up9.e);
            }
        }
        n(imageView, r39Var.a() > 0);
        w39 w39Var2 = this.D1;
        n(this.X1, w39Var2.k(1) || w39Var2.k(0));
    }

    public void setProgressUpdateListener(u39 u39Var) {
    }
}
