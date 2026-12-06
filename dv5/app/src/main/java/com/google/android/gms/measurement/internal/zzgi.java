package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
final class zzgi implements Runnable {
    private final URL zza;
    private final byte[] zzb;
    private final zzgh zzc;
    private final String zzd;
    private final Map<String, String> zze;
    private final /* synthetic */ zzge zzf;

    public zzgi(zzge zzgeVar, String str, URL url, byte[] bArr, Map<String, String> map, zzgh zzghVar) {
        this.zzf = zzgeVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzghVar);
        this.zza = url;
        this.zzb = bArr;
        this.zzc = zzghVar;
        this.zzd = str;
        this.zze = map;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map;
        Map<String, List<String>> map2;
        Throwable th;
        IOException iOException;
        int i;
        int responseCode;
        this.zzf.zzr();
        OutputStream outputStream = null;
        try {
            URLConnection uRLConnectionZza = com.google.android.gms.internal.measurement.zzcq.zza().zza(this.zza, "client-measurement");
            if (!(uRLConnectionZza instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionZza;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map<String, String> map3 = this.zze;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry : map3.entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (this.zzb != null) {
                    byte[] bArrZzb = this.zzf.g_().zzb(this.zzb);
                    this.zzf.zzj().zzp().zza("Uploading data. size", Integer.valueOf(bArrZzb.length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(bArrZzb.length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrZzb);
                        outputStream2.close();
                    } catch (IOException e) {
                        map2 = null;
                        outputStream = outputStream2;
                        iOException = e;
                        responseCode = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e2) {
                                this.zzf.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", zzgb.zza(this.zzd), e2);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, responseCode, iOException, null, map2));
                    } catch (Throwable th2) {
                        map = null;
                        outputStream = outputStream2;
                        th = th2;
                        i = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e3) {
                                this.zzf.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", zzgb.zza(this.zzd), e3);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, i, null, null, map));
                        throw th;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    try {
                        zzge zzgeVar = this.zzf;
                        byte[] bArrZza = zzge.zza(httpURLConnection);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, responseCode, null, bArrZza, headerFields));
                    } catch (IOException e4) {
                        e = e4;
                        map2 = headerFields;
                        iOException = e;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, responseCode, iOException, null, map2));
                    } catch (Throwable th3) {
                        th = th3;
                        i = responseCode;
                        map = headerFields;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, i, null, null, map));
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    map2 = null;
                } catch (Throwable th4) {
                    map = null;
                    th = th4;
                    i = responseCode;
                }
            } catch (IOException e6) {
                e = e6;
                map2 = null;
                iOException = e;
                responseCode = 0;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, responseCode, iOException, null, map2));
            } catch (Throwable th5) {
                th = th5;
                map = null;
                th = th;
                i = 0;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                this.zzf.zzl().zzb(new zzgg(this.zzd, this.zzc, i, null, null, map));
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
            map = null;
        }
    }
}
