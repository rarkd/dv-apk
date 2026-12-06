package org.cocos2dx.lib;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxVideoHelper {
    static final int KeyEventBack = 1000;
    private static final int VideoTaskCreate = 0;
    private static final int VideoTaskFullScreen = 12;
    private static final int VideoTaskKeepRatio = 11;
    private static final int VideoTaskPause = 5;
    private static final int VideoTaskRemove = 1;
    private static final int VideoTaskRestart = 10;
    private static final int VideoTaskResume = 6;
    private static final int VideoTaskSeek = 8;
    private static final int VideoTaskSetRect = 3;
    private static final int VideoTaskSetSource = 2;
    private static final int VideoTaskSetVisible = 9;
    private static final int VideoTaskSetVolume = 13;
    private static final int VideoTaskStart = 4;
    private static final int VideoTaskStop = 7;
    static e mVideoHandler;
    private static Handler sHandler;
    private static SparseArray<Cocos2dxVideoView> sVideoViews;
    private static int videoTag;
    private Cocos2dxActivity mActivity;
    private FrameLayout mLayout;
    Cocos2dxVideoView.OnVideoEventListener videoEventListener = new a();

    class a implements Cocos2dxVideoView.OnVideoEventListener {
        a() {
        }

        @Override // org.cocos2dx.lib.Cocos2dxVideoView.OnVideoEventListener
        public void onVideoEvent(int i2, int i3) {
            Cocos2dxVideoHelper.this.mActivity.runOnGLThread(Cocos2dxVideoHelper.this.new d(i2, i3));
        }
    }

    class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3412a;

        b(int i2) {
            this.f3412a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float call() {
            Cocos2dxVideoView cocos2dxVideoView = (Cocos2dxVideoView) Cocos2dxVideoHelper.sVideoViews.get(this.f3412a);
            return new Float(cocos2dxVideoView != null ? cocos2dxVideoView.getCurrentPosition() / 1000.0f : -1.0f);
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3413a;

        c(int i2) {
            this.f3413a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float call() {
            Cocos2dxVideoView cocos2dxVideoView = (Cocos2dxVideoView) Cocos2dxVideoHelper.sVideoViews.get(this.f3413a);
            float duration = cocos2dxVideoView != null ? cocos2dxVideoView.getDuration() / 1000.0f : -1.0f;
            if (duration <= 0.0f) {
                Log.w("Cocos2dxVideoHelper", "Video player's duration is not ready to get now!");
            }
            return new Float(duration);
        }
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3414i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3415j;

        public d(int i2, int i3) {
            this.f3414i = i2;
            this.f3415j = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxVideoHelper.nativeExecuteVideoCallback(this.f3414i, this.f3415j);
        }
    }

    static class e extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference f3417a;

        e(Cocos2dxVideoHelper cocos2dxVideoHelper) {
            this.f3417a = new WeakReference(cocos2dxVideoHelper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Cocos2dxVideoHelper cocos2dxVideoHelper = (Cocos2dxVideoHelper) this.f3417a.get();
            int i2 = message.what;
            if (i2 == 0) {
                cocos2dxVideoHelper._createVideoView(message.arg1);
            } else if (i2 == 1) {
                cocos2dxVideoHelper._removeVideoView(message.arg1);
            } else if (i2 == 2) {
                cocos2dxVideoHelper._setVideoURL(message.arg1, message.arg2, (String) message.obj);
            } else if (i2 == Cocos2dxVideoHelper.VideoTaskSetRect) {
                Rect rect = (Rect) message.obj;
                cocos2dxVideoHelper._setVideoRect(message.arg1, rect.left, rect.top, rect.right, rect.bottom);
            } else if (i2 == 4) {
                cocos2dxVideoHelper._startVideo(message.arg1);
            } else if (i2 == 5) {
                cocos2dxVideoHelper._pauseVideo(message.arg1);
            } else if (i2 == Cocos2dxVideoHelper.VideoTaskStop) {
                cocos2dxVideoHelper._stopVideo(message.arg1);
            } else if (i2 == Cocos2dxVideoHelper.VideoTaskSeek) {
                cocos2dxVideoHelper._seekVideoTo(message.arg1, message.arg2);
            } else if (i2 != Cocos2dxVideoHelper.VideoTaskSetVisible) {
                if (i2 != Cocos2dxVideoHelper.KeyEventBack) {
                    switch (i2) {
                        case Cocos2dxVideoHelper.VideoTaskKeepRatio /* 11 */:
                            if (message.arg2 != 1) {
                                cocos2dxVideoHelper._setVideoKeepRatio(message.arg1, false);
                            } else {
                                cocos2dxVideoHelper._setVideoKeepRatio(message.arg1, true);
                            }
                            break;
                        case Cocos2dxVideoHelper.VideoTaskFullScreen /* 12 */:
                            if (message.arg2 != 1) {
                                cocos2dxVideoHelper._setFullScreenEnabled(message.arg1, false);
                            } else {
                                cocos2dxVideoHelper._setFullScreenEnabled(message.arg1, true);
                            }
                            break;
                        case Cocos2dxVideoHelper.VideoTaskSetVolume /* 13 */:
                            cocos2dxVideoHelper._setVolume(message.arg1, message.arg2 / 10.0f);
                            break;
                    }
                } else {
                    cocos2dxVideoHelper.onBackKeyEvent();
                }
            } else if (message.arg2 == 1) {
                cocos2dxVideoHelper._setVideoVisible(message.arg1, true);
            } else {
                cocos2dxVideoHelper._setVideoVisible(message.arg1, false);
            }
            super.handleMessage(message);
        }
    }

    Cocos2dxVideoHelper(Cocos2dxActivity cocos2dxActivity, FrameLayout frameLayout) {
        this.mLayout = null;
        this.mActivity = null;
        this.mActivity = cocos2dxActivity;
        this.mLayout = frameLayout;
        mVideoHandler = new e(this);
        sVideoViews = new SparseArray<>();
        sHandler = new Handler(Looper.myLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _createVideoView(int i2) {
        Cocos2dxVideoView cocos2dxVideoView = new Cocos2dxVideoView(this.mActivity, i2);
        sVideoViews.put(i2, cocos2dxVideoView);
        this.mLayout.addView(cocos2dxVideoView, new FrameLayout.LayoutParams(-2, -2));
        cocos2dxVideoView.setZOrderOnTop(true);
        cocos2dxVideoView.setVideoViewEventListener(this.videoEventListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _pauseVideo(int i2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _removeVideoView(int i2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.stopPlayback();
            sVideoViews.remove(i2);
            this.mLayout.removeView(cocos2dxVideoView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _seekVideoTo(int i2, int i3) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.seekTo(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setFullScreenEnabled(int i2, boolean z2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.setFullScreenEnabled(z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setVideoKeepRatio(int i2, boolean z2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.setKeepRatio(z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setVideoRect(int i2, int i3, int i4, int i5, int i6) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.setVideoRect(i3, i4, i5, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setVideoURL(int i2, int i3, String str) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            if (i3 == 0) {
                cocos2dxVideoView.setVideoFileName(str);
            } else {
                if (i3 != 1) {
                    return;
                }
                cocos2dxVideoView.setVideoURL(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setVideoVisible(int i2, boolean z2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            if (!z2) {
                cocos2dxVideoView.setVisibility(4);
            } else {
                cocos2dxVideoView.fixSize();
                cocos2dxVideoView.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setVolume(int i2, float f2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.setVolume(f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _startVideo(int i2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _stopVideo(int i2) {
        Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(i2);
        if (cocos2dxVideoView != null) {
            cocos2dxVideoView.stop();
        }
    }

    public static <T> T callInMainThread(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        sHandler.post(futureTask);
        return (T) futureTask.get();
    }

    public static int createVideoWidget() {
        Message message = new Message();
        message.what = 0;
        message.arg1 = videoTag;
        mVideoHandler.sendMessage(message);
        int i2 = videoTag;
        videoTag = i2 + 1;
        return i2;
    }

    public static float getCurrentTime(int i2) {
        try {
            return ((Float) callInMainThread(new b(i2))).floatValue();
        } catch (InterruptedException | ExecutionException unused) {
            return -1.0f;
        }
    }

    public static float getDuration(int i2) {
        try {
            return ((Float) callInMainThread(new c(i2))).floatValue();
        } catch (InterruptedException | ExecutionException unused) {
            return -1.0f;
        }
    }

    public static native void nativeExecuteVideoCallback(int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public void onBackKeyEvent() {
        int size = sVideoViews.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sVideoViews.keyAt(i2);
            Cocos2dxVideoView cocos2dxVideoView = sVideoViews.get(iKeyAt);
            if (cocos2dxVideoView != null) {
                cocos2dxVideoView.setFullScreenEnabled(false);
                this.mActivity.runOnGLThread(new d(iKeyAt, KeyEventBack));
            }
        }
    }

    public static void pauseVideo(int i2) {
        Message message = new Message();
        message.what = 5;
        message.arg1 = i2;
        mVideoHandler.sendMessage(message);
    }

    public static void removeVideoWidget(int i2) {
        Message message = new Message();
        message.what = 1;
        message.arg1 = i2;
        mVideoHandler.sendMessage(message);
    }

    public static void seekVideoTo(int i2, int i3) {
        Message message = new Message();
        message.what = VideoTaskSeek;
        message.arg1 = i2;
        message.arg2 = i3;
        mVideoHandler.sendMessage(message);
    }

    public static void setFullScreenEnabled(int i2, boolean z2) {
        Message message = new Message();
        message.what = VideoTaskFullScreen;
        message.arg1 = i2;
        if (z2) {
            message.arg2 = 1;
        } else {
            message.arg2 = 0;
        }
        mVideoHandler.sendMessage(message);
    }

    public static void setVideoKeepRatioEnabled(int i2, boolean z2) {
        Message message = new Message();
        message.what = VideoTaskKeepRatio;
        message.arg1 = i2;
        if (z2) {
            message.arg2 = 1;
        } else {
            message.arg2 = 0;
        }
        mVideoHandler.sendMessage(message);
    }

    public static void setVideoRect(int i2, int i3, int i4, int i5, int i6) {
        Message message = new Message();
        message.what = VideoTaskSetRect;
        message.arg1 = i2;
        message.obj = new Rect(i3, i4, i5, i6);
        mVideoHandler.sendMessage(message);
    }

    public static void setVideoUrl(int i2, int i3, String str) {
        Message message = new Message();
        message.what = 2;
        message.arg1 = i2;
        message.arg2 = i3;
        message.obj = str;
        mVideoHandler.sendMessage(message);
    }

    public static void setVideoVisible(int i2, boolean z2) {
        Message message = new Message();
        message.what = VideoTaskSetVisible;
        message.arg1 = i2;
        if (z2) {
            message.arg2 = 1;
        } else {
            message.arg2 = 0;
        }
        mVideoHandler.sendMessage(message);
    }

    public static void setVolume(int i2, float f2) {
        Message message = new Message();
        message.what = VideoTaskSetVolume;
        message.arg1 = i2;
        message.arg2 = (int) (f2 * 10.0f);
        mVideoHandler.sendMessage(message);
    }

    public static void startVideo(int i2) {
        Message message = new Message();
        message.what = 4;
        message.arg1 = i2;
        mVideoHandler.sendMessage(message);
    }

    public static void stopVideo(int i2) {
        Message message = new Message();
        message.what = VideoTaskStop;
        message.arg1 = i2;
        mVideoHandler.sendMessage(message);
    }
}
