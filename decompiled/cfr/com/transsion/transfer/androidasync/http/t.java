/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import bv.b;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.d;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.l;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.future.z;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.a0;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.g$c;
import com.transsion.transfer.androidasync.http.g$e;
import com.transsion.transfer.androidasync.http.g$g;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.o;
import com.transsion.transfer.androidasync.http.p;
import com.transsion.transfer.androidasync.http.q;
import com.transsion.transfer.androidasync.http.r;
import com.transsion.transfer.androidasync.http.s;
import com.transsion.transfer.androidasync.http.t$a;
import com.transsion.transfer.androidasync.http.t$b;
import com.transsion.transfer.androidasync.http.t$c;
import com.transsion.transfer.androidasync.http.t$d;
import com.transsion.transfer.androidasync.http.t$e;
import com.transsion.transfer.androidasync.util.ArrayDeque;
import com.transsion.transfer.androidasync.util.e;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Hashtable;
import java.util.Locale;

public class t
extends a0 {
    String a;
    int b;
    int c = 300000;
    protected AsyncHttpClient d;
    boolean e;
    String f;
    int g;
    Hashtable h;
    int i;

    public t(AsyncHttpClient asyncHttpClient) {
        this(asyncHttpClient, "http", 80);
    }

    public t(AsyncHttpClient asyncHttpClient, String string2, int n8) {
        Hashtable hashtable;
        this.h = hashtable = new Hashtable();
        this.i = -1 >>> 1;
        this.d = asyncHttpClient;
        this.a = string2;
        this.b = n8;
    }

    public static /* synthetic */ void i(t t8, g$a g$a, Uri uri, int n8, Exception exception, com.transsion.transfer.androidasync.j j8) {
        t8.v(g$a, uri, n8, exception, j8);
    }

    public static /* synthetic */ f j(t t8, int n8, g$a g$a, InetAddress inetAddress) {
        return t8.s(n8, g$a, inetAddress);
    }

    public static /* synthetic */ f k(t t8, int n8, g$a g$a, InetAddress[] inetAddressArray) {
        return t8.t(n8, g$a, inetAddressArray);
    }

    public static /* synthetic */ void l(t t8, g$a g$a, Uri uri, int n8, Exception exception) {
        t8.u(g$a, uri, n8, exception);
    }

    static /* bridge */ /* synthetic */ void m(t t8, String string2) {
        t8.w(string2);
    }

    private t$d o(String string2) {
        t$d t$d = (t$d)this.h.get(string2);
        if (t$d == null) {
            t$d = new t$d();
            Hashtable hashtable = this.h;
            hashtable.put(string2, t$d);
        }
        return t$d;
    }

    private void q(com.transsion.transfer.androidasync.j j8) {
        Object object = new t$b(this, j8);
        j8.s((bv.a)object);
        j8.o(null);
        object = new t$c(this, j8);
        j8.t((bv.d)object);
    }

    private /* synthetic */ f s(int n8, g$a object, InetAddress inetAddress) {
        w w8 = new w();
        Object object2 = Locale.ENGLISH;
        Comparable<Integer> comparable = n8;
        Object[] objectArray = new Object[]{inetAddress, comparable};
        object2 = String.format((Locale)object2, "%s:%s", objectArray);
        object = ((g$e)object).b;
        comparable = new Comparable<Integer>();
        ((StringBuilder)comparable).append("attempting connection to ");
        ((StringBuilder)comparable).append((String)object2);
        object2 = ((StringBuilder)comparable).toString();
        ((j)object).u((String)object2);
        object = this.d.x();
        object2 = new InetSocketAddress(inetAddress, n8);
        s s8 = new s(w8);
        ((AsyncServer)object).n((InetSocketAddress)object2, s8);
        return w8;
    }

    private /* synthetic */ f t(int n8, g$a g$a, InetAddress[] inetAddressArray) {
        r r8 = new r(this, n8, g$a);
        return l.d(inetAddressArray, r8);
    }

    private /* synthetic */ void u(g$a g$a, Uri uri, int n8, Exception exception) {
        b b9 = g$a.c;
        this.z(g$a, uri, n8, false, b9).a(exception, null);
    }

    private /* synthetic */ void v(g$a object, Uri uri, int n8, Exception exception, com.transsion.transfer.androidasync.j j8) {
        if (j8 == null) {
            return;
        }
        if (exception == null) {
            b b9 = ((g$a)object).c;
            this.z((g$a)object, uri, n8, false, b9).a(null, j8);
            return;
        }
        ((g$e)object).b.r("Recycling extra socket leftover from cancelled operation");
        this.q(j8);
        object = ((g$e)object).b;
        this.y(j8, (j)object);
    }

    private void w(String string2) {
        boolean bl;
        Object object;
        int n8;
        Object object2 = (t$d)this.h.get(string2);
        if (object2 == null) {
            return;
        }
        while ((n8 = ((ArrayDeque)(object = ((t$d)object2).c)).isEmpty()) == 0) {
            object = (t$e)((t$d)object2).c.peekLast();
            com.transsion.transfer.androidasync.j j8 = ((t$e)object).a;
            long l8 = ((t$e)object).b;
            long l9 = this.c;
            long l10 = (l8 += l9) - (l9 = System.currentTimeMillis());
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 > 0) break;
            ((t$d)object2).c.pop();
            n8 = 0;
            object = null;
            j8.p(null);
            j8.close();
        }
        if ((n8 = ((t$d)object2).a) == 0 && (n8 = (int)(((ArrayDeque)(object = ((t$d)object2).b)).isEmpty() ? 1 : 0)) != 0 && (bl = ((ArrayDeque)(object2 = ((t$d)object2).c)).isEmpty())) {
            object2 = this.h;
            ((Hashtable)object2).remove(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(j object) {
        Object object2 = ((j)object).p();
        int n8 = this.p((Uri)object2);
        Object object3 = ((j)object).l();
        int n9 = ((j)object).m();
        object = this.n((Uri)object2, n8, (String)object3, n9);
        synchronized (this) {
            Object object4;
            int n10;
            block6: {
                Throwable throwable2;
                block5: {
                    try {
                        object2 = this.h;
                        object2 = ((Hashtable)object2).get(object);
                        object2 = (t$d)object2;
                        if (object2 == null) {
                            return;
                        }
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                    ((t$d)object2).a = n8 = ((t$d)object2).a + -1;
                    break block6;
                }
                throw throwable2;
            }
            while ((n8 = ((t$d)object2).a) < (n10 = this.i) && (n8 = ((ArrayDeque)(object4 = ((t$d)object2).b)).size()) > 0) {
                object4 = ((t$d)object2).b;
                object4 = ((ArrayDeque)object4).remove();
                object4 = (g$a)object4;
                object3 = ((g$a)object4).d;
                boolean bl = ((n)(object3 = (n)object3)).isCancelled();
                if (bl) continue;
                object4 = this.e((g$a)object4);
                ((n)object3).setParent((a)object4);
            }
            this.w((String)object);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(com.transsion.transfer.androidasync.j j8, j object) {
        Object object2;
        if (j8 == null) {
            return;
        }
        Object object3 = ((j)object).p();
        int n8 = this.p((Uri)object3);
        Object object4 = ((j)object).l();
        int n9 = ((j)object).m();
        object = this.n((Uri)object3, n8, (String)object4, n9);
        object3 = new t$e(this, j8);
        synchronized (this) {
            object2 = this.o((String)object);
            object2 = ((t$d)object2).c;
            ((ArrayDeque)object2).push(object3);
        }
        object4 = new t$a(this, (ArrayDeque)object2, (t$e)object3, (String)object);
        j8.p((bv.a)object4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(g$g object) {
        Throwable throwable2;
        block8: {
            Object object2 = ((g$e)object).a;
            Object object3 = "socket-owner";
            if ((object2 = ((e)object2).a((String)object3)) != this) {
                return;
            }
            try {
                boolean bl;
                object2 = ((g$c)object).f;
                this.q((com.transsion.transfer.androidasync.j)object2);
                object2 = ((g$g)object).k;
                object3 = null;
                if (object2 == null && (bl = (object2 = ((g$c)object).f).isOpen())) {
                    bl = this.r((g$g)object);
                    if (!bl) {
                        object2 = ((g$e)object).b;
                        String string2 = "closing out socket (not keep alive)";
                        ((j)object2).u(string2);
                        object2 = ((g$c)object).f;
                        object2.p(null);
                        object2 = ((g$c)object).f;
                        object2.close();
                        break block8;
                    } else {
                        object2 = ((g$e)object).b;
                        object3 = "Recycling keep-alive socket";
                        ((j)object2).r((String)object3);
                        object2 = ((g$c)object).f;
                        object3 = ((g$e)object).b;
                        this.y((com.transsion.transfer.androidasync.j)object2, (j)object3);
                        object = ((g$e)object).b;
                        this.x((j)object);
                        return;
                    }
                }
                object2 = ((g$e)object).b;
                String string3 = "closing out socket (exception)";
                ((j)object2).u(string3);
                object2 = ((g$c)object).f;
                object2.p(null);
                object2 = ((g$c)object).f;
                object2.close();
            }
            catch (Throwable throwable2) {}
        }
        object = ((g$e)object).b;
        this.x((j)object);
        return;
        object = ((g$e)object).b;
        this.x((j)object);
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a e(g$a object) {
        int n8;
        Object object2;
        int n9;
        Uri uri = ((g$e)object).b.p();
        Object object3 = ((g$e)object).b.p();
        int n10 = this.p((Uri)object3);
        int n11 = -1;
        int n12 = 0;
        Object object4 = null;
        if (n10 == n11) {
            return null;
        }
        ((g$e)object).a.b("socket-owner", this);
        object3 = ((g$e)object).b.l();
        Object object5 = ((g$e)object).b;
        int n13 = ((j)object5).m();
        object3 = this.n(uri, n10, (String)object3, n13);
        object3 = this.o((String)object3);
        synchronized (this) {
            try {
                n13 = ((t$d)object3).a;
                n9 = this.i;
                if (n13 >= n9) {
                    object4 = new n();
                    object3 = ((t$d)object3).b;
                    ((ArrayDeque)object3).add(object);
                    return object4;
                }
                n9 = 1;
                ((t$d)object3).a = n13 += n9;
            }
            catch (Throwable throwable) {}
            throw throwable;
            while ((n13 = (int)(((ArrayDeque)(object5 = ((t$d)object3).c)).isEmpty() ? 1 : 0)) == 0) {
                object5 = ((t$d)object3).c;
                object5 = ((ArrayDeque)object5).pop();
                object5 = (t$e)object5;
                object2 = ((t$e)object5).a;
                long l8 = ((t$e)object5).b;
                n13 = this.c;
                long l9 = n13;
                long l10 = (l8 += l9) - (l9 = System.currentTimeMillis());
                n13 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (n13 < 0) {
                    object2.p(null);
                    object2.close();
                    continue;
                }
                n13 = object2.isOpen() ? 1 : 0;
                if (n13 == 0) continue;
                object3 = ((g$e)object).b;
                object5 = "Reusing keep-alive socket";
                ((j)object3).r((String)object5);
                object = ((g$a)object).c;
                object.a(null, (com.transsion.transfer.androidasync.j)object2);
                object = new n();
                ((n)object).setComplete();
                return object;
            }
        }
        n11 = this.e ? 1 : 0;
        if (n11 != 0 && (object3 = this.f) == null && (object3 = ((g$e)object).b.l()) == null) {
            ((g$e)object).b.u("Resolving domain and connecting to all available addresses");
            object3 = new w();
            object4 = this.d.x();
            object5 = uri.getHost();
            object4 = ((AsyncServer)object4).p((String)object5);
            object5 = new o(this, n10, (g$a)object);
            object4 = object4.a((z)object5);
            object5 = new p(this, (g$a)object, uri, n10);
            object4 = object4.e((d)object5);
            object4 = ((w)object3).E((f)object4);
            object5 = new q(this, (g$a)object, uri, n10);
            object4.f((g)object5);
            return object3;
        }
        object3 = ((g$e)object).b;
        object4 = "Connecting socket";
        ((j)object3).r((String)object4);
        object3 = ((g$e)object).b.l();
        if (object3 == null && (object3 = this.f) != null) {
            object4 = ((g$e)object).b;
            n13 = this.g;
            ((j)object4).d((String)object3, n13);
        }
        if ((object3 = ((g$e)object).b.l()) != null) {
            object3 = ((g$e)object).b.l();
            object4 = ((g$e)object).b;
            n8 = n12 = ((j)object4).m();
        } else {
            object3 = uri.getHost();
            n12 = 0;
            object4 = null;
            n9 = 0;
            n8 = n10;
        }
        if (n9 != 0) {
            object4 = ((g$e)object).b;
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("Using proxy: ");
            ((StringBuilder)object5).append((String)object3);
            object2 = ":";
            ((StringBuilder)object5).append((String)object2);
            ((StringBuilder)object5).append(n8);
            object5 = ((StringBuilder)object5).toString();
            ((j)object4).u((String)object5);
        }
        AsyncServer asyncServer = this.d.x();
        object2 = ((g$a)object).c;
        object4 = this;
        object5 = object;
        object = this.z((g$a)object, uri, n10, n9 != 0, (b)object2);
        return asyncServer.m((String)object3, n8, (b)object);
    }

    String n(Uri object, int n8, String charSequence, int n9) {
        CharSequence charSequence2;
        String string2 = ":";
        if (charSequence != null) {
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append((String)charSequence);
            ((StringBuilder)charSequence2).append(string2);
            ((StringBuilder)charSequence2).append(n9);
            charSequence2 = ((StringBuilder)charSequence2).toString();
        } else {
            charSequence2 = "";
        }
        if (charSequence != null) {
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append((String)charSequence);
            ((StringBuilder)charSequence2).append(string2);
            ((StringBuilder)charSequence2).append(n9);
            charSequence2 = ((StringBuilder)charSequence2).toString();
        }
        charSequence = new StringBuilder();
        String string3 = ((Uri)object).getScheme();
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append("//");
        object = ((Uri)object).getHost();
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(n8);
        ((StringBuilder)charSequence).append("?proxy=");
        ((StringBuilder)charSequence).append((String)charSequence2);
        return ((StringBuilder)charSequence).toString();
    }

    public int p(Uri uri) {
        String string2;
        int n8;
        String string3 = uri.getScheme();
        int n9 = -1;
        if (string3 != null && (n8 = (string3 = uri.getScheme()).equals(string2 = this.a)) != 0) {
            n8 = uri.getPort();
            if (n8 == n9) {
                return this.b;
            }
            return uri.getPort();
        }
        return n9;
    }

    protected boolean r(g$g object) {
        boolean bl;
        Headers headers;
        Object object2 = ((g$c)object).g.protocol();
        boolean bl2 = HttpUtil.e(object2, headers = ((g$c)object).g.e());
        if (bl2 && (bl = HttpUtil.d((Protocol)((Object)(object2 = Protocol.HTTP_1_1)), (Headers)(object = ((g$e)object).b.h())))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    protected b z(g$a g$a, Uri uri, int n8, boolean bl, b b9) {
        return b9;
    }
}

