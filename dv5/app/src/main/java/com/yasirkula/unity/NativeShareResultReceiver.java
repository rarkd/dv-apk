package com.yasirkula.unity;

/* JADX INFO: loaded from: classes.dex */
public interface NativeShareResultReceiver {
    boolean HasManagedCallback();

    void OnShareCompleted(int result, String shareTarget);
}
