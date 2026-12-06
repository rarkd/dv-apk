package p002c;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class B implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Notification.Builder f662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i.e f663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteViews f664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f666e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f667f = new Bundle();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RemoteViews f669h;

    B(i.e eVar) {
        this.f663b = eVar;
        if (Build.VERSION.SDK_INT >= 26) {
            o.a();
            this.f662a = n.a(eVar.f703a, eVar.f695I);
        } else {
            this.f662a = new Notification.Builder(eVar.f703a);
        }
        Notification notification = eVar.f701O;
        this.f662a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f710h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f706d).setContentText(eVar.f707e).setContentInfo(eVar.f712j).setContentIntent(eVar.f708f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f709g, (notification.flags & 128) != 0).setLargeIcon(eVar.f711i).setNumber(eVar.f713k).setProgress(eVar.f720r, eVar.f721s, eVar.f722t);
        this.f662a.setSubText(eVar.f718p).setUsesChronometer(eVar.f716n).setPriority(eVar.f714l);
        Iterator it = eVar.f704b.iterator();
        while (it.hasNext()) {
            b((i.a) it.next());
        }
        Bundle bundle = eVar.f688B;
        if (bundle != null) {
            this.f667f.putAll(bundle);
        }
        this.f664c = eVar.f692F;
        this.f665d = eVar.f693G;
        this.f662a.setShowWhen(eVar.f715m);
        this.f662a.setLocalOnly(eVar.f726x).setGroup(eVar.f723u).setGroupSummary(eVar.f724v).setSortKey(eVar.f725w);
        this.f668g = eVar.f699M;
        this.f662a.setCategory(eVar.f687A).setColor(eVar.f689C).setVisibility(eVar.f690D).setPublicVersion(eVar.f691E).setSound(notification.sound, notification.audioAttributes);
        Iterator it2 = eVar.f702P.iterator();
        while (it2.hasNext()) {
            this.f662a.addPerson((String) it2.next());
        }
        this.f669h = eVar.f694H;
        if (eVar.f705c.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle();
            for (int i2 = 0; i2 < eVar.f705c.size(); i2++) {
                bundle3.putBundle(Integer.toString(i2), C.a((i.a) eVar.f705c.get(i2)));
            }
            bundle2.putBundle("invisible_actions", bundle3);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f667f.putBundle("android.car.EXTENSIONS", bundle2);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            this.f662a.setExtras(eVar.f688B).setRemoteInputHistory(eVar.f719q);
            RemoteViews remoteViews = eVar.f692F;
            if (remoteViews != null) {
                this.f662a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.f693G;
            if (remoteViews2 != null) {
                this.f662a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.f694H;
            if (remoteViews3 != null) {
                this.f662a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i3 >= 26) {
            this.f662a.setBadgeIconType(eVar.f696J).setShortcutId(eVar.f697K).setTimeoutAfter(eVar.f698L).setGroupAlertBehavior(eVar.f699M);
            if (eVar.f728z) {
                this.f662a.setColorized(eVar.f727y);
            }
            if (!TextUtils.isEmpty(eVar.f695I)) {
                this.f662a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i3 >= 29) {
            this.f662a.setAllowSystemGeneratedContextualActions(eVar.f700N);
            this.f662a.setBubbleMetadata(i.d.a(null));
        }
    }

    private void b(i.a aVar) {
        Notification.Action.Builder builder;
        if (Build.VERSION.SDK_INT >= 23) {
            IconCompat iconCompatE = aVar.e();
            m.a();
            builder = l.a(iconCompatE == null ? null : iconCompatE.k(), aVar.i(), aVar.a());
        } else {
            builder = new Notification.Action.Builder(aVar.d(), aVar.i(), aVar.a());
        }
        if (aVar.f() != null) {
            for (RemoteInput remoteInput : D.b(aVar.f())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.g());
        if (i2 >= 28) {
            builder.setSemanticAction(aVar.g());
        }
        if (i2 >= 29) {
            builder.setContextual(aVar.j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.h());
        builder.addExtras(bundle);
        this.f662a.addAction(builder.build());
    }

    private void e(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // p002c.h
    public Notification.Builder a() {
        return this.f662a;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsE;
        RemoteViews remoteViewsC;
        i.f fVar = this.f663b.f717o;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsD = fVar != null ? fVar.d(this) : null;
        Notification notificationD = d();
        if (remoteViewsD != null) {
            notificationD.contentView = remoteViewsD;
        } else {
            RemoteViews remoteViews = this.f663b.f692F;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (fVar != null && (remoteViewsC = fVar.c(this)) != null) {
            notificationD.bigContentView = remoteViewsC;
        }
        if (fVar != null && (remoteViewsE = this.f663b.f717o.e(this)) != null) {
            notificationD.headsUpContentView = remoteViewsE;
        }
        if (fVar != null && (bundleA = i.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            return this.f662a.build();
        }
        if (i2 >= 24) {
            Notification notificationBuild = this.f662a.build();
            if (this.f668g != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f668g == 2) {
                    e(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f668g == 1) {
                    e(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f662a.setExtras(this.f667f);
        Notification notificationBuild2 = this.f662a.build();
        RemoteViews remoteViews = this.f664c;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f665d;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f669h;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f668g != 0) {
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.f668g == 2) {
                e(notificationBuild2);
            }
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.f668g == 1) {
                e(notificationBuild2);
            }
        }
        return notificationBuild2;
    }
}
