package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.zzoc;
import com.google.android.gms.internal.measurement.zzod;
import com.google.android.gms.internal.measurement.zzoi;
import com.google.android.gms.internal.measurement.zzoj;
import com.google.android.gms.internal.measurement.zzoo;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzou;
import com.google.android.gms.internal.measurement.zzov;
import com.google.android.gms.internal.measurement.zzpa;
import com.google.android.gms.internal.measurement.zzpb;
import com.google.android.gms.internal.measurement.zzpg;
import com.google.android.gms.internal.measurement.zzph;
import com.google.android.gms.internal.measurement.zzpm;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzps;
import com.google.android.gms.internal.measurement.zzpt;
import com.google.android.gms.internal.measurement.zzpy;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqe;
import com.google.android.gms.internal.measurement.zzqf;
import com.google.android.gms.internal.measurement.zzqk;
import com.google.android.gms.internal.measurement.zzql;
import com.google.android.gms.internal.measurement.zzqq;
import com.google.android.gms.internal.measurement.zzqr;
import com.google.android.gms.internal.measurement.zzqw;
import com.google.android.gms.internal.measurement.zzqx;
import com.google.android.gms.internal.measurement.zzrc;
import com.google.android.gms.internal.measurement.zzrd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.6.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbh {
    public static final zzfo<Double> zzao;
    public static final zzfo<Integer> zzap;
    public static final zzfo<Integer> zzaq;
    public static final zzfo<Integer> zzar;
    public static final zzfo<Integer> zzas;
    public static final zzfo<Long> zzat;
    public static final zzfo<Long> zzau;
    public static final zzfo<Integer> zzav;
    public static final zzfo<Integer> zzaw;
    public static final zzfo<String> zzax;
    public static final zzfo<String> zzay;
    public static final zzfo<String> zzaz;
    public static final zzfo<String> zzba;
    public static final zzfo<String> zzbb;
    public static final zzfo<String> zzbc;
    public static final zzfo<String> zzbd;
    public static final zzfo<Boolean> zzbe;
    public static final zzfo<Boolean> zzbf;
    public static final zzfo<Boolean> zzbg;
    public static final zzfo<Boolean> zzbh;
    public static final zzfo<Boolean> zzbi;
    public static final zzfo<Boolean> zzbj;
    public static final zzfo<Boolean> zzbk;
    public static final zzfo<Boolean> zzbl;
    public static final zzfo<Boolean> zzbm;
    public static final zzfo<Integer> zzbn;
    public static final zzfo<Boolean> zzbo;
    public static final zzfo<Boolean> zzbp;
    public static final zzfo<Boolean> zzbq;
    public static final zzfo<Boolean> zzbr;
    public static final zzfo<Boolean> zzbs;
    public static final zzfo<Boolean> zzbt;
    public static final zzfo<Boolean> zzbu;
    public static final zzfo<String> zzbv;
    public static final zzfo<Boolean> zzbw;
    public static final zzfo<Boolean> zzbx;
    public static final zzfo<Boolean> zzby;
    public static final zzfo<Boolean> zzbz;
    public static final zzfo<Boolean> zzca;
    public static final zzfo<Boolean> zzcb;
    public static final zzfo<Boolean> zzcc;
    public static final zzfo<Boolean> zzcd;
    public static final zzfo<Boolean> zzce;
    public static final zzfo<Boolean> zzcf;
    public static final zzfo<Boolean> zzcg;
    public static final zzfo<Boolean> zzch;
    public static final zzfo<Boolean> zzci;
    public static final zzfo<Boolean> zzcj;
    public static final zzfo<Boolean> zzck;
    public static final zzfo<Boolean> zzcl;
    public static final zzfo<Boolean> zzcm;
    public static final zzfo<Boolean> zzcn;
    public static final zzfo<Boolean> zzco;
    public static final zzfo<Boolean> zzcp;
    public static final zzfo<Boolean> zzcq;
    public static final zzfo<Boolean> zzcr;
    public static final zzfo<Boolean> zzcs;
    public static final zzfo<Boolean> zzct;
    public static final zzfo<Boolean> zzcu;
    public static zzfo<Boolean> zzcv;
    public static final zzfo<Boolean> zzcw;
    public static final zzfo<Boolean> zzcx;
    public static final zzfo<Boolean> zzcy;
    public static final zzfo<Boolean> zzcz;
    public static final zzfo<Boolean> zzda;
    public static final zzfo<Boolean> zzdb;
    public static final zzfo<Boolean> zzdc;
    public static final zzfo<Boolean> zzdd;
    public static final zzfo<Boolean> zzde;
    public static final zzfo<Boolean> zzdf;
    public static final zzfo<Boolean> zzdg;
    private static final zzfo<Boolean> zzdj;
    private static final zzfo<Boolean> zzdk;
    private static final List<zzfo<?>> zzdh = Collections.synchronizedList(new ArrayList());
    private static final Set<zzfo<?>> zzdi = Collections.synchronizedSet(new HashSet());
    public static final zzfo<Long> zza = zza("measurement.ad_id_cache_time", 10000L, 10000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbj
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zza());
        }
    });
    public static final zzfo<Long> zzb = zza("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, 3600000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzce
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzb());
        }
    });
    public static final zzfo<Long> zzc = zza("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcq
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzp());
        }
    });
    public static final zzfo<Long> zzd = zza("measurement.config.cache_time", 86400000L, 3600000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdc
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return zzbh.zzcn();
        }
    });
    public static final zzfo<String> zze = zza("measurement.config.url_scheme", Constants.SCHEME, Constants.SCHEME, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdo
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zznw.zzan();
        }
    });
    public static final zzfo<String> zzf = zza("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzea
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zznw.zzam();
        }
    });
    public static final zzfo<Integer> zzg = zza("measurement.upload.max_bundles", 100, 100, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzem
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzaa());
        }
    });
    public static final zzfo<Integer> zzh = zza("measurement.upload.max_batch_size", 65536, 65536, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzey
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzai());
        }
    });
    public static final zzfo<Integer> zzi = zza("measurement.upload.max_bundle_size", 65536, 65536, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfk
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzz());
        }
    });
    public static final zzfo<Integer> zzj = zza("measurement.upload.max_events_per_bundle", 1000, 1000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbs
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzad());
        }
    });
    public static final zzfo<Integer> zzk = zza("measurement.upload.max_events_per_day", 100000, 100000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbv
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzae());
        }
    });
    public static final zzfo<Integer> zzl = zza("measurement.upload.max_error_events_per_day", 1000, 1000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbu
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzac());
        }
    });
    public static final zzfo<Integer> zzm = zza("measurement.upload.max_public_events_per_day", 50000, 50000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbx
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzaf());
        }
    });
    public static final zzfo<Integer> zzn = zza("measurement.upload.max_conversions_per_day", 10000, 10000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbw
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzab());
        }
    });
    public static final zzfo<Integer> zzo = zza("measurement.upload.max_realtime_events_per_day", 10, 10, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbz
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzah());
        }
    });
    public static final zzfo<Integer> zzp = zza("measurement.store.max_stored_events_per_app", 100000, 100000, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzby
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzi());
        }
    });
    public static final zzfo<String> zzq = zza("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcb
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zznw.zzav();
        }
    });
    public static final zzfo<Long> zzr = zza("measurement.upload.backoff_period", 43200000L, 43200000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzca
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzw());
        }
    });
    public static final zzfo<Long> zzs = zza("measurement.upload.window_interval", 3600000L, 3600000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcd
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzal());
        }
    });
    public static final zzfo<Long> zzt = zza("measurement.upload.interval", 3600000L, 3600000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcf
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzy());
        }
    });
    public static final zzfo<Long> zzu = zza("measurement.upload.realtime_upload_interval", 10000L, 10000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzch
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzq());
        }
    });
    public static final zzfo<Long> zzv = zza("measurement.upload.debug_upload_interval", 1000L, 1000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcg
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zze());
        }
    });
    public static final zzfo<Long> zzw = zza("measurement.upload.minimum_delay", 500L, 500L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcj
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzo());
        }
    });
    public static final zzfo<Long> zzx = zza("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzci
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzn());
        }
    });
    public static final zzfo<Long> zzy = zza("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcl
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzt());
        }
    });
    public static final zzfo<Long> zzz = zza("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzck
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzr());
        }
    });
    public static final zzfo<Long> zzaa = zza("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcn
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzx());
        }
    });
    public static final zzfo<Long> zzab = zza("measurement.upload.retry_time", 1800000L, 1800000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcm
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzak());
        }
    });
    public static final zzfo<Integer> zzac = zza("measurement.upload.retry_count", 6, 6, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzco
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzaj());
        }
    });
    public static final zzfo<Long> zzad = zza("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcr
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzag());
        }
    });
    public static final zzfo<Integer> zzae = zza("measurement.lifetimevalue.max_currency_tracked", 4, 4, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzct
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzf());
        }
    });
    public static final zzfo<Integer> zzaf = zza("measurement.audience.filter_result_max_count", 200, 200, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcs
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzk());
        }
    });
    public static final zzfo<Integer> zzag = zza("measurement.upload.max_public_user_properties", 25, 25, null);
    public static final zzfo<Integer> zzah = zza("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static final zzfo<Integer> zzai = zza("measurement.upload.max_public_event_params", 25, 25, null);
    public static final zzfo<Long> zzaj = zza("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcv
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzs());
        }
    });
    public static final zzfo<Boolean> zzak = zza("measurement.test.boolean_flag", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcu
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Boolean.valueOf(zzpt.zze());
        }
    });
    public static final zzfo<String> zzal = zza("measurement.test.string_flag", "---", "---", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcx
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return zzpt.zzd();
        }
    });
    public static final zzfo<Long> zzam = zza("measurement.test.long_flag", -1L, -1L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcw
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Long.valueOf(zzpt.zzc());
        }
    });
    public static final zzfo<Integer> zzan = zza("measurement.test.int_flag", -2, -2, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcz
        @Override // com.google.android.gms.measurement.internal.zzfm
        public final Object zza() {
            return Integer.valueOf((int) zzpt.zzb());
        }
    });

    private static <V> zzfo<V> zza(String str, V v, V v2, zzfm<V> zzfmVar) {
        zzfo<V> zzfoVar = new zzfo<>(str, v, v2, zzfmVar);
        zzdh.add(zzfoVar);
        return zzfoVar;
    }

    static /* synthetic */ Long zzcn() {
        zzad zzadVar = zzfp.zza;
        return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzd());
    }

    public static Map<String, String> zza(Context context) {
        com.google.android.gms.internal.measurement.zzgt zzgtVarZza = com.google.android.gms.internal.measurement.zzgt.zza(context.getContentResolver(), com.google.android.gms.internal.measurement.zzhf.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.gms.internal.measurement.zzhi.zzc();
            }
        });
        return zzgtVarZza == null ? Collections.emptyMap() : zzgtVarZza.zza();
    }

    static {
        Double dValueOf = Double.valueOf(-3.0d);
        zzao = zza("measurement.test.double_flag", dValueOf, dValueOf, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdb
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Double.valueOf(zzpt.zza());
            }
        });
        zzap = zza("measurement.experiment.max_ids", 50, 50, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzda
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzj());
            }
        });
        zzaq = zza("measurement.upload.max_item_scoped_custom_parameters", 27, 27, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdd
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzl());
            }
        });
        zzar = zza("measurement.upload.max_event_parameter_value_length", 100, 100, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdf
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzh());
            }
        });
        zzas = zza("measurement.max_bundles_per_iteration", 100, 100, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzde
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzc());
            }
        });
        zzat = zza("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdh
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzu());
            }
        });
        zzau = zza("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdg
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznw.zzv());
            }
        });
        zzav = zza("measurement.rb.attribution.client.min_ad_services_version", 7, 7, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdj
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzm());
            }
        });
        zzaw = zza("measurement.dma_consent.max_daily_dcu_realtime_events", 1, 1, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdi
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznw.zzg());
            }
        });
        zzax = zza("measurement.rb.attribution.uri_scheme", Constants.SCHEME, Constants.SCHEME, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdk
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzau();
            }
        });
        zzay = zza("measurement.rb.attribution.uri_authority", "google-analytics.com", "google-analytics.com", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdn
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzar();
            }
        });
        zzaz = zza("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", "privacy-sandbox/register-app-conversion", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdm
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzas();
            }
        });
        zzba = zza("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdp
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzap();
            }
        });
        zzbb = zza("measurement.rb.attribution.user_properties", "_npa,npa", "_npa,npa", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdr
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzaw();
            }
        });
        zzbc = zza("measurement.rb.attribution.event_params", "value|currency", "value|currency", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdq
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzao();
            }
        });
        zzbd = zza("measurement.rb.attribution.query_parameters_to_remove", "", "", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdt
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzat();
            }
        });
        zzbe = zza("measurement.collection.log_event_and_bundle_v2", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzds
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpy.zza());
            }
        });
        zzbf = zza("measurement.quality.checksum", false, false, null);
        zzbg = zza("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdv
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzov.zzc());
            }
        });
        zzbh = zza("measurement.audience.refresh_event_count_filters_timestamp", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdx
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzov.zzb());
            }
        });
        zzbi = zza("measurement.audience.use_bundle_timestamp_for_event_count_filters", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdw
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzov.zzd());
            }
        });
        zzbj = zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdz
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzps.zza());
            }
        });
        zzbk = zza("measurement.integration.disable_firebase_instance_id", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdy
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzrc.zzb());
            }
        });
        zzbl = zza("measurement.collection.service.update_with_analytics_fix", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeb
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzrd.zza());
            }
        });
        zzbm = zza("measurement.client.sessions.check_on_reset_and_enable2", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzed
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpb.zzb());
            }
        });
        zzbn = zza("measurement.service.storage_consent_support_version", 203600, 203600, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzec
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Integer.valueOf((int) zzoc.zza());
            }
        });
        zzbo = zza("measurement.service.store_null_safelist", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzef
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzop.zzb());
            }
        });
        zzbp = zza("measurement.service.store_safelist", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzee
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzop.zzc());
            }
        });
        zzbq = zza("measurement.collection.enable_session_stitching_token.first_open_fix", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeg
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzql.zzc());
            }
        });
        zzbr = zza("measurement.collection.enable_session_stitching_token.client.dev", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzej
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzql.zzb());
            }
        });
        zzbs = zza("measurement.session_stitching_token_enabled", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzei
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzql.zzd());
            }
        });
        zzbt = zza("measurement.sgtm.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzel
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqw.zzc());
            }
        });
        zzbu = zza("measurement.sgtm.preview_mode_enabled", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzek
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqw.zzb());
            }
        });
        zzbv = zza("measurement.sgtm.app_allowlist", "", "", new zzfm() { // from class: com.google.android.gms.measurement.internal.zzen
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznw.zzaq();
            }
        });
        zzbw = zza("measurement.redaction.retain_major_os_version", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzep
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqe.zza());
            }
        });
        zzbx = zza("measurement.redaction.scion_payload_generator", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeo
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqe.zzb());
            }
        });
        zzby = zza("measurement.sessionid.enable_client_session_id", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzer
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqk.zzb());
            }
        });
        zzbz = zza("measurement.sfmc.client", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzet
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqr.zzb());
            }
        });
        zzca = zza("measurement.sfmc.service", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzes
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqr.zzc());
            }
        });
        zzcb = zza("measurement.gmscore_feature_tracking", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzev
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzph.zzb());
            }
        });
        zzcc = zza("measurement.fix_health_monitor_stack_trace", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeu
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpa.zzb());
            }
        });
        zzcd = zza("measurement.item_scoped_custom_parameters.client", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzex
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpn.zzb());
            }
        });
        zzce = zza("measurement.item_scoped_custom_parameters.service", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzew
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpn.zzc());
            }
        });
        zzcf = zza("measurement.remove_app_background.client", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzez
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqf.zzb());
            }
        });
        zzcg = zza("measurement.rb.attribution.service", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfb
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzf());
            }
        });
        zzch = zza("measurement.rb.attribution.client2", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfa
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzb());
            }
        });
        zzci = zza("measurement.rb.attribution.uuid_generation", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfc
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzh());
            }
        });
        zzcj = zza("measurement.rb.attribution.enable_trigger_redaction", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzff
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzg());
            }
        });
        zzdj = zza("measurement.rb.attribution.followup1.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfe
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzd());
            }
        });
        zzck = zza("measurement.rb.attribution.dma_fix", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfh
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzc());
            }
        });
        zzcl = zza("measurement.rb.attribution.improved_retry", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfg
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zzi());
            }
        });
        zzcm = zza("measurement.rb.attribution.index_out_of_bounds_fix", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfj
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpz.zze());
            }
        });
        zzcn = zza("measurement.client.sessions.enable_fix_background_engagement", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfi
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqq.zza());
            }
        });
        zzco = zza("measurement.dma_consent.client_bow_check2", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfl
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoo.zzb());
            }
        });
        zzcp = zza("measurement.dma_consent.separate_service_calls_fix", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfn
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoo.zzc());
            }
        });
        zzcq = zza("measurement.dma_consent.set_consent_inline_on_worker", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbl
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoo.zze());
            }
        });
        zzcr = zza("measurement.dma_consent.service_dcu_event", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbk
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoo.zzd());
            }
        });
        zzcs = zza("measurement.service.deferred_first_open", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbn
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoi.zzb());
            }
        });
        zzct = zza("measurement.gbraid_campaign.gbraid.client.dev", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbm
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzb());
            }
        });
        zzcu = zza("measurement.gbraid_campaign.gbraid.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbp
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzc());
            }
        });
        zzcv = zza("measurement.increase_param_lengths", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbo
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzpm.zzb());
            }
        });
        zzcw = zza("measurement.disable_npa_for_dasher_and_unicorn", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbr
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzoj.zzb());
            }
        });
        zzcx = zza("measurement.tcf.client", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbq
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqx.zzb());
            }
        });
        zzcy = zza("measurement.tcf.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbt
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzqx.zzc());
            }
        });
        zzcz = zza("measurement.consent_regional_defaults.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcc
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznx.zzc());
            }
        });
        zzda = zza("measurement.consent_regional_defaults.client", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcp
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznx.zzb());
            }
        });
        zzdk = zza("measurement.service.consent.aiid_reset_fix", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzcy
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzou.zza());
            }
        });
        zzdb = zza("measurement.service.consent.aiid_reset_fix2", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdl
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzou.zzb());
            }
        });
        zzdc = zza("measurement.service.consent.pfo_on_fx", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzdu
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzou.zze());
            }
        });
        zzdd = zza("measurement.service.consent.params_on_fx", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeh
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzou.zzd());
            }
        });
        zzde = zza("measurement.service.consent.app_start_fix", true, true, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzeq
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzou.zzc());
            }
        });
        zzdf = zza("measurement.consent.stop_reset_on_storage_denied.client.dev", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzfd
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzod.zzb());
            }
        });
        zzdg = zza("measurement.consent.stop_reset_on_storage_denied.service", false, false, new zzfm() { // from class: com.google.android.gms.measurement.internal.zzbi
            @Override // com.google.android.gms.measurement.internal.zzfm
            public final Object zza() {
                return Boolean.valueOf(zzod.zzc());
            }
        });
    }
}
