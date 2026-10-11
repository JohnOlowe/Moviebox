/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.http.HybiParser$ProtocolError;
import com.transsion.transfer.androidasync.p;

class HybiParser$a
implements d {
    final /* synthetic */ HybiParser a;

    HybiParser$a(HybiParser hybiParser) {
        this.a = hybiParser;
    }

    public void F(p object, ByteBufferList object2) {
        object = this.a;
        byte by = ((ByteBufferList)object2).e();
        try {
            HybiParser.k((HybiParser)object, by);
        }
        catch (HybiParser$ProtocolError hybiParser$ProtocolError) {
            object2 = this.a;
            ((HybiParser)object2).H(hybiParser$ProtocolError);
            hybiParser$ProtocolError.printStackTrace();
        }
        this.a.C();
    }
}

