/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.filter;

import com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State;

abstract class ChunkedInputFilter$a {
    static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ChunkedInputFilter$State chunkedInputFilter$State;
        int n10 = ChunkedInputFilter$State.values().length;
        int[] nArray = new int[n10];
        a = nArray;
        try {
            chunkedInputFilter$State = ChunkedInputFilter$State.CHUNK_LEN;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            chunkedInputFilter$State = ChunkedInputFilter$State.CHUNK_LEN_CR;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            chunkedInputFilter$State = ChunkedInputFilter$State.CHUNK;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            chunkedInputFilter$State = ChunkedInputFilter$State.CHUNK_CR;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            chunkedInputFilter$State = ChunkedInputFilter$State.CHUNK_CRLF;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray = a;
            chunkedInputFilter$State = ChunkedInputFilter$State.COMPLETE;
            n9 = chunkedInputFilter$State.ordinal();
            nArray[n9] = n8 = 6;
            return;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            return;
        }
    }
}

