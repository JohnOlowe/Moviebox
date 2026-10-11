package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import cv.a;

/* compiled from: source */
public interface b extends p {
    String B();

    a D();

    Headers getHeaders();

    String getPath();

    j getSocket();

    Multimap h();
}
