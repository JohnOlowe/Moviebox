/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import cv.a;

public interface b
extends p {
    public String B();

    public a D();

    public Headers getHeaders();

    public String getPath();

    public j getSocket();

    public Multimap h();
}

