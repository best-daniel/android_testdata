package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.pickle.client.R;
import defpackage.bx7;
import defpackage.hj9;
import defpackage.rv7;
import defpackage.yaa;
import defpackage.zv7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements bx7, AbsListView.SelectionBoundsAdjuster {
    public final Drawable A1;
    public final int B1;
    public final Context C1;
    public boolean D1;
    public final Drawable E1;
    public final boolean F1;
    public LayoutInflater G1;
    public boolean H1;
    public zv7 a;
    public ImageView b;
    public RadioButton c;
    public TextView d;
    public CheckBox e;
    public TextView f;
    public ImageView g;
    public ImageView y1;
    public LinearLayout z1;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        yaa yaaVarY = yaa.y(getContext(), attributeSet, hj9.r, R.attr.listMenuViewStyle);
        this.A1 = yaaVarY.o(5);
        TypedArray typedArray = (TypedArray) yaaVarY.c;
        this.B1 = typedArray.getResourceId(1, -1);
        this.D1 = typedArray.getBoolean(7, false);
        this.C1 = context;
        this.E1 = yaaVarY.o(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.F1 = typedArrayObtainStyledAttributes.hasValue(0);
        yaaVarY.C();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.G1;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.G1 = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // defpackage.bx7
    public final void a(zv7 zv7Var) {
        boolean z;
        int i;
        String string;
        this.a = zv7Var;
        boolean zIsVisible = zv7Var.isVisible();
        rv7 rv7Var = zv7Var.B1;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(zv7Var.e);
        setCheckable(zv7Var.isCheckable());
        if (rv7Var.o()) {
            if ((rv7Var.n() ? zv7Var.Z : zv7Var.X) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        rv7Var.n();
        if (z) {
            zv7 zv7Var2 = this.a;
            rv7 rv7Var2 = zv7Var2.B1;
            if (rv7Var2.o()) {
                i = (rv7Var2.n() ? zv7Var2.Z : zv7Var2.X) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.f;
            zv7 zv7Var3 = this.a;
            rv7 rv7Var3 = zv7Var3.B1;
            Context context = rv7Var3.a;
            char c = rv7Var3.n() ? zv7Var3.Z : zv7Var3.X;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = rv7Var3.n() ? zv7Var3.y1 : zv7Var3.Y;
                zv7.b(i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                zv7.b(i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                zv7.b(i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                zv7.b(i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                zv7.b(i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                zv7.b(i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f.getVisibility() != i) {
            this.f.setVisibility(i);
        }
        setIcon(zv7Var.getIcon());
        setEnabled(zv7Var.isEnabled());
        setSubMenuArrowVisible(zv7Var.hasSubMenu());
        setContentDescription(zv7Var.E1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.y1;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.y1.getLayoutParams();
        rect.top = this.y1.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.bx7
    public zv7 getItemData() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.A1);
        TextView textView = (TextView) findViewById(R.id.title);
        this.d = textView;
        int i = this.B1;
        if (i != -1) {
            textView.setTextAppearance(this.C1, i);
        }
        this.f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.E1);
        }
        this.y1 = (ImageView) findViewById(R.id.group_divider);
        this.z1 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.b != null && this.D1) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.c == null && this.e == null) {
            return;
        }
        if ((this.a.L1 & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.z1;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
            compoundButton2 = this.e;
            compoundButton3 = compoundButton2;
        } else {
            if (this.e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = checkBox;
                LinearLayout linearLayout2 = this.z1;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.e;
            compoundButton2 = this.c;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.c;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.a.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.a.L1 & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.z1;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
        } else {
            if (this.e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = checkBox;
                LinearLayout linearLayout2 = this.z1;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.H1 = z;
        this.D1 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.y1;
        if (imageView != null) {
            imageView.setVisibility((this.F1 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        rv7 rv7Var = this.a.B1;
        boolean z = this.H1;
        if (z || this.D1) {
            ImageView imageView = this.b;
            if (imageView == null && drawable == null && !this.D1) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.b = imageView2;
                LinearLayout linearLayout = this.z1;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.D1) {
                this.b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.b;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.b.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.d;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        }
    }
}
