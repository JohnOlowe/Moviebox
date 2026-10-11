/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.dns;

import com.transsion.api.gateway.config.a;
import com.transsion.api.gateway.dns.b;
import com.transsion.api.gateway.dns.c;
import com.transsion.api.gateway.dns.d;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Dns;

public class GateWayDns
implements Dns {
    public static AtomicBoolean a;
    private static volatile GateWayDns mInstance;

    static {
        AtomicBoolean atomicBoolean;
        a = atomicBoolean = new AtomicBoolean(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static GateWayDns getInstance() {
        Object object = mInstance;
        if (object != null) return mInstance;
        object = GateWayDns.class;
        synchronized (object) {
            try {
                GateWayDns gateWayDns = mInstance;
                if (gateWayDns != null) return mInstance;
                mInstance = gateWayDns = new GateWayDns();
                return mInstance;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public boolean getIsUseGatewayDns() {
        return a.get();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public List lookup(String iterator) {
        int n8;
        boolean bl;
        ArrayList<Object> arrayList = GatewayUtils.L;
        Object object = "look up";
        ((ObjectLogUtils)((Object)arrayList)).d(object);
        arrayList = com.transsion.api.gateway.config.b.a().a;
        boolean bl2 = ((a)((Object)arrayList)).a;
        if (!bl2) {
            GatewayUtils.L.d("dns function closed");
            return Dns.SYSTEM.lookup((String)((Object)iterator));
        }
        bl2 = GatewayUtils.canUseGateWay(iterator);
        if (!bl2) {
            return Dns.SYSTEM.lookup((String)((Object)iterator));
        }
        bl2 = this.getIsUseGatewayDns();
        if (!bl2) {
            GatewayUtils.L.d("use dns");
            return Dns.SYSTEM.lookup((String)((Object)iterator));
        }
        arrayList = new ArrayList<Object>();
        c.a().getClass();
        object = c.class;
        // MONITORENTER : object
        Object object2 = c.a;
        object2 = ((CopyOnWriteArrayList)object2).iterator();
        Object object3 = null;
        String string2 = null;
        while (bl = object2.hasNext()) {
            boolean bl3;
            Object object4 = object2.next();
            object4 = (b)object4;
            String string3 = ((b)object4).a;
            if (string3 == null || !(bl3 = string3.equals(iterator))) continue;
            string2 = (String)object4;
        }
        if (string2 != null) {
            object3 = new b((b)((Object)string2));
            // MONITOREXIT : object
        }
        if (object3 != null && (object = ((b)object3).b) != null && (n8 = ((CopyOnWriteArrayList)object).size()) != 0) {
            boolean bl4;
            object = ((b)object3).b.iterator();
            while (bl4 = object.hasNext()) {
                object2 = (d)object.next();
                try {
                    object2 = ((d)object2).b;
                    object2 = GatewayUtils.textToNumericFormatV4((String)object2);
                    object2 = InetAddress.getByAddress(iterator, (byte[])object2);
                    arrayList.add(object2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        if ((n8 = arrayList.size()) <= 0) {
            GatewayUtils.L.d("use dns");
            return Dns.SYSTEM.lookup((String)((Object)iterator));
        }
        iterator = GatewayUtils.L;
        object = "use nodns ips";
        ((ObjectLogUtils)((Object)iterator)).d(object);
        iterator = arrayList.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object = (InetAddress)iterator.next();
            object2 = GatewayUtils.L;
            object3 = new StringBuilder();
            string2 = ((InetAddress)object).getHostName();
            ((StringBuilder)object3).append(string2);
            object = ((InetAddress)object).getHostAddress();
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object2).d(object);
        }
        return arrayList;
    }

    public void setIsUseGatewayDns(boolean bl) {
        a.set(bl);
    }
}

