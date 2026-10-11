package com.transsion.athena.hatnea;

import java.util.Arrays;
import java.util.List;

/* compiled from: source */
public class ehatna {

    /* renamed from: a  reason: collision with root package name */
    public String f52079a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f52080b;

    /* renamed from: c  reason: collision with root package name */
    public int f52081c;

    /* renamed from: d  reason: collision with root package name */
    public List<Integer> f52082d;

    /* renamed from: e  reason: collision with root package name */
    public String f52083e;

    /* renamed from: f  reason: collision with root package name */
    public String f52084f;

    private ehatna(String str, byte[] bArr, int i11, List<Integer> list, String str2, String str3) {
        this.f52079a = str;
        this.f52080b = bArr;
        this.f52081c = i11;
        this.f52082d = list;
        this.f52083e = str2;
        this.f52084f = str3;
    }

    public static ehatna a(String str, byte[] bArr, int i11, List<Integer> list, String str2, String str3) {
        return new ehatna(str, bArr, i11, list, str2, str3);
    }

    public String toString() {
        return "UploadEventsRequest{host='" + this.f52079a + '\'' + ", data=" + Arrays.toString(this.f52080b) + ", lineNumber=" + this.f52081c + ", appidList=" + this.f52082d + ", packetUid='" + this.f52083e + '\'' + ", dupid='" + this.f52084f + '\'' + '}';
    }
}
