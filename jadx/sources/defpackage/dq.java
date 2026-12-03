package defpackage;

import android.R;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dq {
    public final eq a;
    public final bq b;
    public final bq c;
    public final View d;

    public dq(eq eqVar, bq bqVar, bq bqVar2, View view) {
        this.a = eqVar;
        this.b = bqVar;
        this.c = bqVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        int i2;
        q1c q1cVar = (q1c) this.b.invoke();
        final int i3 = 0;
        if (rg6.d(q1cVar, null)) {
            return false;
        }
        menu.clear();
        List list = q1cVar.a;
        int size = list.size();
        final int i4 = 1;
        int i5 = 0;
        int i6 = 1;
        int i7 = 1;
        while (i5 < size) {
            p1c p1cVar = (p1c) list.get(i5);
            int i8 = 2;
            if (p1cVar instanceof x1c) {
                i = i6 + 1;
                Object obj = p1cVar.a;
                if (rg6.d(obj, pnf.a)) {
                    i2 = R.id.cut;
                } else if (rg6.d(obj, pnf.b)) {
                    i2 = R.id.copy;
                } else if (rg6.d(obj, pnf.c)) {
                    i2 = R.id.paste;
                } else if (rg6.d(obj, pnf.d)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = rg6.d(obj, pnf.e) ? R.id.autofill : i6;
                }
                final x1c x1cVar = (x1c) p1cVar;
                MenuItem menuItemAdd = menu.add(i7, i2, i6, x1cVar.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: cq
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                        int i9 = i3;
                        Object obj2 = this;
                        Object obj3 = x1cVar;
                        switch (i9) {
                            case 0:
                                ((x1c) obj3).d.invoke(((dq) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                                if (Build.VERSION.SDK_INT < 34) {
                                    activity.send();
                                } else {
                                    try {
                                        activity.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                                    } catch (PendingIntent.CanceledException e) {
                                        Log.e("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                                    }
                                }
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (p1cVar instanceof d2c) {
                    i = i6 + 1;
                    final Context context = this.d.getContext();
                    d2c d2cVar = (d2c) p1cVar;
                    final TextClassification textClassification = d2cVar.b;
                    int i9 = d2cVar.c;
                    if (i9 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i6, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(textClassification.getIcon());
                        menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: cq
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                int i10 = i4;
                                Object obj2 = textClassification;
                                Object obj3 = context;
                                switch (i10) {
                                    case 0:
                                        ((x1c) obj3).d.invoke(((dq) obj2).a);
                                        break;
                                    default:
                                        Context context2 = (Context) obj3;
                                        TextClassification textClassification2 = (TextClassification) obj2;
                                        String text = textClassification2.getText();
                                        PendingIntent activity = PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592);
                                        if (Build.VERSION.SDK_INT < 34) {
                                            activity.send();
                                        } else {
                                            try {
                                                activity.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                                            } catch (PendingIntent.CanceledException e) {
                                                Log.e("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                                            }
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                    } else {
                        int i10 = i9 == 0 ? 1 : i3;
                        RemoteAction remoteAction = textClassification.getActions().get(i9);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, i10 != 0 ? 16908353 : i3, i6, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(i10 != 0 ? 2 : 0);
                        if (i10 != 0 || remoteAction.shouldShowIcon()) {
                            menuItemAdd3.setIcon(remoteAction.getIcon().loadDrawable(context));
                        }
                        menuItemAdd3.setOnMenuItemClickListener(new wk8(remoteAction, i8));
                    }
                } else if (p1cVar instanceof b2c) {
                    i7++;
                }
                i5++;
                i3 = 0;
            }
            i6 = i;
            i5++;
            i3 = 0;
        }
        return true;
    }
}
