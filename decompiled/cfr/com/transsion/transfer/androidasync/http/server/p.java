/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.server.MimeEncodingException;
import com.transsion.transfer.androidasync.t;
import java.nio.ByteBuffer;

public class p
extends t {
    private byte[] g;
    int h = 2;

    public void F(com.transsion.transfer.androidasync.p object, ByteBufferList byteBufferList) {
        int n8;
        int n9;
        byte[] byArray;
        int n10 = this.h;
        if (n10 > 0) {
            n10 = this.g.length;
            object = ByteBufferList.t(n10);
            byArray = this.g;
            n9 = this.h;
            ((ByteBuffer)object).put(byArray, 0, n9);
            ((ByteBuffer)object).flip();
            byteBufferList.c((ByteBuffer)object);
            this.h = 0;
        }
        n10 = byteBufferList.C();
        byArray = new byte[n10];
        byteBufferList.h(byArray);
        byteBufferList = null;
        n9 = 0;
        for (n8 = 0; n8 < n10; ++n8) {
            Object object2;
            Object object3;
            int n11;
            int n12;
            int n13 = this.h;
            int n14 = -1;
            if (n13 >= 0) {
                n12 = byArray[n8];
                byte[] byArray2 = this.g;
                n11 = byArray2[n13];
                if (n12 == n11) {
                    this.h = ++n13;
                    n12 = byArray2.length;
                    if (n13 != n12) continue;
                    this.h = n14;
                    continue;
                }
                if (n13 <= 0) continue;
                n8 -= n13;
                this.h = 0;
                continue;
            }
            n12 = -2;
            int n15 = 45;
            n11 = 13;
            int n16 = -4;
            if (n13 == n14) {
                n13 = byArray[n8];
                if (n13 == n11) {
                    this.h = n16;
                    n13 = n8 - n9;
                    object3 = this.g;
                    n14 = ((Object)object3).length;
                    if (n9 != 0 || (n13 -= n14) != 0) {
                        object2 = ByteBufferList.t(n13).put(byArray, n9, n13);
                        ((ByteBuffer)object2).flip();
                        object3 = new ByteBufferList();
                        ((ByteBufferList)object3).a((ByteBuffer)object2);
                        super.F(this, (ByteBufferList)object3);
                    }
                    this.S();
                    continue;
                }
                if (n13 == n15) {
                    this.h = n12;
                    continue;
                }
                object = new MimeEncodingException("Invalid multipart/form-data. Expected \r or -");
                this.M((Exception)object);
                return;
            }
            n14 = -3;
            if (n13 == n12) {
                n13 = byArray[n8];
                if (n13 == n15) {
                    this.h = n14;
                    continue;
                }
                object = new MimeEncodingException("Invalid multipart/form-data. Expected -");
                this.M((Exception)object);
                return;
            }
            if (n13 == n14) {
                n13 = byArray[n8];
                if (n13 == n11) {
                    this.h = n16;
                    n13 = n8 - n9;
                    n14 = this.g.length;
                    n14 = n13 - n14 + -2;
                    object3 = ByteBufferList.t(n14);
                    byte[] byArray3 = this.g;
                    n12 = byArray3.length;
                    n13 = n13 - n12 + -2;
                    object2 = ((ByteBuffer)object3).put(byArray, n9, n13);
                    ((ByteBuffer)object2).flip();
                    object3 = new ByteBufferList();
                    ((ByteBufferList)object3).a((ByteBuffer)object2);
                    super.F(this, (ByteBufferList)object3);
                    this.R();
                    continue;
                }
                object = new MimeEncodingException("Invalid multipart/form-data. Expected \r");
                this.M((Exception)object);
                return;
            }
            if (n13 == n16) {
                n13 = byArray[n8];
                n14 = 10;
                if (n13 == n14) {
                    n9 = n8 + 1;
                    this.h = 0;
                    continue;
                }
                object3 = "Invalid multipart/form-data. Expected \n";
                object2 = new MimeEncodingException((String)object3);
                this.M((Exception)object2);
                continue;
            }
            object3 = "Invalid multipart/form-data. Unknown state?";
            object2 = new MimeEncodingException((String)object3);
            this.M((Exception)object2);
        }
        if (n9 < n10) {
            n8 = Math.max(this.h, 0);
            n10 = n10 - n9 - n8;
            object = ByteBufferList.t(n10).put(byArray, n9, n10);
            ((ByteBuffer)object).flip();
            byteBufferList = new ByteBufferList();
            byteBufferList.a((ByteBuffer)object);
            super.F(this, byteBufferList);
        }
    }

    public String O() {
        byte[] byArray = this.g;
        if (byArray == null) {
            return null;
        }
        int n8 = byArray.length;
        int n9 = 4;
        String string2 = new String(byArray, n9, n8 -= n9);
        return string2;
    }

    public String P() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.Q();
        stringBuilder.append(string2);
        stringBuilder.append("--\r\n");
        return stringBuilder.toString();
    }

    public String Q() {
        byte[] byArray = this.g;
        int n8 = byArray.length;
        int n9 = 2;
        String string2 = new String(byArray, n9, n8 -= n9);
        return string2;
    }

    protected void R() {
    }

    protected void S() {
    }

    public void T(String object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\r\n--");
        stringBuilder.append((String)object);
        object = stringBuilder.toString().getBytes();
        this.g = (byte[])object;
    }
}

