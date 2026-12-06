package com.google.firebase.messaging.cpp;

import android.content.Context;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.RemoteMessage;
import com.google.flatbuffers.FlatBufferBuilder;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileLock;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MessageWriter {
    private static final MessageWriter DEFAULT_INSTANCE = new MessageWriter();
    static final String LOCK_FILE = "FIREBASE_CLOUD_MESSAGING_LOCKFILE";
    static final String STORAGE_FILE = "FIREBASE_CLOUD_MESSAGING_LOCAL_STORAGE";
    private static final String TAG = "FIREBASE_MESSAGE_WRITER";

    private static String emptyIfNull(String str) {
        return str != null ? str : "";
    }

    private static String priorityToString(int priority) {
        if (priority != 1) {
            return priority != 2 ? "" : Constants.NORMAL;
        }
        return Constants.HIGH;
    }

    public static MessageWriter defaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public void writeMessage(Context context, RemoteMessage message, boolean notificationOpened, Uri linkUri) {
        String from = message.getFrom();
        String to = message.getTo();
        String messageId = message.getMessageId();
        String messageType = message.getMessageType();
        Map<String, String> data = message.getData();
        byte[] rawData = message.getRawData();
        RemoteMessage.Notification notification = message.getNotification();
        String collapseKey = message.getCollapseKey();
        int priority = message.getPriority();
        int originalPriority = message.getOriginalPriority();
        long sentTime = message.getSentTime();
        int ttl = message.getTtl();
        Uri link = (linkUri != null || notification == null) ? linkUri : notification.getLink();
        String string = link != null ? link.toString() : null;
        Object[] objArr = new Object[4];
        objArr[0] = from;
        objArr[1] = messageId;
        objArr[2] = data == null ? "(null)" : data.toString();
        objArr[3] = notification != null ? notification.toString() : "(null)";
        DebugLogging.log(TAG, String.format("onMessageReceived from=%s message_id=%s, data=%s, notification=%s", objArr));
        writeMessageToInternalStorage(context, from, to, messageId, messageType, null, data, rawData, notification, notificationOpened, string, collapseKey, priority, originalPriority, sentTime, ttl);
    }

    void writeMessageEventToInternalStorage(Context context, String messageId, String messageType, String error) {
        writeMessageToInternalStorage(context, null, null, messageId, messageType, null, null, null, null, false, null, null, 0, 0, 0L, 0);
    }

    void writeMessageToInternalStorage(Context context, String from, String to, String messageId, String messageType, String error, Map<String, String> data, byte[] rawData, RemoteMessage.Notification notification, boolean notificationOpened, String link, String collapseKey, int priority, int originalPriority, long sentTime, int timeToLive) {
        byte[] bArrGenerateMessageByteBuffer = generateMessageByteBuffer(from, to, messageId, messageType, error, data, rawData, notification, notificationOpened, link, collapseKey, priority, originalPriority, sentTime, timeToLive);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(bArrGenerateMessageByteBuffer.length);
        FileLock fileLockLock = null;
        try {
            try {
                try {
                    fileLockLock = context.openFileOutput(LOCK_FILE, 0).getChannel().lock();
                    FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(STORAGE_FILE, 32768);
                    fileOutputStreamOpenFileOutput.write(byteBufferAllocate.array());
                    fileOutputStreamOpenFileOutput.write(bArrGenerateMessageByteBuffer);
                    fileOutputStreamOpenFileOutput.close();
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                } catch (Throwable th) {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                            throw th;
                        } catch (Exception e) {
                            e.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (fileLockLock == null) {
                } else {
                    fileLockLock.release();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private static byte[] generateMessageByteBuffer(String from, String to, String messageId, String messageType, String error, Map<String, String> data, byte[] rawData, RemoteMessage.Notification notification, boolean notificationOpened, String link, String collapseKey, int priority, int originalPriority, long sentTime, int timeToLive) {
        int iCreateDataVector;
        int iEndSerializedNotification;
        int iCreateBodyLocArgsVector;
        int iCreateTitleLocArgsVector;
        FlatBufferBuilder flatBufferBuilder = new FlatBufferBuilder(0);
        int iCreateString = flatBufferBuilder.createString(emptyIfNull(from));
        int iCreateString2 = flatBufferBuilder.createString(emptyIfNull(to));
        int iCreateString3 = flatBufferBuilder.createString(emptyIfNull(messageId));
        int iCreateString4 = flatBufferBuilder.createString(emptyIfNull(messageType));
        int iCreateString5 = flatBufferBuilder.createString(emptyIfNull(error));
        int iCreateString6 = flatBufferBuilder.createString(emptyIfNull(link));
        int iCreateString7 = flatBufferBuilder.createString(emptyIfNull(collapseKey));
        int iCreateString8 = flatBufferBuilder.createString(priorityToString(priority));
        int iCreateString9 = flatBufferBuilder.createString(priorityToString(originalPriority));
        if (data != null) {
            int[] iArr = new int[data.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : data.entrySet()) {
                iArr[i] = DataPair.createDataPair(flatBufferBuilder, flatBufferBuilder.createString(entry.getKey()), flatBufferBuilder.createString(entry.getValue()));
                i++;
            }
            iCreateDataVector = SerializedMessage.createDataVector(flatBufferBuilder, iArr);
        } else {
            iCreateDataVector = 0;
        }
        int iCreateByteVector = rawData != null ? flatBufferBuilder.createByteVector(rawData) : 0;
        if (notification != null) {
            int iCreateString10 = flatBufferBuilder.createString(emptyIfNull(notification.getTitle()));
            int iCreateString11 = flatBufferBuilder.createString(emptyIfNull(notification.getBody()));
            int iCreateString12 = flatBufferBuilder.createString(emptyIfNull(notification.getIcon()));
            int iCreateString13 = flatBufferBuilder.createString(emptyIfNull(notification.getSound()));
            int iCreateString14 = flatBufferBuilder.createString("");
            int iCreateString15 = flatBufferBuilder.createString(emptyIfNull(notification.getTag()));
            int iCreateString16 = flatBufferBuilder.createString(emptyIfNull(notification.getColor()));
            int iCreateString17 = flatBufferBuilder.createString(emptyIfNull(notification.getClickAction()));
            int iCreateString18 = flatBufferBuilder.createString(emptyIfNull(notification.getChannelId()));
            int iCreateString19 = flatBufferBuilder.createString(emptyIfNull(notification.getBodyLocalizationKey()));
            String[] bodyLocalizationArgs = notification.getBodyLocalizationArgs();
            if (bodyLocalizationArgs != null) {
                int[] iArr2 = new int[bodyLocalizationArgs.length];
                int length = bodyLocalizationArgs.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    iArr2[i3] = flatBufferBuilder.createString(bodyLocalizationArgs[i2]);
                    i2++;
                    length = length;
                    i3++;
                }
                iCreateBodyLocArgsVector = SerializedNotification.createBodyLocArgsVector(flatBufferBuilder, iArr2);
            } else {
                iCreateBodyLocArgsVector = 0;
            }
            int iCreateString20 = flatBufferBuilder.createString(emptyIfNull(notification.getTitleLocalizationKey()));
            String[] titleLocalizationArgs = notification.getTitleLocalizationArgs();
            if (titleLocalizationArgs != null) {
                int[] iArr3 = new int[titleLocalizationArgs.length];
                int length2 = titleLocalizationArgs.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2) {
                    iArr3[i5] = flatBufferBuilder.createString(titleLocalizationArgs[i4]);
                    i4++;
                    length2 = length2;
                    i5++;
                }
                iCreateTitleLocArgsVector = SerializedNotification.createTitleLocArgsVector(flatBufferBuilder, iArr3);
            } else {
                iCreateTitleLocArgsVector = 0;
            }
            SerializedNotification.startSerializedNotification(flatBufferBuilder);
            SerializedNotification.addTitle(flatBufferBuilder, iCreateString10);
            SerializedNotification.addBody(flatBufferBuilder, iCreateString11);
            SerializedNotification.addIcon(flatBufferBuilder, iCreateString12);
            SerializedNotification.addSound(flatBufferBuilder, iCreateString13);
            SerializedNotification.addBadge(flatBufferBuilder, iCreateString14);
            SerializedNotification.addTag(flatBufferBuilder, iCreateString15);
            SerializedNotification.addColor(flatBufferBuilder, iCreateString16);
            SerializedNotification.addClickAction(flatBufferBuilder, iCreateString17);
            SerializedNotification.addAndroidChannelId(flatBufferBuilder, iCreateString18);
            SerializedNotification.addBodyLocKey(flatBufferBuilder, iCreateString19);
            SerializedNotification.addBodyLocArgs(flatBufferBuilder, iCreateBodyLocArgsVector);
            SerializedNotification.addTitleLocKey(flatBufferBuilder, iCreateString20);
            SerializedNotification.addTitleLocArgs(flatBufferBuilder, iCreateTitleLocArgsVector);
            iEndSerializedNotification = SerializedNotification.endSerializedNotification(flatBufferBuilder);
        } else {
            iCreateString = iCreateString;
            iCreateString2 = iCreateString2;
            iCreateString3 = iCreateString3;
            iCreateString4 = iCreateString4;
            iEndSerializedNotification = 0;
        }
        SerializedMessage.startSerializedMessage(flatBufferBuilder);
        SerializedMessage.addFrom(flatBufferBuilder, iCreateString);
        SerializedMessage.addTo(flatBufferBuilder, iCreateString2);
        SerializedMessage.addMessageId(flatBufferBuilder, iCreateString3);
        SerializedMessage.addMessageType(flatBufferBuilder, iCreateString4);
        SerializedMessage.addPriority(flatBufferBuilder, iCreateString8);
        SerializedMessage.addOriginalPriority(flatBufferBuilder, iCreateString9);
        SerializedMessage.addSentTime(flatBufferBuilder, sentTime);
        SerializedMessage.addTimeToLive(flatBufferBuilder, timeToLive);
        SerializedMessage.addError(flatBufferBuilder, iCreateString5);
        SerializedMessage.addCollapseKey(flatBufferBuilder, iCreateString7);
        if (data != null) {
            SerializedMessage.addData(flatBufferBuilder, iCreateDataVector);
        }
        if (rawData != null) {
            SerializedMessage.addRawData(flatBufferBuilder, iCreateByteVector);
        }
        if (notification != null) {
            SerializedMessage.addNotification(flatBufferBuilder, iEndSerializedNotification);
        }
        SerializedMessage.addNotificationOpened(flatBufferBuilder, notificationOpened);
        SerializedMessage.addLink(flatBufferBuilder, iCreateString6);
        int iEndSerializedMessage = SerializedMessage.endSerializedMessage(flatBufferBuilder);
        SerializedEvent.startSerializedEvent(flatBufferBuilder);
        SerializedEvent.addEventType(flatBufferBuilder, (byte) 1);
        SerializedEvent.addEvent(flatBufferBuilder, iEndSerializedMessage);
        flatBufferBuilder.finish(SerializedEvent.endSerializedEvent(flatBufferBuilder));
        return flatBufferBuilder.sizedByteArray();
    }
}
