.class public final Lcom/transsnet/downloader/adapter/DownloadedHolder$b;
.super Laq/e;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsnet/downloader/adapter/DownloadedHolder;->T(Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsion/baselib/db/audio/AudioBean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/transsion/baselib/db/audio/AudioBean;

.field final synthetic c:Lcom/transsion/baselib/db/download/DownloadBean;

.field final synthetic d:Lcom/transsnet/downloader/adapter/DownloadedHolder;


# direct methods
.method constructor <init>(Lcom/transsion/baselib/db/audio/AudioBean;Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsnet/downloader/adapter/DownloadedHolder;Ljava/lang/ref/SoftReference;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 6
    .line 7
    invoke-direct {p0, p4}, Laq/e;-><init>(Ljava/lang/ref/SoftReference;)V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
.end method


# virtual methods
.method public onCompletion(Lao/e;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/audio/AudioBean;->setStatus(I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/download/DownloadBean;->setAudioStatus(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 13
    .line 14
    invoke-virtual {p0}, Laq/e;->a()Ljava/lang/ref/SoftReference;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getResourceId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :cond_0
    invoke-static {p1, v0, v1, v2}, Lcom/transsnet/downloader/adapter/DownloadedHolder;->x(Lcom/transsnet/downloader/adapter/DownloadedHolder;Ljava/lang/ref/SoftReference;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public onProgress(JLao/e;)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p3, p1}, Lcom/transsion/baselib/db/audio/AudioBean;->setReadProcess(Ljava/lang/Long;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 11
    .line 12
    invoke-virtual {p0}, Laq/e;->a()Ljava/lang/ref/SoftReference;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p3, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/transsion/baselib/db/download/DownloadBean;->getResourceId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/transsion/baselib/db/download/DownloadBean;->getUrl()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_0
    invoke-static {p1, p2, p3, v0}, Lcom/transsnet/downloader/adapter/DownloadedHolder;->x(Lcom/transsnet/downloader/adapter/DownloadedHolder;Ljava/lang/ref/SoftReference;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public onVideoPause(Lao/e;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/audio/AudioBean;->setStatus(I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/download/DownloadBean;->setAudioStatus(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 13
    .line 14
    invoke-virtual {p0}, Laq/e;->a()Ljava/lang/ref/SoftReference;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getResourceId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :cond_0
    invoke-static {p1, v0, v1, v2}, Lcom/transsnet/downloader/adapter/DownloadedHolder;->x(Lcom/transsnet/downloader/adapter/DownloadedHolder;Ljava/lang/ref/SoftReference;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public onVideoStart(Lao/e;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/audio/AudioBean;->setStatus(I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/download/DownloadBean;->setAudioStatus(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/transsion/baselib/db/audio/AudioBean;->getDuration()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    const-wide/16 v2, 0x0

    .line 26
    .line 27
    cmp-long p1, v0, v2

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/transsnet/downloader/adapter/DownloadedHolder;->t(Lcom/transsnet/downloader/adapter/DownloadedHolder;)Lcom/transsion/room/api/IAudioApi;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/transsion/room/api/IAudioApi;->e()J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    invoke-virtual {p1, v0}, Lcom/transsion/baselib/db/audio/AudioBean;->setDuration(Ljava/lang/Long;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->d:Lcom/transsnet/downloader/adapter/DownloadedHolder;

    .line 55
    .line 56
    invoke-virtual {p0}, Laq/e;->a()Ljava/lang/ref/SoftReference;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v1, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->b:Lcom/transsion/baselib/db/audio/AudioBean;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getResourceId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-nez v2, :cond_3

    .line 69
    .line 70
    iget-object v2, p0, Lcom/transsnet/downloader/adapter/DownloadedHolder$b;->c:Lcom/transsion/baselib/db/download/DownloadBean;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/transsion/baselib/db/download/DownloadBean;->getUrl()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    :cond_3
    invoke-static {p1, v0, v1, v2}, Lcom/transsnet/downloader/adapter/DownloadedHolder;->x(Lcom/transsnet/downloader/adapter/DownloadedHolder;Ljava/lang/ref/SoftReference;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return-void
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
.end method
