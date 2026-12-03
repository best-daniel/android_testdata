package com.pickle.client.platform.widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import defpackage.cqd;
import defpackage.vo5;
import defpackage.wi2;
import defpackage.xx1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class HomeScreenWidgetProvider extends AppWidgetProvider {
    public static volatile wi2 a;

    public vo5 a() {
        return vo5.CELLS_2X2;
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        context.getClass();
        appWidgetManager.getClass();
        bundle.getClass();
        if (a().d == null || Build.VERSION.SDK_INT >= 31) {
            return;
        }
        appWidgetManager.updateAppWidget(i, cqd.f(context, a(), cqd.b(context), bundle));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        context.getClass();
        wi2 wi2Var = a;
        if (wi2Var != null) {
            wi2Var.invoke();
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        context.getClass();
        wi2 wi2Var = a;
        if (wi2Var != null) {
            wi2Var.invoke();
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        xx1 xx1VarB = cqd.b(context);
        for (int i : iArr) {
            vo5 vo5VarA = a();
            Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
            appWidgetOptions.getClass();
            appWidgetManager.updateAppWidget(i, cqd.f(context, vo5VarA, xx1VarB, appWidgetOptions));
        }
    }
}
