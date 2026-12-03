package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.aj0;
import defpackage.b20;
import defpackage.ea9;
import defpackage.fk0;
import defpackage.pjc;
import defpackage.uv3;
import defpackage.wdc;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        wdc.b(getApplicationContext());
        b20 b20VarA = fk0.a();
        b20VarA.V(string);
        b20VarA.c = ea9.b(i);
        if (string2 != null) {
            b20VarA.b = Base64.decode(string2, 0);
        }
        aj0 aj0Var = wdc.a().d;
        ((Executor) aj0Var.f).execute(new pjc(aj0Var, b20VarA.p(), i2, new uv3(26, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
