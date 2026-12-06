package com.google.firebase.messaging.cpp;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.ByteVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class SerializedMessage extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static SerializedMessage getRootAsSerializedMessage(ByteBuffer _bb) {
        return getRootAsSerializedMessage(_bb, new SerializedMessage());
    }

    public static SerializedMessage getRootAsSerializedMessage(ByteBuffer _bb, SerializedMessage obj) {
        _bb.order(ByteOrder.LITTLE_ENDIAN);
        return obj.__assign(_bb.getInt(_bb.position()) + _bb.position(), _bb);
    }

    public void __init(int _i, ByteBuffer _bb) {
        __reset(_i, _bb);
    }

    public SerializedMessage __assign(int _i, ByteBuffer _bb) {
        __init(_i, _bb);
        return this;
    }

    public String from() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer fromAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer fromInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 4, 1);
    }

    public String to() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer toAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer toInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 6, 1);
    }

    public String collapseKey() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer collapseKeyAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer collapseKeyInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 8, 1);
    }

    public DataPair data(int j) {
        return data(new DataPair(), j);
    }

    public DataPair data(DataPair obj, int j) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return obj.__assign(__indirect(__vector(i__offset) + (j * 4)), this.bb);
        }
        return null;
    }

    public int dataLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public DataPair.Vector dataVector() {
        return dataVector(new DataPair.Vector());
    }

    public DataPair.Vector dataVector(DataPair.Vector obj) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return obj.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public int rawData(int j) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + (j * 1)) & 255;
        }
        return 0;
    }

    public int rawDataLength() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ByteVector rawDataVector() {
        return rawDataVector(new ByteVector());
    }

    public ByteVector rawDataVector(ByteVector obj) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return obj.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public ByteBuffer rawDataAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer rawDataInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 12, 1);
    }

    public String messageId() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer messageIdAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public ByteBuffer messageIdInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 14, 1);
    }

    public String messageType() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer messageTypeAsByteBuffer() {
        return __vector_as_bytebuffer(16, 1);
    }

    public ByteBuffer messageTypeInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 16, 1);
    }

    public String priority() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer priorityAsByteBuffer() {
        return __vector_as_bytebuffer(18, 1);
    }

    public ByteBuffer priorityInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 18, 1);
    }

    public int timeToLive() {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public String error() {
        int i__offset = __offset(22);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer errorAsByteBuffer() {
        return __vector_as_bytebuffer(22, 1);
    }

    public ByteBuffer errorInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 22, 1);
    }

    public String errorDescription() {
        int i__offset = __offset(24);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer errorDescriptionAsByteBuffer() {
        return __vector_as_bytebuffer(24, 1);
    }

    public ByteBuffer errorDescriptionInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 24, 1);
    }

    public SerializedNotification notification() {
        return notification(new SerializedNotification());
    }

    public SerializedNotification notification(SerializedNotification obj) {
        int i__offset = __offset(26);
        if (i__offset != 0) {
            return obj.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public boolean notificationOpened() {
        int i__offset = __offset(28);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public String link() {
        int i__offset = __offset(30);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer linkAsByteBuffer() {
        return __vector_as_bytebuffer(30, 1);
    }

    public ByteBuffer linkInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 30, 1);
    }

    public long sentTime() {
        int i__offset = __offset(32);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public String originalPriority() {
        int i__offset = __offset(34);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer originalPriorityAsByteBuffer() {
        return __vector_as_bytebuffer(34, 1);
    }

    public ByteBuffer originalPriorityInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 34, 1);
    }

    public static int createSerializedMessage(FlatBufferBuilder builder, int fromOffset, int toOffset, int collapse_keyOffset, int dataOffset, int raw_dataOffset, int message_idOffset, int message_typeOffset, int priorityOffset, int time_to_live, int errorOffset, int error_descriptionOffset, int notificationOffset, boolean notification_opened, int linkOffset, long sent_time, int original_priorityOffset) {
        builder.startTable(16);
        addSentTime(builder, sent_time);
        addOriginalPriority(builder, original_priorityOffset);
        addLink(builder, linkOffset);
        addNotification(builder, notificationOffset);
        addErrorDescription(builder, error_descriptionOffset);
        addError(builder, errorOffset);
        addTimeToLive(builder, time_to_live);
        addPriority(builder, priorityOffset);
        addMessageType(builder, message_typeOffset);
        addMessageId(builder, message_idOffset);
        addRawData(builder, raw_dataOffset);
        addData(builder, dataOffset);
        addCollapseKey(builder, collapse_keyOffset);
        addTo(builder, toOffset);
        addFrom(builder, fromOffset);
        addNotificationOpened(builder, notification_opened);
        return endSerializedMessage(builder);
    }

    public static void startSerializedMessage(FlatBufferBuilder builder) {
        builder.startTable(16);
    }

    public static void addFrom(FlatBufferBuilder builder, int fromOffset) {
        builder.addOffset(0, fromOffset, 0);
    }

    public static void addTo(FlatBufferBuilder builder, int toOffset) {
        builder.addOffset(1, toOffset, 0);
    }

    public static void addCollapseKey(FlatBufferBuilder builder, int collapseKeyOffset) {
        builder.addOffset(2, collapseKeyOffset, 0);
    }

    public static void addData(FlatBufferBuilder builder, int dataOffset) {
        builder.addOffset(3, dataOffset, 0);
    }

    public static int createDataVector(FlatBufferBuilder builder, int[] data) {
        builder.startVector(4, data.length, 4);
        for (int length = data.length - 1; length >= 0; length--) {
            builder.addOffset(data[length]);
        }
        return builder.endVector();
    }

    public static void startDataVector(FlatBufferBuilder builder, int numElems) {
        builder.startVector(4, numElems, 4);
    }

    public static void addRawData(FlatBufferBuilder builder, int rawDataOffset) {
        builder.addOffset(4, rawDataOffset, 0);
    }

    public static int createRawDataVector(FlatBufferBuilder builder, byte[] data) {
        return builder.createByteVector(data);
    }

    public static int createRawDataVector(FlatBufferBuilder builder, ByteBuffer data) {
        return builder.createByteVector(data);
    }

    public static void startRawDataVector(FlatBufferBuilder builder, int numElems) {
        builder.startVector(1, numElems, 1);
    }

    public static void addMessageId(FlatBufferBuilder builder, int messageIdOffset) {
        builder.addOffset(5, messageIdOffset, 0);
    }

    public static void addMessageType(FlatBufferBuilder builder, int messageTypeOffset) {
        builder.addOffset(6, messageTypeOffset, 0);
    }

    public static void addPriority(FlatBufferBuilder builder, int priorityOffset) {
        builder.addOffset(7, priorityOffset, 0);
    }

    public static void addTimeToLive(FlatBufferBuilder builder, int timeToLive) {
        builder.addInt(8, timeToLive, 0);
    }

    public static void addError(FlatBufferBuilder builder, int errorOffset) {
        builder.addOffset(9, errorOffset, 0);
    }

    public static void addErrorDescription(FlatBufferBuilder builder, int errorDescriptionOffset) {
        builder.addOffset(10, errorDescriptionOffset, 0);
    }

    public static void addNotification(FlatBufferBuilder builder, int notificationOffset) {
        builder.addOffset(11, notificationOffset, 0);
    }

    public static void addNotificationOpened(FlatBufferBuilder builder, boolean notificationOpened) {
        builder.addBoolean(12, notificationOpened, false);
    }

    public static void addLink(FlatBufferBuilder builder, int linkOffset) {
        builder.addOffset(13, linkOffset, 0);
    }

    public static void addSentTime(FlatBufferBuilder builder, long sentTime) {
        builder.addLong(14, sentTime, 0L);
    }

    public static void addOriginalPriority(FlatBufferBuilder builder, int originalPriorityOffset) {
        builder.addOffset(15, originalPriorityOffset, 0);
    }

    public static int endSerializedMessage(FlatBufferBuilder builder) {
        return builder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int _vector, int _element_size, ByteBuffer _bb) {
            __reset(_vector, _element_size, _bb);
            return this;
        }

        public SerializedMessage get(int j) {
            return get(new SerializedMessage(), j);
        }

        public SerializedMessage get(SerializedMessage obj, int j) {
            return obj.__assign(SerializedMessage.__indirect(__element(j), this.bb), this.bb);
        }
    }
}
