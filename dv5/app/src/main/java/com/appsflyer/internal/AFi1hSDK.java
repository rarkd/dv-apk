package com.appsflyer.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.appsflyer.AFLogger;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1hSDK implements AFi1fSDK {
    private static final BitSet values;
    private final SensorManager AFInAppEventParameterName;
    private final Object AFInAppEventType;
    final Handler AFKeystoreWrapper;
    private final Map<AFi1gSDK, Map<String, Object>> AFLogger;
    private final Runnable afInfoLog;
    private int d;
    private boolean e;
    private final Runnable force;
    private long i;
    private boolean registerClient;
    private final Map<AFi1gSDK, AFi1gSDK> unregisterClient;
    private final Runnable v;
    private final ExecutorService valueOf;
    private final Runnable w;

    static /* synthetic */ boolean force(AFi1hSDK aFi1hSDK) {
        aFi1hSDK.e = false;
        return false;
    }

    static {
        BitSet bitSet = new BitSet(6);
        values = bitSet;
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void registerClient() {
        synchronized (this.AFInAppEventType) {
            this.AFKeystoreWrapper.post(new AnonymousClass2());
        }
    }

    private AFi1hSDK(SensorManager sensorManager, Handler handler, ExecutorService executorService) {
        this.AFInAppEventType = new Object();
        BitSet bitSet = values;
        this.unregisterClient = new HashMap(bitSet.size());
        this.AFLogger = new ConcurrentHashMap(bitSet.size());
        this.d = 1;
        this.i = 0L;
        this.afInfoLog = new Runnable() { // from class: com.appsflyer.internal.AFi1hSDK.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFi1hSDK.this.AFInAppEventType) {
                    AFi1hSDK.this.values();
                    AFi1hSDK.this.AFKeystoreWrapper.postDelayed(AFi1hSDK.this.force, 100L);
                    AFi1hSDK.this.registerClient = true;
                }
            }
        };
        this.w = new Runnable() { // from class: com.appsflyer.internal.AFi1hSDK$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.registerClient();
            }
        };
        this.v = new Runnable() { // from class: com.appsflyer.internal.AFi1hSDK.5
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFi1hSDK.this.AFInAppEventType) {
                    if (AFi1hSDK.this.registerClient) {
                        AFi1hSDK.this.AFKeystoreWrapper.removeCallbacks(AFi1hSDK.this.afInfoLog);
                        AFi1hSDK.this.AFKeystoreWrapper.removeCallbacks(AFi1hSDK.this.w);
                        AFi1hSDK aFi1hSDK = AFi1hSDK.this;
                        aFi1hSDK.AFKeystoreWrapper.post(aFi1hSDK.new AnonymousClass2());
                        AFi1hSDK.this.registerClient = false;
                    }
                }
            }
        };
        this.force = new Runnable() { // from class: com.appsflyer.internal.AFi1hSDK.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFi1hSDK.this.AFInAppEventType) {
                    if (AFi1hSDK.this.d == 0) {
                        AFi1hSDK.this.d = 1;
                    }
                    AFi1hSDK.this.AFKeystoreWrapper.postDelayed(AFi1hSDK.this.w, ((long) AFi1hSDK.this.d) * 500);
                }
            }
        };
        this.AFInAppEventParameterName = sensorManager;
        this.AFKeystoreWrapper = handler;
        this.valueOf = executorService;
    }

    private static boolean valueOf(int i) {
        return i >= 0 && values.get(i);
    }

    @Override // com.appsflyer.internal.AFi1fSDK
    public final void valueOf() {
        this.AFKeystoreWrapper.post(this.v);
        this.AFKeystoreWrapper.post(this.afInfoLog);
    }

    @Override // com.appsflyer.internal.AFi1fSDK
    public final synchronized void AFInAppEventParameterName() {
        this.AFKeystoreWrapper.post(this.v);
    }

    final void values() {
        this.AFKeystoreWrapper.post(new Runnable() { // from class: com.appsflyer.internal.AFi1hSDK$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        try {
            for (Sensor sensor : this.AFInAppEventParameterName.getSensorList(-1)) {
                if (valueOf(sensor.getType())) {
                    AFi1gSDK aFi1gSDK = new AFi1gSDK(sensor, this.valueOf);
                    if (!this.unregisterClient.containsKey(aFi1gSDK)) {
                        this.unregisterClient.put(aFi1gSDK, aFi1gSDK);
                    }
                    this.AFInAppEventParameterName.registerListener(this.unregisterClient.get(aFi1gSDK), sensor, 0, this.AFKeystoreWrapper);
                }
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("registerListeners error", th);
        }
        this.e = true;
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFi1hSDK$2, reason: invalid class name */
    final class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!AFi1hSDK.this.unregisterClient.isEmpty()) {
                    for (AFi1gSDK aFi1gSDK : AFi1hSDK.this.unregisterClient.values()) {
                        AFi1hSDK.this.AFInAppEventParameterName.unregisterListener(aFi1gSDK);
                        aFi1gSDK.AFInAppEventType(AFi1hSDK.this.AFLogger, true);
                    }
                }
            } catch (Throwable th) {
                AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th);
            }
            AFi1hSDK.this.d = 0;
            AFi1hSDK.force(AFi1hSDK.this);
        }
    }

    private List<Map<String, Object>> d() {
        synchronized (this.AFInAppEventType) {
            Iterator<AFi1gSDK> it = this.unregisterClient.values().iterator();
            while (it.hasNext()) {
                it.next().AFInAppEventType(this.AFLogger, true);
            }
            Map<AFi1gSDK, Map<String, Object>> map = this.AFLogger;
            if (map != null && !map.isEmpty()) {
                return new CopyOnWriteArrayList(this.AFLogger.values());
            }
            return new CopyOnWriteArrayList(Collections.emptyList());
        }
    }

    private List<Map<String, Object>> unregisterClient() {
        synchronized (this.AFInAppEventType) {
            if (!this.unregisterClient.isEmpty() && this.e) {
                Iterator<AFi1gSDK> it = this.unregisterClient.values().iterator();
                while (it.hasNext()) {
                    it.next().AFInAppEventType(this.AFLogger, false);
                }
            }
            if (this.AFLogger.isEmpty()) {
                return new CopyOnWriteArrayList(Collections.emptyList());
            }
            return new CopyOnWriteArrayList(this.AFLogger.values());
        }
    }

    @Override // com.appsflyer.internal.AFi1fSDK
    public final Map<String, Object> AFKeystoreWrapper() throws ParseException {
        AFi1iSDK.AFa1ySDK aFa1ySDK;
        ArrayList arrayList;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> listD = d();
        if (!listD.isEmpty()) {
            new AFi1iSDK();
            HashMap map = new HashMap();
            Iterator<Map<String, Object>> it = listD.iterator();
            while (it.hasNext()) {
                Map<String, Object> next = it.next();
                HashMap map2 = new HashMap();
                boolean z = next.get("sVS") != null;
                boolean z2 = next.get("sVE") != null;
                if (z && z2) {
                    aFa1ySDK = AFi1iSDK.AFa1ySDK.ALL;
                } else if (z) {
                    aFa1ySDK = AFi1iSDK.AFa1ySDK.FIRST;
                } else {
                    aFa1ySDK = AFi1iSDK.AFa1ySDK.NONE;
                }
                if (aFa1ySDK != AFi1iSDK.AFa1ySDK.NONE) {
                    Integer num = (Integer) next.get("sT");
                    String str = (String) next.get("sN");
                    if (str != null) {
                        map2.put("n", str);
                    } else {
                        map2.put("n", "uk");
                    }
                    AFi1iSDK.AFa1vSDK aFa1vSDK = AFi1iSDK.AFa1vSDK.values()[num.intValue()];
                    ArrayList arrayList2 = new ArrayList(AFi1iSDK.AFInAppEventParameterName(next.get("sVS")));
                    if (aFa1ySDK == AFi1iSDK.AFa1ySDK.ALL) {
                        arrayList2.addAll(AFi1iSDK.AFInAppEventParameterName(next.get("sVE")));
                    }
                    if (aFa1vSDK == AFi1iSDK.AFa1vSDK.MAGNETOMETER) {
                        ArrayList arrayList3 = new ArrayList();
                        BigDecimal bigDecimal = (BigDecimal) arrayList2.get(0);
                        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(1)).doubleValue(), bigDecimal.doubleValue()) * 57.29577951308232d);
                        DecimalFormat decimalFormat = new DecimalFormat("##.#");
                        decimalFormat.setRoundingMode(RoundingMode.DOWN);
                        arrayList3.add(Double.valueOf(AFc1uSDK.values(decimalFormat.format(bigDecimalValueOf))));
                        BigDecimal bigDecimal2 = (BigDecimal) arrayList2.get(2);
                        DecimalFormat decimalFormat2 = new DecimalFormat("##.#");
                        decimalFormat2.setRoundingMode(RoundingMode.DOWN);
                        arrayList3.add(Double.valueOf(AFc1uSDK.values(decimalFormat2.format(bigDecimal2))));
                        ArrayList arrayList4 = new ArrayList();
                        if (arrayList2.size() > 5) {
                            BigDecimal bigDecimal3 = (BigDecimal) arrayList2.get(3);
                            BigDecimal bigDecimalSubtract = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(4)).doubleValue(), bigDecimal3.doubleValue()) * 57.29577951308232d).subtract(bigDecimalValueOf);
                            DecimalFormat decimalFormat3 = new DecimalFormat("##.#");
                            decimalFormat3.setRoundingMode(RoundingMode.DOWN);
                            arrayList4.add(Double.valueOf(AFc1uSDK.values(decimalFormat3.format(bigDecimalSubtract))));
                            BigDecimal bigDecimalSubtract2 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                            DecimalFormat decimalFormat4 = new DecimalFormat("##.#");
                            decimalFormat4.setRoundingMode(RoundingMode.DOWN);
                            arrayList4.add(Double.valueOf(AFc1uSDK.values(decimalFormat4.format(bigDecimalSubtract2))));
                        }
                        arrayList = new ArrayList();
                        arrayList.add(arrayList3);
                        arrayList.add(arrayList4);
                    } else {
                        concurrentHashMap = concurrentHashMap;
                        it = it;
                        ArrayList arrayList5 = new ArrayList();
                        if (arrayList2.size() > 5) {
                            BigDecimal bigDecimalSubtract3 = ((BigDecimal) arrayList2.get(3)).subtract((BigDecimal) arrayList2.get(0));
                            DecimalFormat decimalFormat5 = new DecimalFormat("##.#");
                            decimalFormat5.setRoundingMode(RoundingMode.DOWN);
                            arrayList5.add(Double.valueOf(AFc1uSDK.values(decimalFormat5.format(bigDecimalSubtract3))));
                            BigDecimal bigDecimalSubtract4 = ((BigDecimal) arrayList2.get(4)).subtract((BigDecimal) arrayList2.get(1));
                            DecimalFormat decimalFormat6 = new DecimalFormat("##.#");
                            decimalFormat6.setRoundingMode(RoundingMode.DOWN);
                            arrayList5.add(Double.valueOf(AFc1uSDK.values(decimalFormat6.format(bigDecimalSubtract4))));
                            BigDecimal bigDecimalSubtract5 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                            DecimalFormat decimalFormat7 = new DecimalFormat("##.#");
                            decimalFormat7.setRoundingMode(RoundingMode.DOWN);
                            arrayList5.add(Double.valueOf(AFc1uSDK.values(decimalFormat7.format(bigDecimalSubtract5))));
                        }
                        ArrayList arrayList6 = new ArrayList();
                        BigDecimal bigDecimal4 = (BigDecimal) arrayList2.get(0);
                        DecimalFormat decimalFormat8 = new DecimalFormat("##.#");
                        decimalFormat8.setRoundingMode(RoundingMode.DOWN);
                        arrayList6.add(Double.valueOf(AFc1uSDK.values(decimalFormat8.format(bigDecimal4))));
                        BigDecimal bigDecimal5 = (BigDecimal) arrayList2.get(1);
                        DecimalFormat decimalFormat9 = new DecimalFormat("##.#");
                        decimalFormat9.setRoundingMode(RoundingMode.DOWN);
                        arrayList6.add(Double.valueOf(AFc1uSDK.values(decimalFormat9.format(bigDecimal5))));
                        BigDecimal bigDecimal6 = (BigDecimal) arrayList2.get(2);
                        DecimalFormat decimalFormat10 = new DecimalFormat("##.#");
                        decimalFormat10.setRoundingMode(RoundingMode.DOWN);
                        arrayList6.add(Double.valueOf(AFc1uSDK.values(decimalFormat10.format(bigDecimal6))));
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(arrayList6);
                        arrayList7.add(arrayList5);
                        arrayList = arrayList7;
                    }
                    map2.put("v", arrayList);
                    map.put(AFi1iSDK.AFa1tSDK.values()[num.intValue()].values, map2);
                    if (aFa1ySDK == AFi1iSDK.AFa1ySDK.FIRST) {
                        map.put("er", "no_svs");
                    }
                    concurrentHashMap = concurrentHashMap;
                    it = it;
                } else {
                    map = new HashMap();
                    map.put("er", "na");
                    break;
                }
            }
            concurrentHashMap.put("sensors", map);
        } else {
            concurrentHashMap.put("sensors", "na");
        }
        return concurrentHashMap;
    }

    @Override // com.appsflyer.internal.AFi1fSDK
    public final Map<String, Object> AFInAppEventType() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> listUnregisterClient = unregisterClient();
        if (!listUnregisterClient.isEmpty()) {
            concurrentHashMap.put("sensors", listUnregisterClient);
        } else {
            List<Map<String, Object>> listD = d();
            if (!listD.isEmpty()) {
                concurrentHashMap.put("sensors", listD);
            }
        }
        return concurrentHashMap;
    }

    public AFi1hSDK(Context context, ExecutorService executorService) {
        SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        HandlerThread handlerThread = new HandlerThread("internal");
        handlerThread.start();
        this(sensorManager, new Handler(handlerThread.getLooper()), executorService);
    }
}
