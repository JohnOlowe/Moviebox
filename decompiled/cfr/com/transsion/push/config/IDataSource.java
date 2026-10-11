/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.push.IClientIdListener;
import com.transsion.push.ITopicListener;
import com.transsion.push.bean.ConfigInfo$Config;
import com.transsion.push.bean.ConfigInfo$Whitelist;

public interface IDataSource {
    public void getClientId(IClientIdListener var1);

    public ConfigInfo$Config getConfig();

    public long getReportTime();

    public Object getSpValue(String var1, Object var2);

    public ConfigInfo$Whitelist getWhiteList();

    public boolean isReported();

    public void putSpValue(String var1, Object var2);

    public void removeSpValue(String var1);

    public void saveConfig(ConfigInfo$Config var1);

    public void saveReportTime(long var1);

    public void saveWhiteList(ConfigInfo$Whitelist var1);

    public void subscribeToTopic(String var1, ITopicListener var2);

    public void syncActive();

    public void syncSelfDestroying();

    public void unsubscribeFromTopic(String var1, ITopicListener var2);

    public void updateNewToken(String var1);
}

