package com.vuplex.webview;

import com.adjust.sdk.Constants;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private String a;
    private HashMap<String, String> b;

    public c(InputStream inputStream) throws IOException {
        this.a = null;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        b(bufferedReader);
        HashMap<String, String> mapA = a(bufferedReader);
        this.b = mapA;
        String str = mapA.get(HttpHeaders.CONTENT_LENGTH);
        if (str != null) {
            this.a = a(bufferedReader, Integer.parseInt(str));
        }
    }

    public String a() {
        return this.a;
    }

    private String a(BufferedReader bufferedReader, int i) {
        StringBuilder sb = new StringBuilder();
        int length = 0;
        while (length < i) {
            String str = new String(Character.toChars(bufferedReader.read()));
            length += str.getBytes(Constants.ENCODING).length;
            sb.append(str);
        }
        return sb.toString();
    }

    private HashMap<String, String> a(BufferedReader bufferedReader) throws IOException {
        HashMap<String, String> map = new HashMap<>();
        String line = bufferedReader.readLine();
        while (line != null && line.trim().length() > 0) {
            String[] strArrSplit = line.split(":");
            map.put(strArrSplit[0], strArrSplit[1]);
            line = bufferedReader.readLine();
        }
        return map;
    }

    private int b(BufferedReader bufferedReader) {
        return Integer.parseInt(bufferedReader.readLine().split(" ")[1]);
    }
}
