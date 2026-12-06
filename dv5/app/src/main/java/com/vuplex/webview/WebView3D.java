package com.vuplex.webview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes.dex */
public class WebView3D extends WebView implements ImageReader.OnImageAvailableListener, SurfaceTexture.OnFrameAvailableListener {
    private boolean Y;
    private ReentrantReadWriteLock Z;
    private boolean a0;
    private AtomicInteger b0;
    private SurfaceTexture c0;
    private AtomicBoolean d0;
    private Surface e0;
    private ReentrantReadWriteLock f0;
    private boolean g0;
    private ImageReader h0;

    private native long createVulkanImage(Object obj);

    @Override // com.vuplex.webview.WebView
    protected boolean l() {
        return false;
    }

    @Override // com.vuplex.webview.WebView
    protected boolean m() {
        return false;
    }

    @Override // com.vuplex.webview.WebView
    protected boolean o() {
        return false;
    }

    @Override // com.vuplex.webview.WebView
    protected boolean p() {
        return true;
    }

    @Override // com.vuplex.webview.WebView
    protected boolean q() {
        return true;
    }

    @Override // com.vuplex.webview.WebView
    public void setScrollbarsEnabled(boolean z) {
    }

    @Override // com.vuplex.webview.WebView
    public void setVisible(boolean z) {
    }

    public WebView3D(String str, int i, int i2, int i3, boolean z, boolean z2, StringAndObjectCallback stringAndObjectCallback, Message message) {
        super(str, 0, 0, i2, i3, stringAndObjectCallback, message);
        this.Z = new ReentrantReadWriteLock();
        this.b0 = new AtomicInteger(0);
        this.d0 = new AtomicBoolean(true);
        this.f0 = new ReentrantReadWriteLock();
        this.a0 = z;
        this.g0 = z2;
        if (z2) {
            c(i2, i3);
        } else {
            a(i, i2, i3);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        try {
            this.b0.incrementAndGet();
            if (this.a0) {
                return;
            }
            R();
        } catch (Exception e) {
            Log.e(WebView.TAG, "An unexpected exception occurred in onFrameAvailable", e);
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        long jCreateVulkanImage = createVulkanImage(imageAcquireNextImage.getHardwareBuffer());
        imageAcquireNextImage.close();
        b("HandleTextureChanged", UByte$$ExternalSyntheticBackport0.m(jCreateVulkanImage, 10));
    }

    @Override // com.vuplex.webview.WebView
    public void pause() {
        this.d0.set(false);
        super.pause();
    }

    public static void pauseAll() {
        WebView.pauseAll();
    }

    public void render() {
        if (this.a0) {
            R();
        }
    }

    @Override // com.vuplex.webview.WebView
    public void resize(int i, int i2) {
        if (this.g0) {
            c(i, i2);
        } else {
            synchronized (this.c0) {
                this.c0.setDefaultBufferSize(i, i2);
            }
        }
        super.resize(i, i2);
    }

    @Override // com.vuplex.webview.WebView
    public void resume() {
        this.d0.set(true);
        super.resume();
    }

    public static void resumeAll() {
        WebView.resumeAll();
    }

    @Override // com.vuplex.webview.WebView
    public void setRenderingEnabled(boolean z) {
        android.webkit.WebView webView;
        this.d0.set(z);
        if (!z || (webView = this.F) == null) {
            return;
        }
        ((a) webView).a();
    }

    public void setSurface(Surface surface) {
        this.f0.writeLock().lock();
        this.e0 = surface;
        this.f0.writeLock().unlock();
    }

    private void R() {
        if (this.c0 == null || !this.d0.get()) {
            return;
        }
        int andSet = this.b0.getAndSet(0);
        if (andSet <= 0) {
            return;
        }
        synchronized (this.c0) {
            for (int i = 0; i < andSet; i++) {
                this.c0.updateTexImage();
            }
        }
    }

    @Override // com.vuplex.webview.WebView
    protected android.webkit.WebView a() {
        a aVar = new a(WebView.f());
        aVar.setInitialScale(100);
        aVar.setScrollBarSize(0);
        aVar.setVerticalScrollBarEnabled(false);
        aVar.setHorizontalScrollBarEnabled(false);
        aVar.setFilterTouchesWhenObscured(true);
        aVar.setHapticFeedbackEnabled(false);
        if (Build.VERSION.SDK_INT >= 26) {
            aVar.setImportantForAutofill(8);
        }
        return aVar;
    }

    @Override // com.vuplex.webview.WebView
    protected void a(Canvas canvas) {
        ((a) this.F).a(canvas);
    }

    private void a(int i, int i2, int i3) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(i);
        this.c0 = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.c0.setDefaultBufferSize(i2, i3);
        this.f0.writeLock().lock();
        this.e0 = new Surface(this.c0);
        this.f0.writeLock().unlock();
    }

    private void c(int i, int i2) {
        ImageReader imageReader = this.h0;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.h0.close();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.h0 = ImageReader.newInstance(i, i2, 34, 1, 256L);
        } else {
            this.h0 = ImageReader.newInstance(i, i2, 34, 1);
        }
        this.h0.setOnImageAvailableListener(this, null);
        this.e0 = this.h0.getSurface();
    }

    @Override // com.vuplex.webview.WebView
    protected boolean n() {
        return WebView.U != WebView.j.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class a extends android.webkit.WebView {
        @Override // android.view.ViewGroup, android.view.View
        public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
            return null;
        }

        @Override // android.view.View
        public ActionMode startActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // android.view.View
        public ActionMode startActionMode(ActionMode.Callback callback, int i) {
            return null;
        }

        public a(Context context) {
            super(context);
        }

        public void a(Canvas canvas) {
            super.onDraw(canvas);
        }

        public void a() {
            WebView3D.this.Z.readLock().lock();
            boolean z = WebView3D.this.Y;
            WebView3D.this.Z.readLock().unlock();
            if (z) {
                return;
            }
            WebView.a(new Runnable() { // from class: com.vuplex.webview.WebView3D$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            WebView3D.this.Z.writeLock().lock();
            WebView3D.this.Y = true;
            WebView3D.this.Z.writeLock().unlock();
            try {
                onDraw(null);
            } catch (Exception unused) {
            }
            WebView3D.this.Z.writeLock().lock();
            WebView3D.this.Y = false;
            WebView3D.this.Z.writeLock().unlock();
        }

        @Override // android.webkit.WebView, android.view.View
        protected void onDraw(Canvas canvas) {
            WebView3D.this.f0.readLock().lock();
            Surface surface = WebView3D.this.e0;
            WebView3D.this.f0.readLock().unlock();
            if (surface == null || !WebView3D.this.d0.get()) {
                return;
            }
            try {
                Canvas canvasLockHardwareCanvas = Build.VERSION.SDK_INT >= 23 ? surface.lockHardwareCanvas() : surface.lockCanvas(null);
                canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvasLockHardwareCanvas.translate(-getScrollX(), -getScrollY());
                super.onDraw(canvasLockHardwareCanvas);
                surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
            } catch (Exception unused) {
            }
        }

        @Override // android.view.View
        public boolean onFilterTouchEventForSecurity(MotionEvent motionEvent) {
            if (motionEvent.getPointerId(0) == 1776) {
                return super.onFilterTouchEventForSecurity(motionEvent);
            }
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            if (motionEvent.getPointerId(0) == 1776) {
                return super.onHoverEvent(motionEvent);
            }
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getPointerId(0) == 1776) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            if (motionEvent.getPointerId(0) == 1776) {
                return super.onGenericMotionEvent(motionEvent);
            }
            return false;
        }
    }
}
