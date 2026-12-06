package com.google.firebase.messaging.cpp;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class SerializedEvent extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static SerializedEvent getRootAsSerializedEvent(ByteBuffer _bb) {
        return getRootAsSerializedEvent(_bb, new SerializedEvent());
    }

    public static SerializedEvent getRootAsSerializedEvent(ByteBuffer _bb, SerializedEvent obj) {
        _bb.order(ByteOrder.LITTLE_ENDIAN);
        return obj.__assign(_bb.getInt(_bb.position()) + _bb.position(), _bb);
    }

    public void __init(int _i, ByteBuffer _bb) {
        __reset(_i, _bb);
    }

    public SerializedEvent __assign(int _i, ByteBuffer _bb) {
        __init(_i, _bb);
        return this;
    }

    public byte eventType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public Table event(Table obj) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __union(obj, i__offset + this.bb_pos);
        }
        return null;
    }

    public static int createSerializedEvent(FlatBufferBuilder builder, byte event_type, int eventOffset) {
        builder.startTable(2);
        addEvent(builder, eventOffset);
        addEventType(builder, event_type);
        return endSerializedEvent(builder);
    }

    public static void startSerializedEvent(FlatBufferBuilder builder) {
        builder.startTable(2);
    }

    public static void addEventType(FlatBufferBuilder builder, byte eventType) {
        builder.addByte(0, eventType, 0);
    }

    public static void addEvent(FlatBufferBuilder builder, int eventOffset) {
        builder.addOffset(1, eventOffset, 0);
    }

    public static int endSerializedEvent(FlatBufferBuilder builder) {
        return builder.endTable();
    }

    public static void finishSerializedEventBuffer(FlatBufferBuilder builder, int offset) {
        builder.finish(offset);
    }

    public static void finishSizePrefixedSerializedEventBuffer(FlatBufferBuilder builder, int offset) {
        builder.finishSizePrefixed(offset);
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int _vector, int _element_size, ByteBuffer _bb) {
            __reset(_vector, _element_size, _bb);
            return this;
        }

        public SerializedEvent get(int j) {
            return get(new SerializedEvent(), j);
        }

        public SerializedEvent get(SerializedEvent obj, int j) {
            return obj.__assign(SerializedEvent.__indirect(__element(j), this.bb), this.bb);
        }
    }
}
