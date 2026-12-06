package org.cocos2dx.lib;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxAccelerometer implements SensorEventListener {
    private static final String TAG = "Cocos2dxAccelerometer";
    private final Sensor mAcceleration;
    private final Sensor mAccelerationIncludingGravity;
    private final Context mContext;
    private final Sensor mGyroscope;
    private final SensorManager mSensorManager;
    private int mSamplingPeriodUs = 1;
    private b mDeviceMotionEvent = new b();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3281a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3282b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3283c = 0.0f;

        a() {
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f3285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f3286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f3287c;

        b() {
            this.f3285a = Cocos2dxAccelerometer.this.new a();
            this.f3286b = Cocos2dxAccelerometer.this.new a();
            this.f3287c = Cocos2dxAccelerometer.this.new c();
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3289a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3290b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3291c = 0.0f;

        c() {
        }
    }

    public Cocos2dxAccelerometer(Context context) {
        this.mContext = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.mSensorManager = sensorManager;
        this.mAcceleration = sensorManager.getDefaultSensor(1);
        this.mAccelerationIncludingGravity = sensorManager.getDefaultSensor(10);
        this.mGyroscope = sensorManager.getDefaultSensor(4);
    }

    public static native void onSensorChanged(float f2, float f3, float f4, long j2);

    public void disable() {
        this.mSensorManager.unregisterListener(this);
    }

    public void enable() {
        this.mSensorManager.registerListener(this, this.mAcceleration, this.mSamplingPeriodUs);
        this.mSensorManager.registerListener(this, this.mAccelerationIncludingGravity, this.mSamplingPeriodUs);
        this.mSensorManager.registerListener(this, this.mGyroscope, this.mSamplingPeriodUs);
    }

    public b getDeviceMotionEvent() {
        return this.mDeviceMotionEvent;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            a aVar = this.mDeviceMotionEvent.f3286b;
            float[] fArr = sensorEvent.values;
            aVar.f3281a = fArr[0];
            aVar.f3282b = fArr[1];
            aVar.f3283c = fArr[2];
            return;
        }
        if (type == 10) {
            a aVar2 = this.mDeviceMotionEvent.f3285a;
            float[] fArr2 = sensorEvent.values;
            aVar2.f3281a = fArr2[0];
            aVar2.f3282b = fArr2[1];
            aVar2.f3283c = fArr2[2];
            return;
        }
        if (type == 4) {
            this.mDeviceMotionEvent.f3287c.f3289a = (float) Math.toDegrees(sensorEvent.values[0]);
            this.mDeviceMotionEvent.f3287c.f3290b = (float) Math.toDegrees(sensorEvent.values[1]);
            this.mDeviceMotionEvent.f3287c.f3291c = (float) Math.toDegrees(sensorEvent.values[2]);
        }
    }

    public void setInterval(float f2) {
        this.mSamplingPeriodUs = (int) (f2 * 1000000.0f);
        disable();
        enable();
    }
}
