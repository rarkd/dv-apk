package com.google.firebase.messaging.cpp;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class SerializedTokenReceived extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static SerializedTokenReceived getRootAsSerializedTokenReceived(ByteBuffer _bb) {
        return getRootAsSerializedTokenReceived(_bb, new SerializedTokenReceived());
    }

    public static SerializedTokenReceived getRootAsSerializedTokenReceived(ByteBuffer _bb, SerializedTokenReceived obj) {
        _bb.order(ByteOrder.LITTLE_ENDIAN);
        return obj.__assign(_bb.getInt(_bb.position()) + _bb.position(), _bb);
    }

    public void __init(int _i, ByteBuffer _bb) {
        __reset(_i, _bb);
    }

    public SerializedTokenReceived __assign(int _i, ByteBuffer _bb) {
        __init(_i, _bb);
        return this;
    }

    public String token() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer tokenAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer tokenInByteBuffer(ByteBuffer _bb) {
        return __vector_in_bytebuffer(_bb, 4, 1);
    }

    public static int createSerializedTokenReceived(FlatBufferBuilder builder, int tokenOffset) {
        builder.startTable(1);
        addToken(builder, tokenOffset);
        return endSerializedTokenReceived(builder);
    }

    public static void startSerializedTokenReceived(FlatBufferBuilder builder) {
        builder.startTable(1);
    }

    public static void addToken(FlatBufferBuilder builder, int tokenOffset) {
        builder.addOffset(0, tokenOffset, 0);
    }

    public static int endSerializedTokenReceived(FlatBufferBuilder builder) {
        return builder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int _vector, int _element_size, ByteBuffer _bb) {
            __reset(_vector, _element_size, _bb);
            return this;
        }

        public SerializedTokenReceived get(int j) {
            return get(new SerializedTokenReceived(), j);
        }

        public SerializedTokenReceived get(SerializedTokenReceived obj, int j) {
            return obj.__assign(SerializedTokenReceived.__indirect(__element(j), this.bb), this.bb);
        }
    }
}
