package com.transsion.tinker.lib.custom.adapter;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* compiled from: source */
public final class BffHotUpdateInfo {
    @SerializedName("abiFilter")
    public String abiFilter;
    @SerializedName("bundleMd5")
    public String bundleMd5;
    @SerializedName("bundleUrl")
    public String bundleUrl;
    @SerializedName("description")
    public String description;
    @SerializedName("id")

    /* renamed from: id  reason: collision with root package name */
    public String f67209id;
    @SerializedName("patchSize")
    public long patchSize;
    @SerializedName("targetVersionCode")
    public long targetVersionCode;
    @SerializedName("tinkerId")
    public String tinkerId;
}
