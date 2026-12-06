package p019t;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p012m.p;
import p016q.a;
import p020u.InterfaceC0445d;

/* JADX INFO: loaded from: classes.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0445d f3940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f3941c;

    public d(Context context, InterfaceC0445d interfaceC0445d, f fVar) {
        this.f3939a = context;
        this.f3940b = interfaceC0445d;
        this.f3941c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i2, int i3) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i4 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i2) {
                return i4 >= i3;
            }
        }
        return false;
    }

    @Override // p019t.x
    public void a(p pVar, int i2) {
        b(pVar, i2, false);
    }

    @Override // p019t.x
    public void b(p pVar, int i2, boolean z2) {
        ComponentName componentName = new ComponentName(this.f3939a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f3939a.getSystemService("jobscheduler");
        int iC = c(pVar);
        if (!z2 && d(jobScheduler, iC, i2)) {
            a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jK = this.f3940b.k(pVar);
        JobInfo.Builder builderC = this.f3941c.c(new JobInfo.Builder(iC, componentName), pVar.d(), jK, i2);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i2);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", p023x.a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(iC), Long.valueOf(this.f3941c.g(pVar.d(), jK, i2)), Long.valueOf(jK), Integer.valueOf(i2));
        jobScheduler.schedule(builderC.build());
    }

    int c(p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f3939a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(p023x.a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
