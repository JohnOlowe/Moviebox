/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.filter;

final class ChunkedInputFilter$State
extends Enum {
    private static final /* synthetic */ ChunkedInputFilter$State[] $VALUES;
    public static final /* enum */ ChunkedInputFilter$State CHUNK;
    public static final /* enum */ ChunkedInputFilter$State CHUNK_CR;
    public static final /* enum */ ChunkedInputFilter$State CHUNK_CRLF;
    public static final /* enum */ ChunkedInputFilter$State CHUNK_LEN;
    public static final /* enum */ ChunkedInputFilter$State CHUNK_LEN_CR;
    public static final /* enum */ ChunkedInputFilter$State CHUNK_LEN_CRLF;
    public static final /* enum */ ChunkedInputFilter$State COMPLETE;
    public static final /* enum */ ChunkedInputFilter$State ERROR;

    private static /* synthetic */ ChunkedInputFilter$State[] $values() {
        ChunkedInputFilter$State chunkedInputFilter$State = CHUNK_LEN;
        chunkedInputFilter$State = CHUNK_LEN_CR;
        chunkedInputFilter$State = CHUNK_LEN_CRLF;
        chunkedInputFilter$State = CHUNK;
        chunkedInputFilter$State = CHUNK_CR;
        chunkedInputFilter$State = CHUNK_CRLF;
        chunkedInputFilter$State = COMPLETE;
        chunkedInputFilter$State = ERROR;
        ChunkedInputFilter$State[] chunkedInputFilter$StateArray = new ChunkedInputFilter$State[]{chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State, chunkedInputFilter$State};
        return chunkedInputFilter$StateArray;
    }

    static {
        ChunkedInputFilter$State chunkedInputFilter$State;
        CHUNK_LEN = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK_LEN", 0);
        CHUNK_LEN_CR = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK_LEN_CR", 1);
        CHUNK_LEN_CRLF = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK_LEN_CRLF", 2);
        CHUNK = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK", 3);
        CHUNK_CR = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK_CR", 4);
        CHUNK_CRLF = chunkedInputFilter$State = new ChunkedInputFilter$State("CHUNK_CRLF", 5);
        COMPLETE = chunkedInputFilter$State = new ChunkedInputFilter$State("COMPLETE", 6);
        ERROR = chunkedInputFilter$State = new ChunkedInputFilter$State("ERROR", 7);
        $VALUES = ChunkedInputFilter$State.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChunkedInputFilter$State() {
        void var2_-1;
        void var1_-1;
    }

    public static ChunkedInputFilter$State valueOf(String string2) {
        return Enum.valueOf(ChunkedInputFilter$State.class, string2);
    }

    public static ChunkedInputFilter$State[] values() {
        return (ChunkedInputFilter$State[])$VALUES.clone();
    }
}

