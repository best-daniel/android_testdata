package defpackage;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cg8 {
    public static void a(Notification.ProgressStyle progressStyle, int i) {
        progressStyle.setProgress(i);
    }

    public static void b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    public static void c(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setProgressIndeterminate(z);
    }

    public static void d(Notification.ProgressStyle progressStyle, List<dg8> list) {
        for (dg8 dg8Var : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(dg8Var.a).setColor(dg8Var.b).setId(0));
        }
    }

    public static void e(Notification.ProgressStyle progressStyle, List<eg8> list) {
        for (eg8 eg8Var : list) {
            eg8Var.getClass();
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(1000).setColor(eg8Var.a).setId(0));
        }
    }

    public static void f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    public static void g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    public static void h(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setStyledByProgress(z);
    }
}
