package com.transsion.tinker.lib.custom.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* compiled from: source */
public final class PatchRemoteConfig {
    @SerializedName("channel")
    public String channel;
    @SerializedName("downloadPolicy")
    public String downloadPolicy;
    @SerializedName("enabled")
    public Boolean enabled;
    @SerializedName("expiresAt")
    public Long expiresAt;
    @SerializedName("mandatory")
    public Boolean mandatory;
    @SerializedName("md5")
    public String md5;
    @SerializedName("patchId")
    public String patchId;
    @SerializedName("size")
    public Long size;
    @SerializedName("tinkerId")
    public String tinkerId;
    @SerializedName("url")
    public String url;
    @SerializedName("versionCodeMax")
    public Integer versionCodeMax;
    @SerializedName("versionCodeMin")
    public Integer versionCodeMin;
}
