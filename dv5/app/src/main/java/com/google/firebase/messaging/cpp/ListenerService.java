package com.google.firebase.messaging.cpp;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

/* JADX INFO: loaded from: classes.dex */
public class ListenerService extends FirebaseMessagingService {
    public static final String MESSAGE_TYPE_DELETED = "deleted_messages";
    public static final String MESSAGE_TYPE_SEND_ERROR = "send_error";
    public static final String MESSAGE_TYPE_SEND_EVENT = "send_event";
    private static final String TAG = "FIREBASE_LISTENER";
    private final MessageWriter messageWriter;

    public ListenerService() {
        this(MessageWriter.defaultInstance());
    }

    public ListenerService(MessageWriter messageWriter) {
        this.messageWriter = messageWriter;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        DebugLogging.log(TAG, "onDeletedMessages");
        this.messageWriter.writeMessageEventToInternalStorage(this, null, "deleted_messages", null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage message) {
        this.messageWriter.writeMessage(this, message, false, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageSent(String messageId) {
        DebugLogging.log(TAG, String.format("onMessageSent messageId=%s", messageId));
        this.messageWriter.writeMessageEventToInternalStorage(this, messageId, "send_event", null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onSendError(String messageId, Exception exception) {
        DebugLogging.log(TAG, String.format("onSendError messageId=%s exception=%s", messageId, exception.toString()));
        this.messageWriter.writeMessageEventToInternalStorage(this, messageId, "send_error", exception.toString());
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        DebugLogging.log(TAG, String.format("onNewToken token=%s", token));
        RegistrationIntentService.writeTokenToInternalStorage(this, token);
    }
}
