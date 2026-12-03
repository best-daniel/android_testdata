package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cac {
    public final Context a;
    public final zh1 b;
    public final yaa c;
    public final ScheduledThreadPoolExecutor e;
    public final aac g;
    public final q40 d = new q40(0);
    public boolean f = false;

    public cac(zh1 zh1Var, aac aacVar, yaa yaaVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = zh1Var;
        this.g = aacVar;
        this.c = yaaVar;
        this.a = context;
        this.e = scheduledThreadPoolExecutor;
    }

    public final synchronized void a(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d8 A[Catch: IOException -> 0x008a, TryCatch #1 {IOException -> 0x008a, blocks: (B:15:0x002d, B:32:0x00d8, B:34:0x00e0, B:20:0x003f, B:22:0x0047, B:24:0x0077, B:27:0x008d, B:29:0x0095, B:31:0x00c5), top: B:84:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0 A[Catch: IOException -> 0x008a, TRY_LEAVE, TryCatch #1 {IOException -> 0x008a, blocks: (B:15:0x002d, B:32:0x00d8, B:34:0x00e0, B:20:0x003f, B:22:0x0047, B:24:0x0077, B:27:0x008d, B:29:0x0095, B:31:0x00c5), top: B:84:0x002d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00e0, please report this as an issue */
    public final boolean b() throws IOException {
        z9c z9cVarA;
        while (true) {
            synchronized (this) {
                try {
                    z9cVarA = this.g.a();
                    if (z9cVarA == null) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            yaa yaaVar = this.c;
            try {
                String str = z9cVarA.b;
                String str2 = z9cVarA.a;
                int iHashCode = str.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str.equals("U")) {
                        q05 q05Var = (q05) ((r05) yaaVar.b);
                        String str3 = ((xi0) yaa.h(q05Var.d())).a;
                        ((FirebaseMessaging) yaaVar.d).a();
                        yaaVar.A(str2, str3, (String) yaa.h(q05Var.c()), "unsubscribe");
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + z9cVarA + ".");
                    }
                } else if (str.equals("S")) {
                    q05 q05Var2 = (q05) ((r05) yaaVar.b);
                    String str4 = ((xi0) yaa.h(q05Var2.d())).a;
                    ((FirebaseMessaging) yaaVar.d).a();
                    yaaVar.A(str2, str4, (String) yaa.h(q05Var2.c()), "subscribe");
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Unknown topic operation" + z9cVarA + ".");
                }
                aac aacVar = this.g;
                synchronized (aacVar) {
                    try {
                        yaa yaaVar2 = aacVar.a;
                        String str5 = z9cVarA.c;
                        synchronized (((ArrayDeque) yaaVar2.c)) {
                            try {
                                if (((ArrayDeque) yaaVar2.c).remove(str5)) {
                                    ((ScheduledThreadPoolExecutor) yaaVar2.d).execute(new q39(yaaVar2, 9));
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                synchronized (this.d) {
                    try {
                        String str6 = z9cVarA.c;
                        if (this.d.containsKey(str6)) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.d.get(str6);
                            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                            if (taskCompletionSource != null) {
                                taskCompletionSource.setResult(null);
                            }
                            if (arrayDeque.isEmpty()) {
                                this.d.remove(str6);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (IOException e) {
                if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage())) {
                    if (e.getMessage() != null) {
                        throw e;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                    return false;
                }
                Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void c(long j) {
        this.e.schedule(new eac(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        a(true);
    }
}
