package com.google.firebase.messaging.cpp;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class DataPair extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static DataPair getRootAsDataPair(ByteBuffer _bb) {
        return getRootAsDataPair(_bb, new DataPair());
    }

    public static DataPair getRootAsDataPair(ByteBuffer _bb, DataPair obj) {
        _bb.order(ByteOrder.LITTLE_ENDIAN);
        return obj.__assign(_bb.getInt(_bb.position()) + _bb.position(), _bb);
    }

    public void __init(int _i, ByteBuffer _bb) {
        __reset(_i, _bb);
    }

    public DataPair __assign(int _i, ByteBuffer _bb) {
        __init(_i, _bb);
        return this;
    }

    public String key() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer keyAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer keyInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 4, 1);
    }

    public String value() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer valueAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer valueInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 6, 1);
    }

    public static int createDataPair(FlatBufferBuilder builder, int keyOffset, int valueOffset) {
        builder.startTable(2);
        addValue(builder, valueOffset);
        addKey(builder, keyOffset);
        return endDataPair(builder);
    }

    public static void startDataPair(FlatBufferBuilder builder) {
        builder.startTable(2);
    }

    public static void addKey(FlatBufferBuilder builder, int keyOffset) {
        builder.addOffset(0, keyOffset, 0);
    }

    public static void addValue(FlatBufferBuilder builder, int valueOffset) {
        builder.addOffset(1, valueOffset, 0);
    }

    public static int endDataPair(FlatBufferBuilder builder) {
        return builder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int _vector, int _element_size, ByteBuffer _bb) {
            __reset(_vector, _element_size, _bb);
            return this;
        }

        public DataPair get(int j) {
            return get(new DataPair(), j);
        }

        public DataPair get(DataPair obj, int j) {
            return obj.__assign(DataPair.__indirect(__element(j), this.bb), this.bb);
        }
    }
}
